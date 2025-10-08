package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f65948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65949e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f65950f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l5 f65951g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(int i16, c1 c1Var, l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f65949e = i16;
        this.f65950f = c1Var;
        this.f65951g = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l3(this.f65949e, this.f65950f, this.f65951g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f65948d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1 c1Var = this.f65950f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = this.f65949e;
            b1.r1 r1Var = c1Var.f65783p;
            this.f65948d = 1;
            s1.x xVar = b1.r1.f10792t;
            int i18 = r1Var.f10797e;
            float f16 = b1.f1.f10660a;
            if (!(((float) i17) >= 0.0f)) {
                throw new IllegalArgumentException(("Index should be non-negative (" + i17 + ')').toString());
            }
            Object objA = x0.e3.a(r1Var, null, new b1.e1(r1Var, i17, i18, 0, null), this, 1, null);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c1Var.getClass();
        l5 data = this.f65951g;
        kotlin.jvm.internal.o.g(data, "data");
        if (!data.f65957c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onMoreTemplateItemSelected: click unselectable item", null);
        }
        if (data instanceof d5) {
            b7 b7Var = c1Var.f65793z;
            String str = data.f65955a;
            if (b7Var != null) {
                b7Var.a(this.f65949e, str);
            }
            d5 d5Var = (d5) data;
            String templateID = d5Var.f65827p.getTemplateID();
            l5 l5Var = c1Var.f65782o;
            if (kotlin.jvm.internal.o.b(templateID, l5Var != null ? l5Var.f65955a : null)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onMoreTemplateItemSelected: no need to select " + str, null);
            } else if (c1Var.f65770c) {
                c1Var.a(d5Var, new z0(c1Var, d5Var));
            } else {
                l5 l5Var2 = c1Var.f65782o;
                r rVar = l5Var2 != null ? l5Var2.f65956b : null;
                if (rVar != null) {
                    rVar.b(false);
                }
                data.f65956b.b(true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onTemplateSelected: id=" + d5Var.f65955a, null);
                kotlinx.coroutines.l.d(c1Var.f65768a, null, null, new a1(c1Var, d5Var, null), 3, null);
            }
        }
        return f0Var;
    }
}
