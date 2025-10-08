package com.tencent.mm.ui.chatting.manager;

import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import ph5.d0;
import wk5.n0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a */
    public static final h f189734a = new h();

    /* renamed from: b */
    public static final r4 f189735b = r4.H("MicroMsg.ActivityStatusManager");

    /* renamed from: c */
    public static final oh5.g f189736c = oh5.h.a(c.f189729d);

    public final void a(String str, Activity activity) throws PackageManager.NameNotFoundException {
        String name = activity.getClass().getName();
        String strE = e(activity);
        if (!(n0.K(name)) && !n0.K(strE)) {
            String strB = b(name, strE);
            r4 r4Var = f189735b;
            String string = r4Var.getString(str, "");
            Set setU0 = ph5.n0.U0(n0.b0(string == null ? "" : string, new String[]{";"}, false, 0, 6, null));
            setU0.add(strB);
            r4Var.putString(str, ph5.n0.e0(setU0, ";", null, null, 0, null, null, 62, null));
            return;
        }
        m2.e("MicroMsg.ActivityStatusManager", "[appendActivity:" + str + "] activityName:" + name + " affinity:" + strE, null);
    }

    public final String b(String activity, String affinity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(affinity, "affinity");
        return activity + '&' + affinity;
    }

    public final List c() {
        String string = f189735b.getString("MMKVKey_ResumedActivity", "");
        List listB0 = n0.b0(string == null ? "" : string, new String[]{";"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(d0.q(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(f189734a.f((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            oh5.l lVar = (oh5.l) obj;
            boolean z16 = true;
            if (!n0.K((CharSequence) lVar.f319907d)) {
                if (!(((CharSequence) lVar.f319908e).length() == 0)) {
                    z16 = false;
                }
            }
            if (!z16) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List d() {
        String string = f189735b.getString("MMKVKey_StartedActivity", "");
        List listB0 = n0.b0(string == null ? "" : string, new String[]{";"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(d0.q(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(f189734a.f((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            oh5.l lVar = (oh5.l) obj;
            boolean z16 = true;
            if (!n0.K((CharSequence) lVar.f319907d)) {
                if (!(((CharSequence) lVar.f319908e).length() == 0)) {
                    z16 = false;
                }
            }
            if (!z16) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final String e(Activity activity) throws PackageManager.NameNotFoundException {
        try {
            ComponentName componentName = activity.getComponentName();
            if (componentName == null) {
                return "";
            }
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(componentName, 0);
            kotlin.jvm.internal.o.f(activityInfo, "getActivityInfo(...)");
            String str = activityInfo.taskAffinity;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public final oh5.l f(String string) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(string, "string");
        try {
            Result.Companion companion = Result.INSTANCE;
            List listB0 = n0.b0(string, new String[]{"&"}, false, 0, 6, null);
            objM311constructorimpl = Result.m311constructorimpl(new oh5.l(listB0.get(0), listB0.get(1)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        oh5.l lVar = new oh5.l("", "");
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = lVar;
        }
        return (oh5.l) objM311constructorimpl;
    }

    public final void g(String str, Activity activity) throws PackageManager.NameNotFoundException {
        String name = activity.getClass().getName();
        String strE = e(activity);
        if (!(n0.K(name)) && !n0.K(strE)) {
            String strB = b(name, strE);
            r4 r4Var = f189735b;
            String string = r4Var.getString(str, "");
            Set setU0 = ph5.n0.U0(n0.b0(string == null ? "" : string, new String[]{";"}, false, 0, 6, null));
            setU0.remove(strB);
            r4Var.putString(str, ph5.n0.e0(setU0, ";", null, null, 0, null, null, 62, null));
            return;
        }
        m2.e("MicroMsg.ActivityStatusManager", "[removeActivity:" + str + "] activityName:" + name + " affinity:" + strE, null);
    }
}
