package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import nt0.i2;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class b0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f75959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f75960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f75961f;

    public b0(e0 e0Var, i2 i2Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16) {
        this.f75959d = i2Var;
        this.f75960e = tVar;
        this.f75961f = i16;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertTextView$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        i2 i2Var = this.f75959d;
        j.a(this.f75960e, view, this.f75961f, motionEvent, i2Var.f("data", ""), "webview".equals(i2Var.f("sendTo", null)));
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertTextView$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
