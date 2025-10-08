package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class mj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f127112d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj(fl flVar) {
        super(0);
        this.f127112d = flVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f127112d.getIntent().getIntExtra("FROM_SCENE_KEY", 2));
    }
}
