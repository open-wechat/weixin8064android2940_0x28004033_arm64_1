package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public static final w1 f97146a = new w1();

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f97147b;

    /* renamed from: c, reason: collision with root package name */
    public static WeakReference f97148c;

    /* renamed from: d, reason: collision with root package name */
    public static WeakReference f97149d;

    public final void a(String type, String contextName) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(contextName, "contextName");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContextManager", "report type = " + type + ", contextName = " + contextName, null);
    }

    public final Context b() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        try {
            WeakReference weakReference = f97147b;
            Context element = weakReference != null ? (Activity) weakReference.get() : null;
            if (element != null) {
                String simpleName = element.getClass().getSimpleName();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContextManager", "tryGetFinderContext finderTopActivity: ".concat(simpleName), null);
                a("finderSpamGetFinderContext", simpleName);
            } else {
                WeakReference weakReferenceK = com.tencent.mm.app.x.k();
                element = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
                if (element != null) {
                    String simpleName2 = element.getClass().getSimpleName();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContextManager", "tryGetFinderContext appTopActivity: ".concat(simpleName2), null);
                    a("finderSpamGetWechatContext", simpleName2);
                } else {
                    WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                    Activity activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
                    element = activity != null ? activity : context;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContextManager", "tryGetFinderContext topContext: " + activity, null);
                }
            }
            if (kotlin.jvm.internal.o.b(element, context)) {
                String simpleName3 = context.getClass().getSimpleName();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContextManager", "tryGetFinderContext fallbackContext: ".concat(simpleName3), null);
                a("finderSpamGetApplicationContext", simpleName3);
            }
            kotlin.jvm.internal.o.f(element, "element");
            return element;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderContextManager", "tryGetFinderContext get activity failed", th6);
            a("finderSpamGetApplicationContext", context.getClass().getSimpleName());
            return context;
        }
    }
}
