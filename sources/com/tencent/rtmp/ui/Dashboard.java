package com.tencent.rtmp.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes6.dex */
public class Dashboard extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    final StringBuilder f201884a;

    /* renamed from: b, reason: collision with root package name */
    TextView f201885b;

    /* renamed from: c, reason: collision with root package name */
    TextView f201886c;

    /* renamed from: d, reason: collision with root package name */
    private final SimpleDateFormat f201887d;

    /* renamed from: e, reason: collision with root package name */
    private ScrollView f201888e;

    /* renamed from: f, reason: collision with root package name */
    private int f201889f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f201890g;

    public Dashboard(Context context) {
        this(context, null);
    }

    public final void a(int i16, int i17, int i18, int i19) {
        TextView textView = this.f201885b;
        if (textView != null) {
            textView.setPadding(i16, i17, i18, 0);
        }
        ScrollView scrollView = this.f201888e;
        if (scrollView != null) {
            scrollView.setPadding(i16, 0, i18, i19);
        }
    }

    public void setEventTextSize(float f16) {
        TextView textView = this.f201886c;
        if (textView != null) {
            textView.setTextSize(f16);
        }
    }

    public void setMessageMaxLength(int i16) {
        this.f201889f = i16;
    }

    public void setShowLevel(int i16) {
        if (i16 == 0) {
            TextView textView = this.f201885b;
            if (textView != null) {
                textView.setVisibility(4);
            }
            ScrollView scrollView = this.f201888e;
            if (scrollView != null) {
                scrollView.setVisibility(4);
            }
            setVisibility(4);
            return;
        }
        if (i16 != 1) {
            a();
            this.f201885b.setVisibility(0);
            this.f201888e.setVisibility(0);
            setVisibility(0);
            return;
        }
        a();
        this.f201885b.setVisibility(0);
        this.f201888e.setVisibility(4);
        setVisibility(0);
    }

    public void setStatusText(CharSequence charSequence) {
        TextView textView = this.f201885b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setStatusTextSize(float f16) {
        TextView textView = this.f201885b;
        if (textView != null) {
            textView.setTextSize(f16);
        }
    }

    public Dashboard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f201884a = new StringBuilder();
        this.f201887d = new SimpleDateFormat("HH:mm:ss.SSS", Locale.ENGLISH);
        this.f201889f = 3000;
        this.f201890g = false;
        setOrientation(1);
        setVisibility(8);
    }

    private void a() {
        if (this.f201885b != null) {
            return;
        }
        this.f201885b = new TextView(getContext());
        this.f201886c = new TextView(getContext());
        this.f201888e = new ScrollView(getContext());
        this.f201885b.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f201885b.setTextColor(-49023);
        this.f201885b.setTypeface(Typeface.MONOSPACE);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        this.f201888e.setPadding(0, 10, 0, 0);
        this.f201888e.setLayoutParams(layoutParams);
        this.f201888e.setVerticalScrollBarEnabled(true);
        this.f201888e.setScrollbarFadingEnabled(true);
        this.f201886c.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f201886c.setTextColor(-49023);
        this.f201888e.addView(this.f201886c);
        addView(this.f201885b);
        addView(this.f201888e);
        if (this.f201884a.length() <= 0) {
            this.f201884a.append("liteav sdk version:\n");
        }
        this.f201886c.setText(this.f201884a.toString());
    }
}
