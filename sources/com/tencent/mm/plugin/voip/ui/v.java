package com.tencent.mm.plugin.voip.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.List;

/* loaded from: classes3.dex */
public final class v extends h2 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f166958d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f166959e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f166960f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f166961g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f166962h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f166963i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f166964m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f166965n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f166966o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f166967p;

    /* renamed from: q, reason: collision with root package name */
    public final List f166968q;

    /* renamed from: r, reason: collision with root package name */
    public final List f166969r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, di5.l onAddParam) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onAddParam, "onAddParam");
        this.f166958d = onAddParam;
        this.f166959e = oh5.h.a(new r(this));
        this.f166960f = oh5.h.a(new l(this));
        this.f166961g = oh5.h.a(new n(this));
        this.f166962h = oh5.h.a(new m(this));
        this.f166963i = oh5.h.a(new o(this));
        this.f166964m = oh5.h.a(new q(this));
        this.f166965n = oh5.h.a(new k(this));
        this.f166966o = oh5.h.a(new p(this));
        this.f166967p = oh5.h.a(new u(this));
        this.f166968q = ph5.c0.i(8, 4, 2, 16, 32);
        this.f166969r = ph5.c0.i(4, 6, 8, 10, 12);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.cgd);
        setCanceledOnTouchOutside(true);
        Object value = ((oh5.n) this.f166961g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(getContext(), R.array.f34878ai, android.R.layout.simple_spinner_item);
        arrayAdapterCreateFromResource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ((Spinner) value).setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource);
        Object value2 = ((oh5.n) this.f166962h).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource2 = ArrayAdapter.createFromResource(getContext(), R.array.f34879aj, android.R.layout.simple_spinner_item);
        arrayAdapterCreateFromResource2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ((Spinner) value2).setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource2);
        oh5.g gVar = this.f166967p;
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource3 = ArrayAdapter.createFromResource(getContext(), R.array.f34880ak, android.R.layout.simple_spinner_item);
        arrayAdapterCreateFromResource3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ((Spinner) value3).setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource3);
        Object value4 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((Spinner) value4).setSelection(1);
        Object value5 = ((oh5.n) this.f166959e).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        ((View) value5).setOnClickListener(new s(this));
        Object value6 = ((oh5.n) this.f166960f).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        ((View) value6).setOnClickListener(new t(this));
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = oj.o(0.9f);
            window.setAttributes(attributes);
        }
    }
}
