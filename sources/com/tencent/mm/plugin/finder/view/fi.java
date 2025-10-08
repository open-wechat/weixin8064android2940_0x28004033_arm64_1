package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class fi implements com.tencent.mm.plugin.appbrand.widget.d0 {

    /* renamed from: a, reason: collision with root package name */
    public View f124198a;

    /* renamed from: b, reason: collision with root package name */
    public String f124199b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f124200c = "";

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public int a() {
        return R.id.g2j;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public void b(Context context, String data, di5.l onWidgetCreated) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(onWidgetCreated, "onWidgetCreated");
        com.tencent.mm.ipcinvoker.d0.e(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCString(data), bi.class, new ci(this, onWidgetCreated, context), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public RelativeLayout.LayoutParams c() {
        Context context;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        View view = this.f124198a;
        if (view == null || (context = view.getContext()) == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        layoutParams.topMargin = is4.a.b(context, 12);
        return layoutParams;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public View d(Context context, String data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        this.f124199b = data;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareProductWxaCoverWidget", "createWidget data:".concat(data), null);
            JSONObject jSONObject = new JSONObject(data);
            String string = jSONObject.getString("feedId");
            kotlin.jvm.internal.o.f(string, "getString(...)");
            this.f124200c = string;
            kotlin.jvm.internal.o.f(jSONObject.getString("nonceId"), "getString(...)");
        } catch (Throwable unused) {
        }
        return e(context);
    }

    public final View e(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45153dk, (ViewGroup) null);
        this.f124198a = viewInflate;
        if (viewInflate != null) {
            viewInflate.setOnClickListener(new ei(this));
        }
        viewInflate.setTag("isFinderWidget");
        return viewInflate;
    }
}
