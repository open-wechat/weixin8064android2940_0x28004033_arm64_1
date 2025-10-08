package com.tencent.mm.plugin.collect.reward.ui;

import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes3.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f90920d;

    public x(z zVar) {
        this.f90920d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        QrRewardMainUI qrRewardMainUI = this.f90920d.f90922a;
        if (!qrRewardMainUI.H) {
            ScrollView scrollView = (ScrollView) ((ViewStub) qrRewardMainUI.findViewById(R.id.lg9)).inflate();
            qrRewardMainUI.f90828v = scrollView;
            TextView textView = (TextView) scrollView.findViewById(R.id.lge);
            String strK = r1.K(r1.z(qrRewardMainUI.f90813J), 10);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = qrRewardMainUI.getString(R.string.hp9, strK);
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(qrRewardMainUI, string, textSize));
            qrRewardMainUI.H = true;
        }
        ImageView imageView = (ImageView) qrRewardMainUI.f90828v.findViewById(R.id.lgb);
        ViewGroup viewGroup = (ViewGroup) qrRewardMainUI.f90828v.findViewById(R.id.lgu);
        if (!x8.K0(qrRewardMainUI.C)) {
            TextView textView2 = (TextView) qrRewardMainUI.f90828v.findViewById(R.id.lgd);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String string2 = qrRewardMainUI.getString(R.string.hpj, qrRewardMainUI.C);
            float textSize2 = qrRewardMainUI.f90824r.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(qrRewardMainUI, string2, textSize2));
        }
        qrRewardMainUI.f90828v.setVisibility(4);
        x3.i(new r(qrRewardMainUI, viewGroup, imageView), 250L);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14721, 1, 5);
    }
}
