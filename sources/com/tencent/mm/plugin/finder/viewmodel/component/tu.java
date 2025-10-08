package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes3.dex */
public final class tu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ av f127946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(av avVar) {
        super(0);
        this.f127946d = avVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f127946d.getIntent().getBooleanExtra("EXTRA_FROM_GUIDE", false));
    }
}
