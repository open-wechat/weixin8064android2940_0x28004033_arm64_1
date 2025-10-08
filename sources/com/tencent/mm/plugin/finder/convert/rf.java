package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class rf extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98752d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(c75.s0 s0Var) {
        super(2);
        this.f98752d = s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        if (!((Boolean) obj).booleanValue()) {
            Context context = this.f98752d.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.viewmodel.component.sr) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.sr.class)).B3("VideoConvert");
        }
        return oh5.f0.f319900a;
    }
}
