package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y f166227d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MMSwitchBtn mMSwitchBtn = it instanceof MMSwitchBtn ? (MMSwitchBtn) it : null;
        return Boolean.valueOf(mMSwitchBtn != null ? mMSwitchBtn.f197967x : false);
    }
}
