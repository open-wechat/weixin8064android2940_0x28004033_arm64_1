package bq;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class y {

    /* renamed from: a */
    public EmojiInfo f17356a;

    /* renamed from: b */
    public final w f17357b;

    /* renamed from: c */
    public final uo4.a f17358c;

    public y(EmojiInfo emojiInfo, w wVar) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f17356a = emojiInfo;
        this.f17357b = wVar;
        this.f17358c = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa();
        boolean z16 = false;
        if (w6.k(this.f17356a.X0())) {
            if (w6.l(this.f17356a.X0()) <= ((cu1.h) r13).L(this.f17356a, true)) {
                v vVar = v.f17352a;
                vVar.a(false);
                if (vVar.c().getBoolean("capture_full", false)) {
                    EmojiInfo emojiInfo2 = this.f17356a;
                    int i16 = emojiInfo2.field_captureUploadCounter;
                    if (i16 < 5) {
                        emojiInfo2.field_captureUploadCounter = i16 + 1;
                        if (wVar != null) {
                            ((kq.f) wVar).a(1, null, null);
                        }
                    } else if (wVar != null) {
                        ((kq.f) wVar).a(9, null, null);
                    }
                } else {
                    z16 = true;
                }
            } else if (wVar != null) {
                ((kq.f) wVar).a(2, null, null);
            }
        } else if (wVar != null) {
            ((kq.f) wVar).a(10, null, null);
        }
        if (z16) {
            m2.j("MicroMsg.EmojiUploadLogic", "start upload emoji", null);
            EmojiInfo emojiInfo3 = this.f17356a;
            x xVar = new x(this);
            kotlin.jvm.internal.o.g(emojiInfo3, "emojiInfo");
            new kq.n(emojiInfo3, true, null, 0, null, null, null, xVar);
        }
    }
}
