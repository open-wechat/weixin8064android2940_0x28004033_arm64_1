package ue;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.utils.j0;
import com.tencent.mm.sdk.platformtools.m2;
import ib1.m0;
import ib1.n0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class h {

    /* renamed from: g */
    public static n0 f372519g;

    /* renamed from: h */
    public static final WeakHashMap f372520h = new WeakHashMap();

    /* renamed from: i */
    public static final h f372521i = new h(null);

    /* renamed from: d */
    public j f372525d;

    /* renamed from: e */
    public final Activity f372526e;

    /* renamed from: a */
    public final SparseArray f372522a = new SparseArray();

    /* renamed from: b */
    public final SparseArray f372523b = new SparseArray();

    /* renamed from: c */
    public final Set f372524c = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: f */
    public final Random f372527f = new Random();

    public h(Activity activity) {
        this.f372526e = activity;
    }

    public static h a(Context context) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        nh5.a.c("must implements ILuggageActivityHelper", false);
        boolean z16 = context instanceof Activity;
        h hVar = f372521i;
        if (!z16) {
            nh5.a.c(null, false);
            return hVar;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing() || activity.isDestroyed()) {
            m2.e("Luggage.LuggageActivityHelper", "FOR(%s) instance destroyed, return DUMMY", activity);
            return hVar;
        }
        WeakHashMap weakHashMap = f372520h;
        if (!weakHashMap.containsKey(activity)) {
            weakHashMap.put(activity, new h(activity));
        }
        return (h) weakHashMap.get(context);
    }

    public static void b(Context context) {
        h hVar;
        if (!(context instanceof Activity) || (hVar = (h) f372520h.remove(context)) == null) {
            return;
        }
        hVar.f372522a.clear();
        hVar.f372524c.clear();
        hVar.f372523b.clear();
    }

    public boolean c(com.tencent.mm.plugin.appbrand.jsapi.l lVar, final String str, final o oVar) {
        Activity activity = this.f372526e;
        if (activity == null) {
            return false;
        }
        n0 n0Var = f372519g;
        if (n0Var == null || lVar == null) {
            try {
                if (u3.j.a(activity, str) == 0) {
                    return true;
                }
                i(null, new String[]{str}, oVar);
                return false;
            } catch (Exception e16) {
                m2.e("Luggage.LuggageActivityHelper", "check mpermission exception:%s.", e16);
                return true;
            }
        }
        n0Var.getClass();
        if (((j0) f372519g).b(activity, lVar, str)) {
            return true;
        }
        ((j0) f372519g).c(activity, lVar, str, new m0() { // from class: ue.h$$a
            @Override // ib1.m0
            public final void a(int i16) {
                oVar.b(new String[]{str}, new int[]{i16});
            }
        });
        return false;
    }

    public final void d(final com.tencent.mm.plugin.appbrand.jsapi.l lVar, final int i16, final String[] strArr, final int[] iArr, final o oVar) {
        if (i16 != strArr.length) {
            if (f372519g == null) {
                return;
            }
            final String str = strArr[i16];
            m2.j("Luggage.LuggageActivityHelper", "doReqPerm index:%d permission:%s", Integer.valueOf(i16), str);
            ((j0) f372519g).c(this.f372526e, lVar, str, new m0() { // from class: ue.h$$b
                @Override // ib1.m0
                public final void a(int i17) {
                    com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = lVar;
                    String[] strArr2 = strArr;
                    o oVar2 = oVar;
                    h hVar = this.f372530a;
                    hVar.getClass();
                    int[] iArr2 = iArr;
                    int i18 = i16;
                    iArr2[i18] = i17;
                    m2.j("Luggage.LuggageActivityHelper", "doReqPerm callback index:%d permission:%s grantResult:%d", Integer.valueOf(i18), str, Integer.valueOf(i17));
                    hVar.d(lVar2, i18 + 1, strArr2, iArr2, oVar2);
                }
            });
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 : iArr) {
            sb6.append(i17);
            sb6.append(",");
        }
        m2.j("Luggage.LuggageActivityHelper", "delegateBatchRequestPermissionToSeqLogic finally callback, grantResult:%s", sb6);
        oVar.b(strArr, iArr);
    }

    public void e() {
        Activity activity = this.f372526e;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        j jVar = this.f372525d;
        if (jVar != null ? jVar.k6() : true) {
            activity.finish();
        }
    }

    public void f(l lVar) {
        if (lVar == null) {
            return;
        }
        this.f372524c.add(new i(this, lVar));
    }

    public void g(int i16, int i17, Intent intent) {
        Iterator it = this.f372524c.iterator();
        while (it.hasNext()) {
            if (((l) it.next()).a(i16, i17, intent)) {
                return;
            }
        }
        SparseArray sparseArray = this.f372522a;
        m mVar = (m) sparseArray.get(i16);
        sparseArray.delete(i16);
        if (mVar != null) {
            ((k) mVar).onResult(i17, intent);
        }
    }

    public void h(int i16, String[] strArr, int[] iArr) {
        SparseArray sparseArray = this.f372523b;
        m mVar = (m) sparseArray.get(i16);
        sparseArray.delete(i16);
        if (mVar != null) {
            ((o) mVar).b(strArr, iArr);
        }
    }

    public void i(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String[] strArr, o oVar) {
        int iNextInt;
        if (this.f372526e == null) {
            return;
        }
        if (f372519g != null && lVar != null) {
            d(lVar, 0, strArr, new int[strArr.length], oVar);
            return;
        }
        SparseArray sparseArray = this.f372523b;
        do {
            iNextInt = (this.f372527f.nextInt(2147483646) + 1) & 65535;
        } while (sparseArray.get(iNextInt) != null);
        sparseArray.put(iNextInt, oVar);
        Activity activity = this.f372526e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iNextInt));
        arrayList.add(strArr);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/luggage/util/LuggageActivityHelper", "requestPermissions", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;[Ljava/lang/String;Lcom/tencent/luggage/util/LuggageActivityHelper$PermissionResultCallback;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
        activity.requestPermissions((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(activity, "com/tencent/luggage/util/LuggageActivityHelper", "requestPermissions", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;[Ljava/lang/String;Lcom/tencent/luggage/util/LuggageActivityHelper$PermissionResultCallback;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
    }

    public void j(Intent intent, k kVar) {
        int iNextInt;
        if (this.f372526e == null) {
            return;
        }
        SparseArray sparseArray = this.f372522a;
        do {
            iNextInt = (this.f372527f.nextInt(2147483646) + 1) & 65535;
        } while (sparseArray.get(iNextInt) != null);
        sparseArray.put(iNextInt, kVar);
        Activity activity = this.f372526e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iNextInt));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/luggage/util/LuggageActivityHelper", "startActivityForResult", "(Landroid/content/Intent;Lcom/tencent/luggage/util/LuggageActivityHelper$ActivityResultCallback;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
