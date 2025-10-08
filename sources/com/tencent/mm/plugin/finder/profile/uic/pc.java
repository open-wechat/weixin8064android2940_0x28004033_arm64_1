package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class pc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ zc f117229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(zc zcVar) {
        super(0);
        this.f117229d = zcVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f117229d.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false));
    }
}
