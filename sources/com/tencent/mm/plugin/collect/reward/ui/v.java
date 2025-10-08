package com.tencent.mm.plugin.collect.reward.ui;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class v implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90918d;

    public v(QrRewardMainUI qrRewardMainUI) {
        this.f90918d = qrRewardMainUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        m2.j("MicroMsg.QrRewardMainUI", "action: %s", Integer.valueOf(i16));
        QrRewardMainUI qrRewardMainUI = this.f90918d;
        qrRewardMainUI.B = qrRewardMainUI.f90823q.getText().toString();
        qrRewardMainUI.O6();
        if (x8.K0(qrRewardMainUI.B)) {
            qrRewardMainUI.R6(true);
        }
        qrRewardMainUI.hideVKB();
        return false;
    }
}
