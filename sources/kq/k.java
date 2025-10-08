package kq;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public final EmojiInfo f293521a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f293522b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f293523c;

    /* renamed from: d, reason: collision with root package name */
    public final long f293524d;

    /* renamed from: e, reason: collision with root package name */
    public i f293525e;

    /* renamed from: f, reason: collision with root package name */
    public dm.g f293526f = null;

    public k(EmojiInfo emojiInfo, boolean z16, i iVar) {
        this.f293521a = emojiInfo;
        this.f293522b = z16;
        this.f293525e = iVar;
        boolean zG = y1.g(emojiInfo.X0());
        this.f293523c = zG;
        this.f293524d = System.currentTimeMillis();
        m2.j("MicroMsg.EmojiUpload", "EmojiUpload: %s, %s, %s", emojiInfo.field_md5, Boolean.valueOf(z16), Boolean.valueOf(zG));
    }

    public void a(int i16, String str) {
        i iVar = this.f293525e;
        if (iVar != null) {
            if (iVar instanceof j) {
                ((j) iVar).a(i16, str, this.f293526f);
            } else {
                iVar.onResult(i16, str);
            }
        }
    }

    public void b() {
        if (!w4.s(a3.f181960a)) {
            a(5, null);
        } else if (w4.y(a3.f181960a)) {
            a(6, null);
        } else {
            a(7, null);
        }
    }

    public void c(String str) {
        EmojiInfo emojiInfo = this.f293521a;
        m2.j("MicroMsg.EmojiUpload", "save emoji gif md5, wxam %b, md5 %s, %s", Boolean.valueOf(!x8.K0(emojiInfo.field_wxamMd5)), str, emojiInfo.field_wxamMd5);
        if (!this.f293523c || x8.K0(str)) {
            emojiInfo.field_captureStatus = 0;
            ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().F3(emojiInfo);
            return;
        }
        String strX0 = emojiInfo.X0();
        String strI0 = emojiInfo.i0();
        w6.c(strX0, lq.s.f299225a.c() + str);
        String str2 = emojiInfo.field_md5;
        emojiInfo.field_md5 = str;
        emojiInfo.field_externMd5 = emojiInfo.field_wxamMd5;
        emojiInfo.field_captureStatus = 0;
        w6.c(strI0, emojiInfo.i0());
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().R0(emojiInfo);
        if (x8.D0(str2, emojiInfo.field_md5)) {
            return;
        }
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().r1(str2);
    }
}
