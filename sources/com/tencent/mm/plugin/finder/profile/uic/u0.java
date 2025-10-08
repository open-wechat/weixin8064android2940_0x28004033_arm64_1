package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.c61;

/* loaded from: classes2.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f117367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117368e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC, Continuation continuation) {
        super(2, continuation);
        this.f117368e = finderProfileAllLayoutUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f117368e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object objB;
        com.tencent.mm.modelbase.o oVar;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.o oVar2;
        com.tencent.mm.protobuf.f fVar2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f117367d;
        FinderProfileAllLayoutUIC finderProfileAllLayoutUIC = this.f117368e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity context = finderProfileAllLayoutUIC.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
            if (n2Var != null) {
                n2Var.B3(11847, 10, 1);
            }
            int intExtra = finderProfileAllLayoutUIC.getIntent().getIntExtra("finder_from_feed_type", 0);
            boolean zHasExtra = finderProfileAllLayoutUIC.getIntent().hasExtra("finder_from_session_buffer");
            oh5.g gVar = finderProfileAllLayoutUIC.f116493d;
            String stringExtra = zHasExtra ? finderProfileAllLayoutUIC.getIntent().getStringExtra("finder_from_session_buffer") : ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(finderProfileAllLayoutUIC.I3(), ((al2) ((oh5.n) gVar).getValue()).getInteger(7));
            String username = finderProfileAllLayoutUIC.getUsername();
            String str = username == null ? "" : username;
            AppCompatActivity activity = finderProfileAllLayoutUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            g32.n1 n1Var = new g32.n1(str, ((jz) zVar.a(activity).a(jz.class)).J3().getInteger(8), finderProfileAllLayoutUIC.I3(), intExtra == 1 ? ((Number) ((oh5.n) finderProfileAllLayoutUIC.f116500n).getValue()).longValue() : 0L, stringExtra == null ? "" : stringExtra, (al2) ((oh5.n) gVar).getValue());
            this.f117367d = 1;
            objB = ch0.h.b(n1Var, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        com.tencent.mm.modelbase.f fVar3 = (com.tencent.mm.modelbase.f) objB;
        Activity context2 = finderProfileAllLayoutUIC.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var2 = (n2) zVar2.a((AppCompatActivity) context2).e(n2.class);
        if (n2Var2 != null) {
            int i17 = fVar3.f66521b;
            com.tencent.mm.modelbase.i iVar = fVar3.f66525f;
            Integer num = (iVar == null || (oVar2 = iVar.f66557f) == null || (fVar2 = oVar2.f66620a.f66594a) == null) ? null : new Integer(fVar2.computeSize());
            com.tencent.mm.modelbase.i iVar2 = fVar3.f66525f;
            n2Var2.D3(11847, i17, new qp2.g(num, (iVar2 == null || (oVar = iVar2.f66557f) == null || (fVar = oVar.f66621b.f66604a) == null) ? null : new Integer(fVar.computeSize()), qp2.j.f338748r.a(fVar3)));
        }
        if (fVar3.f66520a == 0 && fVar3.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileAllLayoutUIC", "homePage success", null);
            finderProfileAllLayoutUIC.M3((c61) fVar3.f66523d);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileAllLayoutUIC", "homePage errCode: " + fVar3.f66521b + ", errType: " + fVar3.f66520a + ", errMsg: " + fVar3.f66522c, null);
            finderProfileAllLayoutUIC.L3(false);
        }
        return oh5.f0.f319900a;
    }
}
