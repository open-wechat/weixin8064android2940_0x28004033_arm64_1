package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.text.SpannableString;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class kh extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f159656d;

    /* renamed from: e */
    public final /* synthetic */ lh f159657e;

    /* renamed from: f */
    public final /* synthetic */ String f159658f;

    /* renamed from: g */
    public final /* synthetic */ String f159659g;

    /* renamed from: h */
    public final /* synthetic */ String f159660h;

    /* renamed from: i */
    public final /* synthetic */ String f159661i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh(lh lhVar, String str, String str2, String str3, String str4, Continuation continuation) {
        super(2, continuation);
        this.f159657e = lhVar;
        this.f159658f = str;
        this.f159659g = str2;
        this.f159660h = str3;
        this.f159661i = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        kh khVar = new kh(this.f159657e, this.f159658f, this.f159659g, this.f159660h, this.f159661i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        return khVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        Object objInvokeSuspend = ((kh) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f159656d;
        String str = this.f159658f;
        lh lhVar = this.f159657e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            lhVar.f157402f = wk5.n0.q0(str).toString();
            String str2 = this.f159659g;
            wk5.n0.q0(str2).toString();
            lhVar.getClass();
            lhVar.f157407n = kotlin.jvm.internal.o.b(str2, str);
            SnsCoverContainerLayout snsCoverContainerLayout = lhVar.f157400d.f158637k;
            Boolean isCoverPreview = lhVar.A;
            kotlin.jvm.internal.o.f(isCoverPreview, "isCoverPreview");
            snsCoverContainerLayout.setPreview(isCoverPreview.booleanValue());
            lhVar.f157400d.f158637k.c(lhVar.f157407n, str);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            ih ihVar = new ih(lhVar, null);
            this.f159656d = 1;
            if (kotlinx.coroutines.l.g(f3Var, ihVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                lhVar.f157408o = false;
                com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = com.tencent.mm.plugin.sns.model.l4.hc().R0(str);
                if (lhVar.f157409p && (com.tencent.mm.sdk.platformtools.x8.K0(y1VarR0.field_bgUrl) || com.tencent.mm.sdk.platformtools.x8.K0(y1VarR0.field_imBGmd5sum) || com.tencent.mm.sdk.platformtools.x8.K0(y1VarR0.field_imBGfileid))) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsHeader", "openim bg error, do not show like btn", null);
                    lhVar.f157408o = true;
                }
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        str.length();
        if (str.length() > 0) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            String strV0 = (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.l2())) ? pw3.x0.v0(this.f159660h) : d3VarN.l2();
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = lhVar.getContext();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strV0);
            ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
            CharSequence charSequenceDa = ((ia0.f1) k0Var).da(lhVar.f157400d.f158629c, this.f159658f, spannableStringI, s44.c.SNS_TIMELINE_NICK, (int) (r13.getTextSize() * 1.15d));
            lhVar.f157409p = com.tencent.mm.storage.d3.d4(str);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = lhVar.getContext();
            float textSize = lhVar.f157400d.f158628b.getTextSize();
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, this.f159661i, textSize);
            String strA = vx0.g.a(d3VarN);
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
            jh jhVar = new jh(this.f159657e, charSequenceDa, spannableStringJ, strA, null);
            this.f159656d = 2;
            if (kotlinx.coroutines.l.g(f3Var2, jhVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
                return aVar;
            }
            lhVar.f157408o = false;
            com.tencent.mm.plugin.sns.storage.y1 y1VarR02 = com.tencent.mm.plugin.sns.model.l4.hc().R0(str);
            if (lhVar.f157409p) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsHeader", "openim bg error, do not show like btn", null);
                lhVar.f157408o = true;
            }
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1");
        return f0Var2;
    }
}
