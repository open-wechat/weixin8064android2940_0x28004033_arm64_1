package lq;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.b0;
import com.tencent.mm.storage.d4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.l4;
import com.tencent.mm.storage.r4;
import ht4.e0;
import java.util.ArrayList;
import oh5.f0;
import y45.b4;
import y45.c4;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f299209d;

    /* renamed from: e */
    public final /* synthetic */ boolean f299210e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, boolean z16) {
        super(0);
        this.f299209d = nVar;
        this.f299210e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        n nVar = this.f299209d;
        nVar.getClass();
        if (this.f299210e) {
            m2.j(nVar.f299214d, "dealSaveSuccess", null);
            EmojiInfo emojiInfo = nVar.f299213c;
            int i16 = emojiInfo.field_catalog;
            e0 e0Var = EmojiInfo.f183366z2;
            if (i16 != 81) {
                emojiInfo.field_catalog = 81;
                rp.a.f().d(emojiInfo, false);
                z16 = true;
                emojiInfo.field_reserved3 = r4.f().c().c2() + 1;
                g0.INSTANCE.c(10431, 0, emojiInfo.getMd5(), emojiInfo.field_designerID, emojiInfo.field_groupId, 0, 0, Integer.valueOf(emojiInfo.field_size), nVar.f299212b, emojiInfo.field_activityid);
            } else {
                z16 = false;
            }
            if (z16) {
                r4.f().c().F3(emojiInfo);
            }
            ArrayList arrayList = new ArrayList();
            String md52 = emojiInfo.getMd5();
            kotlin.jvm.internal.o.f(md52, "getMd5(...)");
            arrayList.add(md52);
            r4.f().c().m3(0, arrayList);
            if (l4.f183600d.da()) {
                b0 b0Var = b0.f182735a;
                m2.j("MicroMsg.EmojiOcrService", "restart", null);
                b0Var.e(com.tencent.mm.smiley.v.f182915d);
            } else if (!TextUtils.isEmpty(emojiInfo.field_meanings)) {
                d4 d4Var = d4.f183316j;
                if (d4Var.e()) {
                    d4Var.g();
                }
            }
            c4 c4Var = nVar.f299216f;
            if (c4Var != null) {
                b4 b4Var = c4Var.f429801d;
                b4Var.b(false);
                b4Var.d(false);
                b4Var.f429784e = c4Var.getContext().getString(R.string.byc);
                b4Var.c(R.raw.check_mark_regular);
                if (ru1.m.o(emojiInfo)) {
                    b4 b4Var2 = c4Var.f429801d;
                    b4Var2.a(c4Var.getContext().getString(R.string.gv4));
                    b4Var2.f429780a.f429976b = new l(nVar);
                }
                c4Var.f429801d.f();
            }
        } else {
            c4 c4Var2 = nVar.f299216f;
            if (c4Var2 != null) {
                b4 b4Var3 = c4Var2.f429801d;
                b4Var3.b(false);
                b4Var3.d(false);
                b4Var3.f429784e = c4Var2.getContext().getString(R.string.byf);
                b4Var3.f();
            }
        }
        return f0.f319900a;
    }
}
