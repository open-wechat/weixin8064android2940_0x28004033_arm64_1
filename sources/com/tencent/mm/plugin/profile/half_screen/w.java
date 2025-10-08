package com.tencent.mm.plugin.profile.half_screen;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModImageDescriptionUI f144777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ModImageDescriptionUI modImageDescriptionUI) {
        super(1);
        this.f144777d = modImageDescriptionUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rf3.h it = (rf3.h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ModImageDescriptionUI modImageDescriptionUI = this.f144777d;
        ((ArrayList) modImageDescriptionUI.f144641t).remove(it);
        modImageDescriptionUI.onChange();
        return oh5.f0.f319900a;
    }
}
