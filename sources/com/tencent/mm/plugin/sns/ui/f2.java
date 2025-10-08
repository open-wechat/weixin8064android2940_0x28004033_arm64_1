package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f158503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f158504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f158505f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(h2 h2Var, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f158504e = h2Var;
        this.f158505f = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        f2 f2Var = new f2(this.f158504e, this.f158505f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        return f2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        Object objInvokeSuspend = ((f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f158503d;
        h2 h2Var = this.f158504e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            e2 e2Var = new e2(h2Var, null);
            this.f158503d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, e2Var, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlin.jvm.internal.o.f(obj, "withContext(...)");
        Bitmap bitmap = (Bitmap) obj;
        SnsMethodCalculate.markStartTimeMs("access$getBitmapContainer$p", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        HashMap map = h2Var.f158676q;
        SnsMethodCalculate.markEndTimeMs("access$getBitmapContainer$p", "com.tencent.mm.plugin.sns.ui.ExceprtWidget");
        String strO = h2.o(h2Var);
        if (strO == null) {
            kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
            throw null;
        }
        map.put(strO, bitmap);
        if (pw3.x0.f(bitmap)) {
            ImageView imageView = this.f158505f;
            if ((imageView != null ? imageView.getTag() : null) != null && (imageView.getTag() instanceof String)) {
                Object tag = imageView.getTag();
                String strO2 = h2.o(h2Var);
                if (strO2 == null) {
                    kotlin.jvm.internal.o.o(ConstantsKinda.INTENT_LITEAPP_PATH);
                    throw null;
                }
                if (kotlin.jvm.internal.o.b(tag, strO2)) {
                    imageView.setImageBitmap(bitmap);
                }
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.ExceprtWidget$initView$1");
        return f0Var;
    }
}
