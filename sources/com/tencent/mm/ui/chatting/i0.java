package com.tencent.mm.ui.chatting;

import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.nio.charset.StandardCharsets;

/* loaded from: classes10.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final Button f189598a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f189599b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f189600c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f189601d;

    public i0(AppAttachNewDownloadUI appAttachNewDownloadUI, Button button, TextView textView) {
        this.f189601d = appAttachNewDownloadUI;
        this.f189598a = button;
        this.f189599b = textView;
        if (textView != null) {
            if (((int) Math.floor(((((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MsgFileExpiredInterval", 432000) - nt0.kc.f(appAttachNewDownloadUI.f186492w.getCreateTime() / 1000)) * 1.0d) / 86400.0d)) >= 1) {
                textView.setText("");
            } else {
                textView.setText("");
            }
        }
    }

    public void a(int i16) {
        Button button = this.f189598a;
        if (button != null) {
            button.setVisibility(i16);
        }
        TextView textView = this.f189599b;
        if (textView != null && !textView.getText().toString().isEmpty()) {
            textView.setVisibility(i16);
        }
        if (textView.getVisibility() != 8) {
            ((LinearLayout.LayoutParams) button.getLayoutParams()).bottomMargin = 0;
        } else {
            ((LinearLayout.LayoutParams) button.getLayoutParams()).bottomMargin = is4.a.h(textView.getContext(), R.dimen.f36474bu);
        }
    }

    public void b(boolean z16) {
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f189601d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "showErrorTip overtime %s", Long.valueOf(appAttachNewDownloadUI.f186492w.getMsgId()));
        Button button = this.f189598a;
        if (button != null) {
            button.setVisibility(4);
        }
        TextView textView = this.f189599b;
        if (textView != null) {
            textView.setVisibility(0);
            if (z16) {
                textView.setText(R.string.cew);
                appAttachNewDownloadUI.p7(17, -1);
            } else {
                textView.setText(R.string.cex);
                String str = appAttachNewDownloadUI.D;
                if (str == null || str.getBytes(StandardCharsets.UTF_8).length <= 255) {
                    ql3.f.INSTANCE.c(31328, 3, 5000);
                } else {
                    textView.setText(R.string.f47168le2);
                }
            }
            textView.setTextColor(appAttachNewDownloadUI.getResources().getColor(R.color.Red_120));
            if (this.f189600c) {
                return;
            }
            this.f189600c = true;
            appAttachNewDownloadUI.p7(8, 6);
        }
    }
}
