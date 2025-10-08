package l91;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f296797a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f296798b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public static int f296799c;

    public final boolean a(int i16) {
        j jVarB = b(i16);
        if (jVarB == null) {
            return false;
        }
        Context context = jVarB.f296802a;
        m2.j("MicroMsg.AppBrand.PendingIntentPoster", "execPendingIntent: ctx = " + jVarB.f296802a, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVarB.f296803b);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/loading/PendingIntentPoster", "execPendingIntent", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/appbrand/loading/PendingIntentPoster", "execPendingIntent", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (!(context instanceof Activity)) {
            return true;
        }
        ((Activity) context).overridePendingTransition(0, 0);
        return true;
    }

    public final j b(int i16) {
        j jVar;
        synchronized (this) {
            SparseArray sparseArray = f296798b;
            jVar = (j) sparseArray.get(i16);
            if (jVar == null) {
                m2.j("MicroMsg.AppBrand.PendingIntentPoster", "getPendingIntentAndRemoveAtomic: get a null task by intentKey = " + i16, null);
            } else {
                m2.j("MicroMsg.AppBrand.PendingIntentPoster", "getPendingIntentAndRemoveAtomic: brandName = " + jVar.f296804c.f72849e, null);
            }
            sparseArray.remove(i16);
        }
        return jVar;
    }
}
