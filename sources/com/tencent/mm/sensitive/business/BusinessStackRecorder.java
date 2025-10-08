package com.tencent.mm.sensitive.business;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.app.x;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import j45.t;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yt4.j1;
import zt4.a;
import zt4.b;
import zt4.c;
import zt4.f;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/sensitive/business/BusinessStackRecorder;", "Landroid/content/BroadcastReceiver;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "zt4/b", "zt4/c", "sensitive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BusinessStackRecorder extends BroadcastReceiver implements Application.ActivityLifecycleCallbacks {

    /* renamed from: f */
    public static final b f182699f = new b(null);

    /* renamed from: g */
    public static final HashMap f182700g = new HashMap();

    /* renamed from: h */
    public static final HashMap f182701h = new HashMap();

    /* renamed from: i */
    public static final LinkedList f182702i = new LinkedList();

    /* renamed from: m */
    public static final LinkedList f182703m = new LinkedList();

    /* renamed from: n */
    public static final r4 f182704n = r4.H("BusinessStackRecorder");

    /* renamed from: o */
    public static final g f182705o = h.a(a.f447406d);

    /* renamed from: d */
    public final int f182706d = 1000;

    /* renamed from: e */
    public final g f182707e;

    public BusinessStackRecorder() throws JSONException {
        try {
            j1 j1Var = j1.f439646a;
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            JSONObject jSONObject = new JSONObject(j1Var.a(context, "businessToActivityName.json"));
            Iterator<String> itKeys = jSONObject.keys();
            o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject.getJSONArray(next);
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    HashMap map = f182700g;
                    String string = jSONArray.get(i16).toString();
                    o.d(next);
                    map.put(string, next);
                }
            }
            Context context2 = a3.f181960a;
            o.f(context2, "getContext(...)");
            JSONObject jSONObject2 = new JSONObject(j1Var.a(context2, "keywordToBusinessMap.json"));
            Iterator<String> itKeys2 = jSONObject2.keys();
            o.f(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                String strOptString = jSONObject2.optString(next2);
                HashMap map2 = f182701h;
                o.d(next2);
                o.d(strOptString);
                map2.put(next2, strOptString);
            }
        } catch (Exception e16) {
            m2.j("BusinessStackRecorder", "catch exception: " + e16.getMessage(), null);
            eu4.g.f224072a.b("initJson2Map", "[throwAbleStr] catch: " + e16.getCause());
        }
        this.f182707e = h.a(f.f447416d);
    }

    public final void a(String action, String forceBusiness) {
        o.g(action, "action");
        o.g(forceBusiness, "forceBusiness");
        Intent intent = new Intent();
        intent.setAction(action);
        intent.putExtra("_application_context_process_", z.f51272c + '@' + Process.myPid());
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_CLASS_NAME", forceBusiness);
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_REF", forceBusiness);
        intent.putExtra("MANUAL_BUSINESS", forceBusiness);
        if (a3.q()) {
            c(intent);
        } else {
            a3.f181960a.sendBroadcast(intent);
        }
    }

    public final void b(String action, String activityName, String activityRef) {
        o.g(action, "action");
        o.g(activityName, "activityName");
        o.g(activityRef, "activityRef");
        Intent intent = new Intent();
        intent.setAction(action);
        intent.putExtra("_application_context_process_", z.f51272c + '@' + Process.myPid());
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_CLASS_NAME", activityName);
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_REF", activityRef);
        intent.setPackage(a3.f181961b);
        if (a3.q()) {
            c(intent);
        } else {
            a3.f181960a.sendBroadcast(intent);
        }
    }

    public final void c(Intent intent) {
        c cVar;
        if (intent != null) {
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_CLASS_NAME");
            String stringExtra2 = intent.getStringExtra("_application_context_process_");
            String stringExtra3 = intent.getStringExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_REF");
            String stringExtra4 = intent.getStringExtra("MANUAL_BUSINESS");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            if (action == null || stringExtra == null || stringExtra2 == null || stringExtra3 == null) {
                cVar = null;
            } else {
                cVar = new c(action, stringExtra, stringExtra3, stringExtra2, SystemClock.uptimeMillis());
                cVar.f447412f = stringExtra4;
            }
            if (cVar != null) {
                m2.j("BusinessStackRecorder", "receive " + cVar, null);
                g gVar = this.f182707e;
                ((q3) ((n) gVar).getValue()).sendMessage(((q3) ((n) gVar).getValue()).obtainMessage(this.f182706d, cVar));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        m2.j("BusinessStackRecorder", "onActivityDestroyed\uff0cactivity = " + activity, null);
        b("com.tencent.mm.sensitive.SENSITIVE_PAGE_EXIT", activity.getClass().getName(), String.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        StringBuilder sb6 = new StringBuilder("onActivityPreCreated\uff0cactivity = ");
        sb6.append(activity);
        sb6.append(", currentTopActivity = ");
        x xVar = x.INSTANCE;
        WeakReference weakReferenceI = xVar.i();
        sb6.append(weakReferenceI != null ? (Activity) weakReferenceI.get() : null);
        m2.j("BusinessStackRecorder", sb6.toString(), null);
        WeakReference weakReferenceI2 = xVar.i();
        if (o.b(activity, weakReferenceI2 != null ? (Activity) weakReferenceI2.get() : null) || !t.b(activity)) {
            b("com.tencent.mm.sensitive.SENSITIVE_PAGE_ENTER", activity.getClass().getName(), String.valueOf(activity.hashCode()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
        StringBuilder sb6 = new StringBuilder("onActivityResumed\uff0cactivity = ");
        sb6.append(activity);
        sb6.append(", currentTopActivity = ");
        x xVar = x.INSTANCE;
        WeakReference weakReferenceI = xVar.i();
        sb6.append(weakReferenceI != null ? (Activity) weakReferenceI.get() : null);
        m2.j("BusinessStackRecorder", sb6.toString(), null);
        WeakReference weakReferenceI2 = xVar.i();
        if (o.b(activity, weakReferenceI2 != null ? (Activity) weakReferenceI2.get() : null) || !t.b(activity)) {
            b("com.tencent.mm.sensitive.SENSITIVE_PAGE_RESUME", activity.getClass().getName(), String.valueOf(activity.hashCode()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        c(intent);
    }
}
