package com.tencent.mm.plugin.profile.half_screen;

/* loaded from: classes.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModImageDescriptionUI f144661d;

    public c0(ModImageDescriptionUI modImageDescriptionUI) {
        this.f144661d = modImageDescriptionUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f144661d.onChange();
    }
}
