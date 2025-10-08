package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import b13.k;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class PoiHeaderView extends RelativeLayout {

    /* renamed from: d */
    public final Context f135954d;

    /* renamed from: e */
    public TextView f135955e;

    /* renamed from: f */
    public String f135956f;

    /* renamed from: g */
    public String f135957g;

    /* renamed from: h */
    public SimpleImageView f135958h;

    public PoiHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135956f = "";
        this.f135957g = "";
        this.f135954d = context;
        View viewInflate = View.inflate(context, R.layout.c_1, this);
        this.f135955e = (TextView) viewInflate.findViewById(R.id.gz9);
        this.f135958h = (SimpleImageView) viewInflate.findViewById(R.id.gyt);
        this.f135955e.setVisibility(8);
        this.f135958h.setVisibility(8);
        setVisibility(8);
        setOnClickListener(new k(this));
    }

    public void setViewUrl(String str) {
        this.f135957g = str;
    }
}
