package com.tencent.mm.plugin.profile.half_screen;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ModImageDescriptionUI f144739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ModImageDescriptionUI modImageDescriptionUI) {
        super(1);
        this.f144739d = modImageDescriptionUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            this.f144739d.finish();
        }
        return oh5.f0.f319900a;
    }
}
