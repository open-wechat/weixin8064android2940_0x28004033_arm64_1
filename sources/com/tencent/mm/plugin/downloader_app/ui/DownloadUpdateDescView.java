package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.model.q0;
import com.tencent.mm.sdk.platformtools.x8;
import r75.a0;
import ys1.x;
import ys1.y;

/* loaded from: classes9.dex */
public class DownloadUpdateDescView extends FrameLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f92011d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f92012e;

    /* renamed from: f, reason: collision with root package name */
    public q0 f92013f;

    public DownloadUpdateDescView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f92011d = (TextView) findViewById(R.id.ot7);
        TextView textView = (TextView) findViewById(R.id.ot6);
        this.f92012e = textView;
        textView.setOnClickListener(new x(this));
    }

    public void setData(q0 q0Var) {
        this.f92013f = q0Var;
        if (x8.K0(q0Var.f91950k)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f92011d.setMaxLines(2);
        this.f92012e.setVisibility(8);
        this.f92011d.setText(this.f92013f.f91950k);
        this.f92011d.post(new y(this));
    }
}
