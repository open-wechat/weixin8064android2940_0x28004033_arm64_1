package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f158450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f158450d = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        e2 e2Var = new e2(this.f158450d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        return e2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        Object objInvokeSuspend = ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h2 h2Var = this.f158450d;
        String strO = h2.o(h2Var);
        if (strO == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(strO);
        int i16 = optionsJ0.outWidth;
        int i17 = optionsJ0.outHeight;
        int iA = s65.x.a(h2Var.f159994d, is4.a.f(r6, R.dimen.f37417ab2));
        double d16 = (iA * 1.0d) / i16;
        float fB = s65.x.b(h2Var.f159994d, i17);
        double d17 = fB * d16;
        if (d17 < i17) {
            fB = (float) d17;
        }
        String strO2 = h2.o(h2Var);
        if (strO2 == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(strO2, iA, (int) fB, false);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1$bitmap$1");
        return bitmapO;
    }
}
