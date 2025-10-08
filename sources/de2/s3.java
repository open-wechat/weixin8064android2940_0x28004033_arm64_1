package de2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.plugin.finder.live.plugin.av;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.pb0;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.live.plugin.zu;
import java.util.List;
import org.json.JSONException;
import zd2.t4;

/* loaded from: classes3.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210515d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(k4 k4Var) {
        super(0);
        this.f210515d = k4Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        p62.a aVar;
        uk2.h1 h1Var;
        k4 k4Var = this.f210515d;
        vf vfVar = k4Var.f210446n;
        if (vfVar != null) {
            List list = ((t4) k4Var.c(t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            vf.P1(vfVar, list, false, false, null, 14, null);
        }
        pb0 pb0Var = k4Var.f210457w;
        if (pb0Var != null) {
            List list2 = ((t4) k4Var.c(t4.class)).f444088i;
            kotlin.jvm.internal.o.f(list2, "<get-topMsgList>(...)");
            pb0Var.y1(list2);
        }
        re2.f fVar = k4Var.A;
        if (fVar != null) {
            fVar.y1();
        }
        cp2.e eVar = k4Var.C;
        if (eVar != null) {
            eVar.v1();
        }
        av avVar = k4Var.f210454t;
        if (avVar != null) {
            List list3 = ((t4) k4Var.c(t4.class)).f444089m;
            kotlin.jvm.internal.o.f(list3, "<get-highLightCheerList>(...)");
            ah0.v.V(new zu(avVar, list3));
        }
        com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = k4Var.N;
        if (s3Var != null) {
            s3Var.f108212y.n();
        }
        ((xj2.j2) k4Var.c(xj2.j2.class)).A3();
        iv ivVar = k4Var.O;
        if (ivVar != null) {
            ivVar.x1();
        }
        a80 a80Var = k4Var.f210456v;
        if (a80Var != null && (h1Var = a80Var.f105943r) != null) {
            h1Var.g();
        }
        td2.a aVar2 = k4Var.f389172c;
        if (aVar2 != null) {
            aj0.c.e(aVar2, aj0.b.L2, null, 2, null);
        }
        n6 n6Var = k4Var.f210458x;
        if (n6Var != null) {
            n6Var.t1(((zd2.v0) k4Var.c(zd2.v0.class)).f444223t3.f443949c);
        }
        av avVar2 = k4Var.f210454t;
        if (avVar2 != null) {
            avVar2.D1();
        }
        za0 za0Var = k4Var.f210438j;
        if (za0Var != null) {
            za0.N1(za0Var, null, false, 3, null);
        }
        za0 za0Var2 = k4Var.f210438j;
        if (za0Var2 != null) {
            za0Var2.t1();
        }
        com.tencent.mm.plugin.finder.live.plugin.w0 w0Var = k4Var.E;
        if (w0Var != null && (aVar = w0Var.f108784p) != null) {
            ((p62.l) aVar).f();
        }
        com.tencent.mm.plugin.finder.live.plugin.s3 s3Var2 = k4Var.N;
        if (s3Var2 != null) {
            s3Var2.E1();
        }
        com.tencent.mm.plugin.finder.live.plugin.s3 s3Var3 = k4Var.N;
        if (s3Var3 != null) {
            s3Var3.A1();
        }
        return oh5.f0.f319900a;
    }
}
