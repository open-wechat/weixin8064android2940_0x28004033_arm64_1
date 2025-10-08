package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import js1.g;
import r75.a0;
import ss1.n;

/* loaded from: classes9.dex */
public class NoTaskLayout extends RelativeLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f92014d;

    /* renamed from: e, reason: collision with root package name */
    public BottomEntranceView f92015e;

    public NoTaskLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f92014d = (ImageView) findViewById(R.id.ha_);
        this.f92015e = (BottomEntranceView) findViewById(R.id.aua);
        n.a(this.f92014d, "download_non_task");
    }

    public void setData(g gVar) {
        this.f92015e.setData(gVar);
    }
}
