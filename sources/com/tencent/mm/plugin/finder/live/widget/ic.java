package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class ic {

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f112070h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final bc f112071a;

    /* renamed from: b, reason: collision with root package name */
    public final View f112072b;

    /* renamed from: c, reason: collision with root package name */
    public final PopupWindow f112073c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f112074d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f112075e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f112076f;

    /* renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.q2 f112077g;

    public ic(bc builder) {
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f112071a = builder;
        View viewInflate = LayoutInflater.from(builder.f111323a).inflate(R.layout.cfy, (ViewGroup) null);
        this.f112072b = viewInflate;
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2, true);
        this.f112073c = popupWindow;
        this.f112074d = (ImageView) viewInflate.findViewById(R.id.a4x);
        this.f112075e = (ImageView) viewInflate.findViewById(R.id.a4q);
        this.f112076f = (TextView) viewInflate.findViewById(R.id.qbn);
        popupWindow.setOutsideTouchable(builder.f111334l);
    }

    public final void a(ImageView imageView, int i16) {
        Drawable drawable;
        Drawable drawable2 = imageView.getDrawable();
        LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
        if (layerDrawable != null && (drawable = layerDrawable.getDrawable(0)) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.f112071a.f111328f, PorterDuff.Mode.SRC_IN));
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = i16 - (imageView.getWidth() / 2);
        }
    }

    public final void b(View attachView, kotlinx.coroutines.x0 scope) {
        kotlin.jvm.internal.o.g(attachView, "attachView");
        kotlin.jvm.internal.o.g(scope, "scope");
        bc bcVar = this.f112071a;
        if ((bcVar.f111330h.length() == 0) || !attachView.isShown()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonGuideWidget", "showWidget msg: " + bcVar.f111330h + " isShown: " + attachView.isShown() + " attachView = " + attachView, null);
            return;
        }
        boolean z16 = bcVar.f111331i.length() > 0;
        HashMap map = f112070h;
        if (z16 && kotlin.jvm.internal.o.b(map.get(bcVar.f111331i), Boolean.TRUE)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveCommonGuideWidget", "showWidget has call show, key: " + bcVar.f111331i, null);
            return;
        }
        map.put(bcVar.f111331i, Boolean.TRUE);
        String str = bcVar.f111330h;
        TextView textView = this.f112076f;
        textView.setText(str);
        textView.setTextColor(bcVar.f111329g);
        this.f112072b.setOnClickListener(new ec(this, attachView));
        kotlinx.coroutines.l.d(scope, null, null, new hc(attachView, this, null), 3, null);
    }
}
