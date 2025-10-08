package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i9 implements com.tencent.mm.plugin.appbrand.widget.d0 {

    /* renamed from: a, reason: collision with root package name */
    public View f110024a;

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public int a() {
        return R.layout.axg;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public void b(Context context, String data, di5.l onWidgetCreated) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(onWidgetCreated, "onWidgetCreated");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public RelativeLayout.LayoutParams c() {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        View view = this.f110024a;
        if (view == null || (context = view.getContext()) == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        int iB = is4.a.b(context, 72);
        View view2 = this.f110024a;
        if (view2 == null || (context2 = view2.getContext()) == null) {
            context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB, is4.a.b(context2, 89));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        View view3 = this.f110024a;
        if (view3 == null || (context3 = view3.getContext()) == null) {
            context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        layoutParams.topMargin = is4.a.b(context3, 12);
        View view4 = this.f110024a;
        if (view4 == null || (context4 = view4.getContext()) == null) {
            context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        layoutParams.rightMargin = is4.a.b(context4, 12);
        return layoutParams;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public View d(Context context, String data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45041dj, (ViewGroup) null);
        this.f110024a = viewInflate;
        try {
            ah0.v.v(new f9(new JSONObject(data).getString("image_path"), (MMRoundCornerImageView) viewInflate.findViewById(R.id.tpl)));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveProductRecordPlayWidget", th6, "createWidget, data:".concat(data), new Object[0]);
        }
        viewInflate.setOnClickListener(new h9(data));
        viewInflate.setTag("isFinderWidget");
        return viewInflate;
    }
}
