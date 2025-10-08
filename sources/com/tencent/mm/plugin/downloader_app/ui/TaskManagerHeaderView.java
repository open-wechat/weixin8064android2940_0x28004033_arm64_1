package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import ys1.c1;

/* loaded from: classes.dex */
public class TaskManagerHeaderView extends LinearLayout {
    public TaskManagerHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        ((TextView) LayoutInflater.from(getContext()).inflate(R.layout.bjc, (ViewGroup) this, true).findViewById(R.id.m4j)).setOnClickListener(new c1(this));
        View view = new View(getContext());
        view.setBackgroundColor(getResources().getColor(R.color.k6));
        addView(view, -1, 1);
    }
}
