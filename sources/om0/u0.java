package om0;

import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w0 f320807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var) {
        super(1);
        this.f320807d = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w0 w0Var = this.f320807d;
        m2.j(w0Var.f320820a, "onEncodeEnd", null);
        w0Var.f320830k = (di5.l) obj;
        int i16 = w0Var.f320826g;
        boolean z16 = i16 == 0;
        String str = w0Var.f320825f;
        if (!x8.K0(str)) {
            boolean z17 = i16 == 1;
            int i17 = w0Var.f320821b;
            int i18 = w0Var.f320829j;
            int i19 = w0Var.f320828i;
            b1 b1Var = w0Var.f320822c;
            if (i17 > 0) {
                if (b1Var != null) {
                    iA = b1Var.a(w0Var.f320823d, w0Var.f320825f, z17 ? 0 : i19, z17 ? 0 : i18, z16);
                } else {
                    iA = -1;
                }
                int i26 = w0Var.f320821b;
                String str2 = w0Var.f320827h;
                SightVideoJNI.tagRotateVideoVFS(str, str2, i26);
                w6.x(str2, str);
            } else if (b1Var != null) {
                iA = b1Var.a(w0Var.f320823d, w0Var.f320825f, z17 ? 0 : i19, z17 ? 0 : i18, z16);
            } else {
                iA = -1;
            }
        }
        String str3 = "output mediaInfo :" + com.tencent.mm.plugin.sight.base.e.c(str, true);
        String str4 = w0Var.f320820a;
        m2.j(str4, str3, null);
        m2.j(str4, "finish process, ret:" + iA, null);
        if (iA >= 0) {
            di5.l lVar = w0Var.f320830k;
            if (lVar != null) {
                lVar.invoke(str);
            }
        } else {
            di5.l lVar2 = w0Var.f320830k;
            if (lVar2 != null) {
                lVar2.invoke(null);
            }
        }
        return oh5.f0.f319900a;
    }
}
