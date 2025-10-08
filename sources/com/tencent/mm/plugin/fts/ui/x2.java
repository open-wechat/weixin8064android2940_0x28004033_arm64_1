package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class x2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f129999d;

    public x2(FTSServiceNotifyUI fTSServiceNotifyUI, View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.obc);
        this.f129999d = textView;
        textView.setTextSize(17.0f);
        textView.setOnClickListener(fTSServiceNotifyUI);
    }
}
