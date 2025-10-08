package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class qd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ vd f127503d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(vd vdVar) {
        super(0);
        this.f127503d = vdVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f127503d.getIntent().getBooleanExtra("KEY_FORCE_SHOW_MUSIC_FOLLOW_PAT", false));
    }
}
