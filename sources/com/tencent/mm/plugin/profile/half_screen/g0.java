package com.tencent.mm.plugin.profile.half_screen;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f144686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModImageDescriptionUI f144687e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(String str, ModImageDescriptionUI modImageDescriptionUI) {
        super(1);
        this.f144686d = str;
        this.f144687e = modImageDescriptionUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String compressPath = (String) obj;
        kotlin.jvm.internal.o.g(compressPath, "compressPath");
        rf3.h hVarA = rf3.h.f344941m.a(this.f144686d, compressPath);
        if (hVarA != null) {
            hVarA.f344947i = 1;
            t tVar = ModImageDescriptionUI.f144638w;
            ModImageDescriptionUI modImageDescriptionUI = this.f144687e;
            ((rf3.j) ((oh5.n) modImageDescriptionUI.f144642u).getValue()).f344951f = hVarA;
            modImageDescriptionUI.onChange();
        }
        return oh5.f0.f319900a;
    }
}
