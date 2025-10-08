package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.a20;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f117664a;

    /* renamed from: b, reason: collision with root package name */
    public final al2 f117665b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f117666c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f117667d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f117668e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f117669f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f117670g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f117671h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f117672i;

    public d0(View header, AppCompatActivity activity, al2 contextObj) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f117664a = activity;
        this.f117665b = contextObj;
        this.f117666c = oh5.h.a(new c0(header));
        this.f117668e = oh5.h.a(new v(this));
        this.f117669f = oh5.h.a(new w(this));
        this.f117670g = oh5.h.a(new y(this));
        oh5.h.a(new x(this));
        this.f117672i = oh5.h.a(new b0(this));
    }

    public static final void a(d0 d0Var, int i16, String str, String str2) {
        d0Var.getClass();
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.Pa).getValue()).p()).booleanValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("finderusername", str);
        jSONObject.put("kfcontactid", str2);
        jSONObject.put("add_wecom_fri_location", zBooleanValue ? 1 : 0);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        fk2.f3.Ma(f3Var, i16, "finder_add_wecom_fri", wk5.i0.r(string, ",", ";", false), d0Var.f117665b, null, 16, null);
    }

    public final FrameLayout b() {
        return (FrameLayout) ((oh5.n) this.f117668e).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r9, b32.s1 r10) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.widget.d0.c(java.lang.String, b32.s1):void");
    }
}
