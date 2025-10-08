package com.tencent.mm.mj_template.sns.compose.widget;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f65886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f65887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f65888f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f65889g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(androidx.paging.compose.e eVar, c1 c1Var, di5.p pVar, di5.p pVar2) {
        super(1);
        this.f65886d = eVar;
        this.f65887e = c1Var;
        this.f65888f = pVar;
        this.f65889g = pVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b1.t0 LazyVerticalGrid = (b1.t0) obj;
        kotlin.jvm.internal.o.g(LazyVerticalGrid, "$this$LazyVerticalGrid");
        androidx.paging.compose.e eVar = this.f65886d;
        int iC = eVar.c();
        v2 v2Var = new v2(eVar);
        di5.p pVar = this.f65888f;
        di5.p pVar2 = this.f65889g;
        c1 c1Var = this.f65887e;
        b1.r0.b(LazyVerticalGrid, iC, v2Var, null, null, q1.i.c(581608132, true, new b3(eVar, c1Var, pVar, pVar2)), 12, null);
        List list = ((z4.u0) ((j1.p4) eVar.f7392b).getValue()).f441780g;
        if (((l5) ph5.n0.i0(list)) instanceof b5) {
            b1.r0.a(LazyVerticalGrid, "@@@no_more_template_item@@@", new c3(c1Var), null, l0.f65933c, 4, null);
        } else {
            int iC2 = eVar.c();
            boolean z16 = !c1Var.f65787t;
            if (c1Var.f65769b && iC2 == 0 && z16) {
                a5 a5Var = a5.f65742e;
                b1.r0.a(LazyVerticalGrid, a5Var.f65955a, null, null, q1.i.c(-395050644, true, new f3(c1Var, a5Var)), 6, null);
                iC2 = 1;
            }
            int i16 = c1Var.f65785r;
            int i17 = i16 - (iC2 % i16);
            if (i17 > 0 && i17 < i16) {
                b1.r0.b(LazyVerticalGrid, i17, g3.f65861d, null, null, l0.f65934d, 12, null);
            }
            b1.r0.a(LazyVerticalGrid, "@@@loading_more_template_placeholder_item_left@@@", null, null, l0.f65935e, 6, null);
            if ((eVar.d().f441397c instanceof z4.w0) || z16) {
                b1.r0.a(LazyVerticalGrid, new h3("@@@loading_more@@@"), null, null, l0.f65936f, 6, null);
            }
            b1.r0.a(LazyVerticalGrid, "@@@loading_more_template_placeholder_item_right@@@", null, null, l0.f65937g, 6, null);
        }
        int i18 = 0;
        if ((c1Var.f65792y && !c1Var.f65791x) && !kotlin.jvm.internal.o.b(c1Var.f65779l, "")) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b(((l5) it.next()).f65955a, c1Var.f65779l)) {
                    break;
                }
                i18++;
            }
            if (i18 >= 0) {
                kotlinx.coroutines.l.d(c1Var.f65768a, null, null, new u0(i18, c1Var, null), 3, null);
            }
        }
        if (eVar.c() > 0) {
            c1Var.f65787t = true;
        }
        return oh5.f0.f319900a;
    }
}
