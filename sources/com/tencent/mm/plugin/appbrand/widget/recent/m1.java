package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class m1 extends h3 {

    /* renamed from: d */
    public final ImageView f86737d;

    /* renamed from: e */
    public final ImageView f86738e;

    /* renamed from: f */
    public final TextView f86739f;

    /* renamed from: g */
    public final View f86740g;

    /* renamed from: h */
    public final TextView f86741h;

    /* renamed from: i */
    public final ImageView f86742i;

    /* renamed from: m */
    public final /* synthetic */ BaseAppBrandRecentView f86743m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(BaseAppBrandRecentView baseAppBrandRecentView, View view) {
        super(view);
        this.f86743m = baseAppBrandRecentView;
        this.f86740g = view;
        view.setOnClickListener(new k1(this, baseAppBrandRecentView));
        view.setOnLongClickListener(new l1(this, baseAppBrandRecentView));
        view.getLayoutParams().width = baseAppBrandRecentView.getResources().getDisplayMetrics().widthPixels / 4;
        this.f86737d = (ImageView) view.findViewById(R.id.h5n);
        this.f86738e = (ImageView) view.findViewById(R.id.h62);
        this.f86739f = (TextView) view.findViewById(R.id.obc);
        this.f86741h = (TextView) view.findViewById(R.id.o2y);
        this.f86742i = (ImageView) view.findViewById(R.id.h_2);
    }
}
