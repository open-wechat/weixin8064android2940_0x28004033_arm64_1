package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ExdeviceLikeView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f93745d;

    /* renamed from: e, reason: collision with root package name */
    public int f93746e;

    /* renamed from: f, reason: collision with root package name */
    public h3 f93747f;

    /* renamed from: g, reason: collision with root package name */
    public int f93748g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f93749h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f93750i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressBar f93751m;

    public ExdeviceLikeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f93748g = 2;
        this.f93745d = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a9x, (ViewGroup) this, true);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f40836dj3);
        this.f93749h = textView;
        kotlin.jvm.internal.o.g(textView, "textView");
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Object systemService = context2.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        textView.setTextSize(1, (displayMetrics.density * 14.0f) / context2.getResources().getDisplayMetrics().density);
        this.f93750i = (ImageView) viewInflate.findViewById(R.id.f40835dj2);
        this.f93751m = (ProgressBar) viewInflate.findViewById(R.id.dj6);
        setOnClickListener(new g3(this));
    }

    public void setLikeNum(int i16) {
        this.f93746e = i16;
        String str = "" + this.f93746e;
        if (this.f93746e < 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExdeviceLikeView", "hy: like num is negative. set to 0", null);
            str = "0";
        } else if (i16 > 999) {
            str = "999+";
        }
        if (this.f93746e <= 0) {
            this.f93749h.setVisibility(8);
        } else {
            this.f93749h.setVisibility(0);
        }
        this.f93749h.setText(str);
    }

    public void setOnLikeViewClickListener(h3 h3Var) {
        this.f93747f = h3Var;
    }

    public void setSelfLikeState(int i16) {
        this.f93748g = i16;
        if (i16 == 1) {
            this.f93751m.setVisibility(8);
            this.f93749h.setVisibility(0);
            this.f93750i.setVisibility(0);
            this.f93750i.setImageResource(R.raw.device_rank_item_liked);
            return;
        }
        if (i16 == 0) {
            this.f93751m.setVisibility(8);
            this.f93749h.setVisibility(0);
            this.f93750i.setVisibility(0);
            this.f93750i.setImageResource(R.raw.device_rank_item_unliked);
            return;
        }
        if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExdeviceLikeView", "hy: error state", null);
            return;
        }
        this.f93749h.setVisibility(8);
        this.f93751m.setVisibility(0);
        this.f93750i.setVisibility(8);
    }

    public ExdeviceLikeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
