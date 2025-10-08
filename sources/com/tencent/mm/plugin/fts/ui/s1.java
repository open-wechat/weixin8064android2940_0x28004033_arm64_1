package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class s1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f129847d;

    public s1(FTSChattingConvUI fTSChattingConvUI, View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.obc);
        this.f129847d = textView;
        textView.setOnClickListener(fTSChattingConvUI);
    }
}
