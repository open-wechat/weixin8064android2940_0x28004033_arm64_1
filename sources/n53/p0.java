package n53;

import com.tencent.mm.plugin.finder.feed.model.fa;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.bb;
import gf5.l30;
import gf5.sl;
import gf5.w30;
import wq4.p41;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f308977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f308978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(di5.l lVar, FinderObject finderObject) {
        super(1);
        this.f308977d = lVar;
        this.f308978e = finderObject;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p41 p41Var = (p41) obj;
        di5.l lVar = this.f308977d;
        if (p41Var == null) {
            m2.s("MicroMsg.NativeCgiJavaStatic", "result is null", null);
            byte[] byteArray = new w30().toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            lVar.invoke(byteArray);
        } else {
            oh5.g gVar = fa.f102003d;
            FinderObject finderObjectC = ((fa) ((oh5.n) fa.f102005f).getValue()).c(this.f308978e.getId());
            if (finderObjectC == null) {
                m2.s("MicroMsg.NativeCgiJavaStatic", "nextObject is null", null);
                byte[] byteArray2 = new w30().toByteArray();
                kotlin.jvm.internal.o.f(byteArray2, "toByteArray(...)");
                lVar.invoke(byteArray2);
            } else {
                try {
                    l30 l30Var = new l30();
                    l30Var.d(new sl().parseFrom(finderObjectC.toByteArray()));
                    bb from = new bb().parseFrom(p41Var.toByteArray());
                    w30 w30Var = new w30();
                    w30Var.f245719g = l30Var;
                    boolean[] zArr = w30Var.f245720h;
                    zArr[4] = true;
                    w30Var.f245718f = from;
                    zArr[3] = true;
                    byte[] byteArray3 = w30Var.toByteArray();
                    kotlin.jvm.internal.o.f(byteArray3, "toByteArray(...)");
                    lVar.invoke(byteArray3);
                } catch (Exception e16) {
                    byte[] byteArray4 = new w30().toByteArray();
                    kotlin.jvm.internal.o.f(byteArray4, "toByteArray(...)");
                    lVar.invoke(byteArray4);
                    m2.e("MicroMsg.NativeCgiJavaStatic", "fetchContinuePlayNextFeed ex " + e16.getMessage(), null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
