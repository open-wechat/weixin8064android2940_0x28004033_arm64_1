package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;

/* loaded from: classes7.dex */
public class ap extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final MaskLayout f151394d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f151395e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f151396f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f151397g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f151398h;

    /* renamed from: i, reason: collision with root package name */
    public final LinearLayout f151399i;

    /* renamed from: m, reason: collision with root package name */
    public final CheckBox f151400m;

    /* renamed from: n, reason: collision with root package name */
    public final View f151401n;

    /* renamed from: o, reason: collision with root package name */
    public final LinearLayout f151402o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f151403p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(UnfamiliarContactDetailUI unfamiliarContactDetailUI, View view) {
        super(view);
        this.f151403p = unfamiliarContactDetailUI;
        this.f151401n = view;
        this.f151394d = (MaskLayout) view.findViewById(R.id.ca6);
        this.f151395e = (TextView) view.findViewById(R.id.cen);
        this.f151396f = (TextView) view.findViewById(R.id.f40515ca5);
        this.f151397g = (ImageView) view.findViewById(R.id.cfo);
        this.f151398h = (ImageView) view.findViewById(R.id.cfp);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.btg);
        this.f151399i = linearLayout;
        this.f151400m = (CheckBox) view.findViewById(R.id.btf);
        this.f151402o = (LinearLayout) view.findViewById(R.id.hhc);
        linearLayout.setOnClickListener(new yo(this, unfamiliarContactDetailUI));
        view.setOnClickListener(new zo(this, unfamiliarContactDetailUI));
    }
}
