package lq1;

import android.app.Activity;
import android.view.View;
import bv4.n0;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class a {
    public static final View a(View view, tq1.a dynamicParams) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(dynamicParams, "dynamicParams");
        ((kq1.a) ((v) n0.c(v.class))).da(view, dynamicParams);
        return view;
    }

    public static final void b(Activity activity, String eventId, Map params, List routeRules, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(routeRules, "routeRules");
        ((kq1.a) ((v) n0.c(v.class))).ic(eventId, activity, params, 0, routeRules, z16, z17, false);
    }

    public static final View c(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        ((kq1.a) ((v) n0.c(v.class))).Wc(view);
        return view;
    }

    public static final View d(View view, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        ((kq1.a) ((v) n0.c(v.class))).xd(view, i16, i17, z16);
        return view;
    }

    public static final Activity e(Activity activity, qq1.c pageId) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        kotlin.jvm.internal.o.g(pageId, "pageId");
        ((kq1.a) ((v) n0.c(v.class))).Ld(activity, pageId);
        return activity;
    }

    public static final Activity f(Activity activity, String key, Object value) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        ((kq1.a) ((v) n0.c(v.class))).Wd(activity, key, value);
        return activity;
    }

    public static final Activity g(Activity activity, int i16, int i17) {
        kotlin.jvm.internal.o.g(activity, "<this>");
        ((kq1.a) ((v) n0.c(v.class))).ae(activity, i16, i17);
        return activity;
    }

    public static final View h(View view, String viewId) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        ((kq1.a) ((v) n0.c(v.class))).pe(view, viewId);
        return view;
    }

    public static final View i(View view, String key, Object value) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        ((kq1.a) ((v) n0.c(v.class))).Wd(view, key, value);
        return view;
    }

    public static final View j(View view, Map params) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(params, "params");
        ((kq1.a) ((v) n0.c(v.class))).Xd(view, params);
        return view;
    }

    public static final View k(View view, int i16, int i17) {
        kotlin.jvm.internal.o.g(view, "<this>");
        ((kq1.a) ((v) n0.c(v.class))).ae(view, i16, i17);
        return view;
    }
}
