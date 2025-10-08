package as2;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: classes7.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(l1 l1Var) {
        super(2);
        this.f8997d = l1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l1 l1Var;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        m2.j("ForceNotify.MsgWindow", "StackLayoutManager.onItemChanged from=" + iIntValue + " to=" + iIntValue2, null);
        try {
            yr2.c cVar = (yr2.c) ph5.n0.Y(this.f8997d.f8960q, iIntValue);
            if (cVar != null) {
                cVar.m(!this.f8997d.E);
            }
            yr2.c cVar2 = (yr2.c) ph5.n0.Y(this.f8997d.f8960q, iIntValue2);
            if (cVar2 != null) {
                cVar2.j();
            }
            if (iIntValue2 > iIntValue) {
                ((rd5.t0) rd5.t0.f344539d).B(new u0(iIntValue, iIntValue2, this.f8997d));
            }
            l1Var = this.f8997d;
        } catch (Throwable th6) {
            try {
                StringWriter stringWriter = new StringWriter();
                th6.printStackTrace(new PrintWriter(stringWriter));
                ah0.z.a(np2.b.f313277b, "finderForceNotifyCrash", false, null, null, false, false, new v0(stringWriter), 60, null);
            } finally {
                l1 l1Var2 = this.f8997d;
                if (l1Var2.E && iIntValue2 == l1Var2.G) {
                    l1.e(l1Var2);
                }
            }
        }
        if (l1Var.E && iIntValue2 == l1Var.G) {
        }
        return oh5.f0.f319900a;
    }
}
