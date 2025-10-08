package ls3;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gj4.m;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import qs3.l;
import rd5.t0;
import yb0.r2;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final r2 f300268a;

    /* renamed from: b, reason: collision with root package name */
    public final String f300269b;

    /* renamed from: c, reason: collision with root package name */
    public final l f300270c;

    /* renamed from: d, reason: collision with root package name */
    public final String f300271d;

    /* renamed from: e, reason: collision with root package name */
    public final a f300272e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f300273f;

    public d(r2 jsApiHandler, String jsCallbackId, l lVar, String url, Context context, a formData) {
        o.g(jsApiHandler, "jsApiHandler");
        o.g(jsCallbackId, "jsCallbackId");
        o.g(url, "url");
        o.g(formData, "formData");
        this.f300268a = jsApiHandler;
        this.f300269b = jsCallbackId;
        this.f300270c = lVar;
        this.f300271d = url;
        this.f300272e = formData;
        this.f300273f = new WeakReference(context);
    }

    public final void a(String msg, Map value) {
        SnsMethodCalculate.markStartTimeMs("callbackToJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        o.g(msg, "msg");
        o.g(value, "value");
        if (o.b(Looper.getMainLooper(), Looper.myLooper())) {
            f(msg, value);
        } else {
            ((t0) t0.f344539d).B(new c(this, msg, value));
        }
        SnsMethodCalculate.markEndTimeMs("callbackToJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getCallbackId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markEndTimeMs("getCallbackId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        return this.f300269b;
    }

    public final Context c() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        Context context = (Context) this.f300273f.get();
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        return context;
    }

    public final a d() {
        SnsMethodCalculate.markStartTimeMs("getFormData", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markEndTimeMs("getFormData", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        return this.f300272e;
    }

    public final l e() {
        SnsMethodCalculate.markStartTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markEndTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        return this.f300270c;
    }

    public final void f(String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("toJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        try {
            Result.Companion companion = Result.INSTANCE;
            ((m) this.f300268a).M(this.f300269b, str, map, true);
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        SnsMethodCalculate.markEndTimeMs("toJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
    }
}
