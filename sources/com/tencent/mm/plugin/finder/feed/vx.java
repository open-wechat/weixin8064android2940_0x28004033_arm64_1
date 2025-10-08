package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class vx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f105077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx(yx yxVar) {
        super(0);
        this.f105077d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f105077d.f105314g.getIntent().getIntExtra("KEY_TARGET_TAB_TYPE", 4));
    }
}
