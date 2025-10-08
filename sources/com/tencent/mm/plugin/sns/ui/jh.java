package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.text.SpannableString;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class jh extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lh f159581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f159582e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SpannableString f159583f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f159584g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh(lh lhVar, CharSequence charSequence, SpannableString spannableString, String str, Continuation continuation) {
        super(2, continuation);
        this.f159581d = lhVar;
        this.f159582e = charSequence;
        this.f159583f = spannableString;
        this.f159584g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        jh jhVar = new jh(this.f159581d, this.f159582e, this.f159583f, this.f159584g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        return jhVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        jh jhVar = (jh) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jhVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        lh lhVar = this.f159581d;
        ImageView imageView = lhVar.f157400d.f158627a;
        Context context = lhVar.getContext();
        CharSequence charSequence = this.f159582e;
        imageView.setContentDescription(context.getString(R.string.j9d, charSequence));
        lhVar.f157400d.f158628b.setText(this.f159583f);
        lhVar.f157400d.f158629c.setText(charSequence);
        if (lhVar.f157409p) {
            lhVar.f157400d.f158630d.setVisibility(0);
            lhVar.f157400d.f158630d.setText(this.f159584g);
        } else {
            lhVar.f157400d.f158630d.setVisibility(8);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.SnsHeaderImprove$setUserName$1$2");
        return f0Var;
    }
}
