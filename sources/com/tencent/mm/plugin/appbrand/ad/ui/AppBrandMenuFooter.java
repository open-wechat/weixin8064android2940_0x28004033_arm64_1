package com.tencent.mm.plugin.appbrand.ad.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.x8;
import g11.a0;
import java.util.Map;
import wt0.d0;
import wt0.q0;

/* loaded from: classes8.dex */
public class AppBrandMenuFooter extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f70618d;

    public AppBrandMenuFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f70618d = LayoutInflater.from(context).inflate(R.layout.f44147fh, this);
    }

    public void setPageView(h7 h7Var) {
        TextView textView = (TextView) this.f70618d.findViewById(R.id.k3f);
        String appId = h7Var.getAppId();
        Map map = g11.j.f235055a;
        String str = a0.b(appId).f235023d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        d0.f417016a.a((ImageView) this.f70618d.findViewById(R.id.h5n), a0.b(h7Var.getAppId()).f235022c, R.drawable.f37604cr, q0.f417042d);
    }
}
