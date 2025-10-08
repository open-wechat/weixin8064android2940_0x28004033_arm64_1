package r75;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.IdUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import wq4.x37;
import wq4.y37;

/* loaded from: classes11.dex */
public final class y0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f343095d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f343096e;

    /* renamed from: f, reason: collision with root package name */
    public final String f343097f;

    public y0(String taskId, WeakReference contextRef, String actName) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(contextRef, "contextRef");
        kotlin.jvm.internal.o.g(actName, "actName");
        this.f343095d = taskId;
        this.f343096e = contextRef;
        this.f343097f = actName;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        oh5.f0 f0Var;
        Configuration configuration;
        Configuration configuration2;
        js4.e eVar;
        DisplayMetrics displayMetricsE;
        js4.e eVar2;
        DisplayMetrics displayMetricsE2;
        x37 x37Var;
        byte[] bArrJ;
        String str;
        oh5.f0 f0Var2;
        Iterator it;
        View viewInflate;
        Context context;
        LayoutInflater layoutInflater;
        String str2;
        Configuration configuration3;
        Configuration configuration4;
        js4.e eVar3;
        DisplayMetrics displayMetricsE3;
        Configuration configuration5;
        Configuration configuration6;
        js4.e eVar4;
        DisplayMetrics displayMetricsE4;
        js4.e eVar5;
        DisplayMetrics displayMetricsE5;
        p0 p0Var = q0.f343063a;
        boolean z16 = q0.f343068f;
        oh5.f0 f0Var3 = oh5.f0.f319900a;
        if (z16) {
            e1 e1Var = e1.f343024a;
            try {
                Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(Looper.getMainLooper());
                if (obj instanceof ThreadLocal) {
                    ThreadLocal threadLocal = obj instanceof ThreadLocal ? (ThreadLocal) obj : null;
                    if (threadLocal != null) {
                        threadLocal.set(Looper.getMainLooper());
                    }
                }
            } catch (Throwable unused) {
            }
            e1 e1Var2 = e1.f343024a;
            m2.j("MicroMsg.X2C.X2CLayoutCachePool", "start to preload taskId" + this.f343095d, null);
            Context context2 = (Context) this.f343096e.get();
            if (context2 != null && (context2 instanceof AppCompatActivity)) {
                LayoutInflater layoutInflaterB = ad.b(context2);
                String strU1 = x8.u1(this.f343097f, context2.getClass().getSimpleName());
                kotlin.jvm.internal.o.d(strU1);
                p0 p0Var2 = q0.f343063a;
                if (p0Var2.b().d().c(strU1)) {
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
                    Resources resources = appCompatActivity.getResources();
                    js4.i iVar = resources instanceof js4.i ? (js4.i) resources : null;
                    Resources resources2 = a3.f181960a.getResources();
                    js4.i iVar2 = resources2 instanceof js4.i ? (js4.i) resources2 : null;
                    Float fValueOf = (iVar == null || (eVar5 = iVar.f284046e) == null || (displayMetricsE5 = eVar5.e()) == null) ? null : Float.valueOf(displayMetricsE5.density);
                    Float fValueOf2 = (iVar2 == null || (eVar4 = iVar2.f284046e) == null || (displayMetricsE4 = eVar4.e()) == null) ? null : Float.valueOf(displayMetricsE4.density);
                    if (fValueOf != null ? !(fValueOf2 == null || fValueOf.floatValue() != fValueOf2.floatValue()) : fValueOf2 == null) {
                        f0Var = f0Var3;
                        if (kotlin.jvm.internal.o.b((iVar == null || (configuration6 = iVar.getConfiguration()) == null) ? null : Integer.valueOf(configuration6.densityDpi), (iVar2 == null || (configuration5 = iVar2.getConfiguration()) == null) ? null : Integer.valueOf(configuration5.densityDpi))) {
                            StringBuilder sb6 = new StringBuilder("PreloadLayoutTask inflate context:");
                            sb6.append(context2);
                            sb6.append(" resource:");
                            sb6.append(iVar);
                            sb6.append(", density: ");
                            sb6.append((iVar == null || (eVar3 = iVar.f284046e) == null || (displayMetricsE3 = eVar3.e()) == null) ? null : Float.valueOf(displayMetricsE3.density));
                            sb6.append(" uimode:");
                            sb6.append((iVar == null || (configuration4 = iVar.getConfiguration()) == null) ? null : Integer.valueOf(configuration4.uiMode));
                            sb6.append(" densityDpi:");
                            sb6.append((iVar == null || (configuration3 = iVar.getConfiguration()) == null) ? null : Integer.valueOf(configuration3.densityDpi));
                            m2.j("MicroMsg.X2C.X2CLayoutCachePool", sb6.toString(), null);
                            e1 e1Var3 = e1.f343024a;
                            HashMap map = e1.f343028e;
                            x37 x37Var2 = (x37) map.get(strU1);
                            if (x37Var2 == null) {
                                try {
                                    r4 r4VarE = e1Var3.e();
                                    if (r4VarE == null || (bArrJ = r4VarE.j(strU1)) == null) {
                                        x37 x37Var3 = new x37();
                                        x37Var3.f413979d = strU1;
                                        map.put(strU1, x37Var3);
                                        x37Var3.f413980e = new LinkedList();
                                        for (Map.Entry entry : p0Var2.b().d().a(strU1).entrySet()) {
                                            int iIntValue = ((Number) entry.getKey()).intValue();
                                            int iIntValue2 = ((Number) entry.getValue()).intValue();
                                            LinkedList layoutList = x37Var3.f413980e;
                                            kotlin.jvm.internal.o.f(layoutList, "layoutList");
                                            ArrayList arrayList = new ArrayList(iIntValue2);
                                            for (int i16 = 0; i16 < iIntValue2; i16++) {
                                                y37 y37Var = new y37();
                                                y37Var.f414879d = iIntValue;
                                                y37Var.f414880e = 0;
                                                arrayList.add(y37Var);
                                            }
                                            ph5.h0.u(layoutList, arrayList);
                                        }
                                        x37Var = x37Var3;
                                    } else {
                                        x37Var = new x37();
                                        x37Var.parseFrom(bArrJ);
                                        x37Var.f413979d = strU1;
                                        map.put(strU1, x37Var);
                                        LinkedList layoutList2 = x37Var.f413980e;
                                        kotlin.jvm.internal.o.f(layoutList2, "layoutList");
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : layoutList2) {
                                            if (q0.f343063a.b().d().b(strU1, ((y37) obj2).f414879d)) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        LinkedList linkedList = new LinkedList(arrayList2);
                                        x37Var.f413980e = linkedList;
                                        Map mapA = ph5.t0.a(new c1(linkedList));
                                        for (Map.Entry entry2 : q0.f343063a.b().d().a(strU1).entrySet()) {
                                            int iIntValue3 = ((Number) entry2.getKey()).intValue();
                                            int iIntValue4 = ((Number) entry2.getValue()).intValue();
                                            Integer num = (Integer) mapA.get(Integer.valueOf(iIntValue3));
                                            int iIntValue5 = num != null ? num.intValue() : 0;
                                            if (iIntValue5 < iIntValue4) {
                                                int i17 = iIntValue4 - iIntValue5;
                                                LinkedList layoutList3 = x37Var.f413980e;
                                                kotlin.jvm.internal.o.f(layoutList3, "layoutList");
                                                ArrayList arrayList3 = new ArrayList(i17);
                                                int i18 = 0;
                                                while (i18 < i17) {
                                                    y37 y37Var2 = new y37();
                                                    y37Var2.f414879d = iIntValue3;
                                                    y37Var2.f414880e = 0;
                                                    arrayList3.add(y37Var2);
                                                    i18++;
                                                    mapA = mapA;
                                                }
                                                ph5.h0.u(layoutList3, arrayList3);
                                                m2.j("MicroMsg.X2C.X2CLayoutCachePool", "X2C loadX2CPreloadData diff[" + i17 + "] load: " + iIntValue3 + ' ' + IdUtil.INSTANCE.getName(iIntValue3) + ' ' + strU1, null);
                                                mapA = mapA;
                                            }
                                        }
                                    }
                                } catch (Exception e16) {
                                    m2.n("MicroMsg.X2C.X2CLayoutCachePool", e16, "loadX2CPreloadData", new Object[0]);
                                    x37Var = null;
                                }
                            } else {
                                x37Var = x37Var2;
                            }
                            if (x37Var != null) {
                                long jC = kc.c();
                                if (m2.k()) {
                                    e1 e1Var4 = e1.f343024a;
                                    g1.b(x37Var);
                                }
                                LinkedList layoutList4 = x37Var.f413980e;
                                kotlin.jvm.internal.o.f(layoutList4, "layoutList");
                                Iterator it5 = layoutList4.iterator();
                                while (it5.hasNext()) {
                                    y37 y37Var3 = (y37) it5.next();
                                    if (appCompatActivity.isFinishing() || appCompatActivity.getLifecycle().b() == androidx.lifecycle.n.DESTROYED) {
                                        str = strU1;
                                        e1 e1Var5 = e1.f343024a;
                                        m2.j("MicroMsg.X2C.X2CLayoutCachePool", "context is Finishing or Destroy", null);
                                        break;
                                    }
                                    p0 p0Var3 = q0.f343063a;
                                    q0.f343069g.set(Boolean.TRUE);
                                    kc.c();
                                    long jNanoTime = System.nanoTime();
                                    if (m2.k()) {
                                        e1 e1Var6 = e1.f343024a;
                                        appCompatActivity.getResources().getResourceName(y37Var3.f414879d);
                                    }
                                    if (y37Var3.f414880e == 1) {
                                        it = it5;
                                        viewInflate = layoutInflaterB.inflate(y37Var3.f414879d, (ViewGroup) e1.f343026c, false);
                                    } else {
                                        it = it5;
                                        viewInflate = layoutInflaterB.inflate(y37Var3.f414879d, (ViewGroup) null);
                                    }
                                    if (viewInflate != null) {
                                        viewInflate.setTag(R.id.psd, viewInflate.getLayoutParams());
                                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                                        ConcurrentHashMap concurrentHashMap = e1.f343025b;
                                        StringBuilder sb7 = new StringBuilder();
                                        layoutInflater = layoutInflaterB;
                                        sb7.append(context2.hashCode());
                                        sb7.append('_');
                                        context = context2;
                                        sb7.append(y37Var3.f414879d);
                                        sb7.append('_');
                                        sb7.append(y37Var3.f414880e);
                                        String string = sb7.toString();
                                        Object a1Var = concurrentHashMap.get(string);
                                        if (a1Var == null) {
                                            str2 = strU1;
                                            a1Var = new a1(null, 1, null);
                                            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(string, a1Var);
                                            if (objPutIfAbsent != null) {
                                                a1Var = objPutIfAbsent;
                                            }
                                        } else {
                                            str2 = strU1;
                                        }
                                        ((a1) a1Var).f343007a.add(new b1(viewInflate, jNanoTime2));
                                    } else {
                                        context = context2;
                                        layoutInflater = layoutInflaterB;
                                        str2 = strU1;
                                    }
                                    if (m2.k()) {
                                        e1 e1Var7 = e1.f343024a;
                                        appCompatActivity.getResources().getResourceName(y37Var3.f414879d);
                                        kc.c();
                                    }
                                    q0.f343069g.set(Boolean.FALSE);
                                    strU1 = str2;
                                    it5 = it;
                                    layoutInflaterB = layoutInflater;
                                    context2 = context;
                                }
                                str = strU1;
                                e1 e1Var8 = e1.f343024a;
                                m2.j("MicroMsg.X2C.X2CLayoutCachePool", "preload taskId:" + this.f343095d + " activityName:" + x37Var.f413979d + " size:" + x37Var.f413980e.size() + " cost:" + (kc.c() - jC), null);
                                f0Var2 = f0Var;
                            } else {
                                str = strU1;
                                f0Var2 = null;
                            }
                            if (f0Var2 != null) {
                                return f0Var;
                            }
                            e1 e1Var9 = e1.f343024a;
                            m2.j("MicroMsg.X2C.X2CLayoutCachePool", "preload taskId:" + this.f343095d + " not found layoutStrategy " + str, null);
                            return f0Var;
                        }
                    } else {
                        f0Var = f0Var3;
                    }
                    StringBuilder sb8 = new StringBuilder("PreloadLayoutTask inflate context:");
                    sb8.append(context2);
                    sb8.append(" resource:");
                    sb8.append(iVar);
                    sb8.append(", density: ");
                    sb8.append((iVar == null || (eVar2 = iVar.f284046e) == null || (displayMetricsE2 = eVar2.e()) == null) ? null : Float.valueOf(displayMetricsE2.density));
                    sb8.append(" appDensity:");
                    sb8.append((iVar2 == null || (eVar = iVar2.f284046e) == null || (displayMetricsE = eVar.e()) == null) ? null : Float.valueOf(displayMetricsE.density));
                    sb8.append(" uimode:");
                    sb8.append((iVar == null || (configuration2 = iVar.getConfiguration()) == null) ? null : Integer.valueOf(configuration2.uiMode));
                    sb8.append(" densityDpi:");
                    sb8.append((iVar == null || (configuration = iVar.getConfiguration()) == null) ? null : Integer.valueOf(configuration.densityDpi));
                    m2.e("MicroMsg.X2C.X2CLayoutCachePool", sb8.toString(), null);
                    return f0Var;
                }
            }
        }
        return f0Var3;
    }
}
