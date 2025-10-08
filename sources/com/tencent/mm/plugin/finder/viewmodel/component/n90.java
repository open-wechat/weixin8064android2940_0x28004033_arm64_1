package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;

/* loaded from: classes2.dex */
public final class n90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f127179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f127180e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n90(Context context, boolean z16) {
        super(1);
        this.f127179d = context;
        this.f127180e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Context context = this.f127179d;
        if ((context == null || it.getF118012z() == context.hashCode()) && (it.getParentView() instanceof xm2.h9)) {
            it.setMute(this.f127180e);
        }
        return Boolean.FALSE;
    }
}
