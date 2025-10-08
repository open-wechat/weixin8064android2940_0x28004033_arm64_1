package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class u80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f127993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Class f127994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f127995f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u80(Class cls, Class cls2, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f127993d = cls;
        this.f127994e = cls2;
        this.f127995f = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Class cls;
        a74.b renderView;
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Class cls2 = this.f127993d;
        if ((cls2 == null || cls2.isAssignableFrom(it.getClass())) && (cls = this.f127994e) != null) {
            Class<?> cls3 = null;
            FinderThumbPlayerProxy finderThumbPlayerProxy = it instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) it : null;
            if (finderThumbPlayerProxy != null && (renderView = finderThumbPlayerProxy.getRenderView()) != null) {
                cls3 = renderView.getClass();
            }
            if (cls.isAssignableFrom(cls3)) {
                this.f127995f.f292775d++;
            }
        }
        return Boolean.FALSE;
    }
}
