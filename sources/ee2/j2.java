package ee2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.s3;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.plugin.zu;
import java.util.List;
import org.json.JSONException;
import zd2.t4;

/* loaded from: classes3.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220641d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(r2 r2Var) {
        super(0);
        this.f220641d = r2Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        p62.a aVar;
        uk2.h1 h1Var;
        r2 r2Var = this.f220641d;
        vf vfVar = r2Var.f220706o;
        if (vfVar != null) {
            List list = ((t4) r2Var.c(t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            vf.P1(vfVar, list, false, false, null, 14, null);
        }
        pb0 pb0Var = r2Var.f220717x;
        if (pb0Var != null) {
            List list2 = ((t4) r2Var.c(t4.class)).f444088i;
            kotlin.jvm.internal.o.f(list2, "<get-topMsgList>(...)");
            pb0Var.y1(list2);
        }
        re2.f fVar = r2Var.H;
        if (fVar != null) {
            fVar.y1();
        }
        cp2.e eVar = r2Var.f220683J;
        if (eVar != null) {
            eVar.v1();
        }
        av avVar = r2Var.f220714u;
        if (avVar != null) {
            List list3 = ((t4) r2Var.c(t4.class)).f444089m;
            kotlin.jvm.internal.o.f(list3, "<get-highLightCheerList>(...)");
            ah0.v.V(new zu(avVar, list3));
        }
        s3 s3Var = r2Var.V;
        if (s3Var != null) {
            s3Var.f108212y.n();
        }
        ((xj2.j2) r2Var.c(xj2.j2.class)).A3();
        iv ivVar = r2Var.X;
        if (ivVar != null) {
            ivVar.x1();
        }
        a80 a80Var = r2Var.f220716w;
        if (a80Var != null && (h1Var = a80Var.f105943r) != null) {
            h1Var.g();
        }
        td2.b bVar = r2Var.f389178c;
        if (bVar != null) {
            aj0.c.e(bVar, aj0.b.L2, null, 2, null);
        }
        n6 n6Var = r2Var.f220718y;
        if (n6Var != null) {
            n6Var.t1(((zd2.v0) r2Var.c(zd2.v0.class)).f444223t3.f443949c);
        }
        av avVar2 = r2Var.f220714u;
        if (avVar2 != null) {
            avVar2.D1();
        }
        com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = r2Var.L;
        if (w0Var != null && (aVar = w0Var.f108784p) != null) {
            ((p62.l) aVar).f();
        }
        s3 s3Var2 = r2Var.V;
        if (s3Var2 != null) {
            s3Var2.E1();
        }
        s3 s3Var3 = r2Var.V;
        if (s3Var3 != null) {
            s3Var3.A1();
        }
        za0 za0Var = r2Var.f220698k;
        if (za0Var != null) {
            za0.N1(za0Var, null, false, 3, null);
        }
        return oh5.f0.f319900a;
    }
}
