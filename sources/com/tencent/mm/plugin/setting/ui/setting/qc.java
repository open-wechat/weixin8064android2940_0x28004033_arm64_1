package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;

/* loaded from: classes.dex */
public final class qc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final qc f151932d = new qc();

    public qc() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof SettingsHearingAidAudioCardView) {
            return (SettingsHearingAidAudioCardView) it;
        }
        return null;
    }
}
