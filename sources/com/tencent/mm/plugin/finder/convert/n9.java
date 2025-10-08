package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHorizontalVideoDrawerUIC;

/* loaded from: classes2.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(c75.s0 s0Var) {
        super(4);
        this.f98397d = s0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        MotionEvent motionEvent = (MotionEvent) obj;
        MotionEvent motionEvent2 = (MotionEvent) obj2;
        float fFloatValue = ((Number) obj3).floatValue();
        float fFloatValue2 = ((Number) obj4).floatValue();
        Context context = this.f98397d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = (FinderHorizontalVideoDrawerUIC) zVar.a((AppCompatActivity) context).e(FinderHorizontalVideoDrawerUIC.class);
        return Boolean.valueOf(finderHorizontalVideoDrawerUIC != null ? finderHorizontalVideoDrawerUIC.G3(motionEvent, motionEvent2, fFloatValue, fFloatValue2) : false);
    }
}
