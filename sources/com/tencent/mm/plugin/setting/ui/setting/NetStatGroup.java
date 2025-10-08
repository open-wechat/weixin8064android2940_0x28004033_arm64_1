package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class NetStatGroup extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f150781d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f150782e;

    public NetStatGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(context, R.layout.c7g, this);
        this.f150781d = (LinearLayout) findViewById(R.id.gtt);
        TextView textView = (TextView) findViewById(R.id.cql);
        this.f150782e = textView;
        textView.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.f36665h2));
    }
}
