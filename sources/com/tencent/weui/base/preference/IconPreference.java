package com.tencent.weui.base.preference;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.preference.Preference;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes.dex */
public class IconPreference extends Preference {
    public View A;
    public TextView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public ImageView F;
    public final int G;
    public final Context H;
    public final int I;

    /* renamed from: d, reason: collision with root package name */
    public final int f204096d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f204097e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f204098f;

    /* renamed from: g, reason: collision with root package name */
    public final String f204099g;

    /* renamed from: h, reason: collision with root package name */
    public final int f204100h;

    /* renamed from: i, reason: collision with root package name */
    public final int f204101i;

    /* renamed from: m, reason: collision with root package name */
    public final int f204102m;

    /* renamed from: n, reason: collision with root package name */
    public final int f204103n;

    /* renamed from: o, reason: collision with root package name */
    public final String f204104o;

    /* renamed from: p, reason: collision with root package name */
    public final String f204105p;

    /* renamed from: q, reason: collision with root package name */
    public final int f204106q;

    /* renamed from: r, reason: collision with root package name */
    public final int f204107r;

    /* renamed from: s, reason: collision with root package name */
    public final int f204108s;

    /* renamed from: t, reason: collision with root package name */
    public final int f204109t;

    /* renamed from: u, reason: collision with root package name */
    public final int f204110u;

    /* renamed from: v, reason: collision with root package name */
    public final int f204111v;

    /* renamed from: w, reason: collision with root package name */
    public final int f204112w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f204113x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f204114y;

    /* renamed from: z, reason: collision with root package name */
    public View f204115z;

    public IconPreference(Context context) {
        this(context, null);
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.h9o);
        this.F = imageView;
        if (imageView != null) {
            Drawable drawable = this.f204098f;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                this.F.setVisibility(0);
            } else if (getIcon() != null) {
                ImageView imageView2 = this.F;
                Drawable icon = getIcon();
                this.f204098f = icon;
                imageView2.setImageDrawable(icon);
                this.F.setVisibility(0);
            } else {
                this.F.setVisibility(8);
            }
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jlx);
        linearLayout.setMinimumHeight(view.getResources().getDimensionPixelSize(R.dimen.f36734j2));
        int i16 = this.G;
        if (i16 != -1) {
            linearLayout.setMinimumHeight(i16);
        }
        TextView textView = (TextView) view.findViewById(R.id.o58);
        this.E = textView;
        Context context = this.H;
        if (textView != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.E.setVisibility(this.f204101i);
            this.E.setText(this.f204099g);
            int i17 = this.f204100h;
            if (i17 != -1) {
                this.E.setBackgroundDrawable(context.getResources().getDrawable(i17));
            }
        }
        TextView textView2 = (TextView) view.findViewById(R.id.o5_);
        this.D = textView2;
        if (textView2 != null) {
            textView2.setVisibility(this.f204107r);
            this.D.setText(this.f204105p);
            int i18 = this.f204106q;
            if (i18 != -1) {
                this.D.setBackgroundDrawable(context.getResources().getDrawable(i18));
            }
            int i19 = this.f204108s;
            if (i19 != -1) {
                this.D.setTextColor(i19);
            }
            this.D.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        ImageView imageView3 = (ImageView) view.findViewById(R.id.o4r);
        this.f204113x = imageView3;
        imageView3.setVisibility(this.f204102m);
        int i26 = this.I;
        if (i26 != -1) {
            this.f204113x.setImageResource(i26);
        }
        this.f204097e = (ImageView) view.findViewById(R.id.h_s);
        this.f204114y = (ViewGroup) view.findViewById(R.id.m4_);
        View viewFindViewById = view.findViewById(R.id.m3q);
        this.A = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(this.f204112w));
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/weui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/weui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.m47);
        this.f204115z = viewFindViewById2;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(this.f204111v));
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/weui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/weui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((ImageView) view.findViewById(R.id.m38)).setVisibility(0);
        int i27 = this.f204096d;
        if (i27 != -1) {
            this.f204097e.setImageResource(i27);
        }
        this.f204097e.setVisibility(this.f204109t);
        this.f204114y.setVisibility(this.f204110u);
        this.B = (TextView) view.findViewById(android.R.id.title);
        TextView textView3 = (TextView) view.findViewById(R.id.f40666cu2);
        this.C = textView3;
        if (textView3 != null) {
            textView3.setVisibility(this.f204103n);
            this.C.setText(this.f204104o);
            this.C.setTextColor(context.getResources().getColor(R.color.f36062tk));
        }
        TextView textView4 = this.B;
        if (textView4 != null) {
            textView4.setTextColor(context.getResources().getColor(R.color.a0c));
        }
        view.setEnabled(true);
    }

    @Override // android.preference.Preference
    public View onCreateView(ViewGroup viewGroup) {
        View viewOnCreateView = super.onCreateView(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewOnCreateView.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(getContext(), R.layout.c_h, viewGroup2);
        return viewOnCreateView;
    }

    public IconPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IconPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f204096d = -1;
        this.f204097e = null;
        this.f204099g = "";
        this.f204100h = -1;
        this.f204101i = 8;
        this.f204102m = 8;
        this.f204103n = 8;
        this.f204104o = "";
        this.f204105p = "";
        this.f204106q = -1;
        this.f204107r = 8;
        this.f204108s = -1;
        this.f204109t = 8;
        this.f204110u = 8;
        this.f204111v = 8;
        this.f204112w = 8;
        this.f204113x = null;
        this.f204114y = null;
        this.f204115z = null;
        this.A = null;
        this.G = -1;
        this.I = -1;
        this.H = context;
        setLayoutResource(R.layout.byv);
    }
}
