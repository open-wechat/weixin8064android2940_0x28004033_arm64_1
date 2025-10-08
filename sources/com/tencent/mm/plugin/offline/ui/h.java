package com.tencent.mm.plugin.offline.ui;

import android.graphics.Rect;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f143826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckBox f143827e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f143828f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143829g;

    public h(OfflineAlertView offlineAlertView, TextView textView, CheckBox checkBox, View view) {
        this.f143829g = offlineAlertView;
        this.f143826d = textView;
        this.f143827e = checkBox;
        this.f143828f = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.f143826d;
        if (textView.getLineCount() > 1) {
            CheckBox checkBox = this.f143827e;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) checkBox.getLayoutParams();
            if (layoutParams != null) {
                Rect rect = new Rect();
                textView.getLineBounds(0, rect);
                int iHeight = (rect.height() - layoutParams.height) / 2;
                layoutParams.gravity = 48;
                layoutParams.topMargin = iHeight;
                checkBox.setLayoutParams(layoutParams);
            }
        }
        OfflineAlertView offlineAlertView = this.f143829g;
        LinearLayout linearLayout = (LinearLayout) offlineAlertView.findViewById(R.id.chq);
        if (linearLayout == null) {
            return;
        }
        View view = this.f143828f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineAlertView", "showOpenAlertView: qrCodeView.getHeight%s %s", Integer.valueOf(view.getHeight()), Integer.valueOf(linearLayout.getHeight()));
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (linearLayout.getHeight() > view.getHeight()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OfflineAlertView", "don't modify alert height", null);
            layoutParams2.height = linearLayout.getHeight();
            linearLayout.setLayoutParams(layoutParams2);
        } else if (linearLayout.getHeight() > 0) {
            layoutParams2.height = view.getHeight();
            linearLayout.setLayoutParams(layoutParams2);
            View viewFindViewById = offlineAlertView.findViewById(R.id.f43714p21);
            View viewFindViewById2 = offlineAlertView.findViewById(R.id.f43715p22);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams3.weight = 67.0f;
            viewFindViewById.setLayoutParams(layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) viewFindViewById2.getLayoutParams();
            layoutParams4.weight = 56.0f;
            viewFindViewById2.setLayoutParams(layoutParams4);
        }
        z zVar = offlineAlertView.f143693h;
        if (zVar != null) {
            ((i1) zVar).a();
        }
    }
}
