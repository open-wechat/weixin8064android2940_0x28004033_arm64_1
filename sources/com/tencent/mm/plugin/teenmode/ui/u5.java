package com.tencent.mm.plugin.teenmode.ui;

import android.widget.ScrollView;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes.dex */
public final class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InputPanelLinearLayout f163251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f163252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ScrollView f163253f;

    public u5(InputPanelLinearLayout inputPanelLinearLayout, int i16, ScrollView scrollView) {
        this.f163251d = inputPanelLinearLayout;
        this.f163252e = i16;
        this.f163253f = scrollView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputPanelLinearLayout inputPanelLinearLayout = this.f163251d;
        Integer numValueOf = Integer.valueOf(inputPanelLinearLayout.getHeight());
        int i16 = this.f163252e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeGuardianInfoUI", "inputContainer.height: %d, screenHeight: %d", numValueOf, Integer.valueOf(i16));
        if (inputPanelLinearLayout.getHeight() > i16) {
            this.f163253f.scrollBy(0, inputPanelLinearLayout.getHeight() - i16);
        }
    }
}
