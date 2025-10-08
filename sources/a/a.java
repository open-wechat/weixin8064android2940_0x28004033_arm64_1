package a;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.r4;
import j6.a$$e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class a extends h6.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f14a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f15b;

    public a(b bVar, boolean z16) {
        this.f15b = bVar;
        this.f14a = z16;
    }

    @Override // h6.a
    public final void a(Activity activity) {
        b bVar = this.f15b;
        bVar.f18b.e(activity);
        dh5.a aVar = bVar.f18b;
        if (activity != null) {
            aVar.d();
            aVar.d();
            ArrayList arrayList = aVar.f211596d;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList.add(new WeakReference(activity));
                    break;
                }
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference != null && weakReference.get() == activity) {
                    break;
                }
            }
        } else {
            aVar.getClass();
        }
        bVar.f19c.put(Integer.valueOf(activity.hashCode()), Long.valueOf(System.currentTimeMillis()));
        if (bVar.f21e == null || this.f14a) {
            return;
        }
        String string = r4.H("mmkv_id_amoeba_default").getString("sentinel_main_start", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        j6.a aVarF = j6.a.f();
        boolean z16 = aVarF.f277412b;
        Handler handler = aVarF.f277416f;
        if (!z16) {
            aVarF.f277411a = string;
            handler.post(new a$$e(aVarF));
        } else {
            aVarF.c();
            Runnable runnable = aVarF.f277417g;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 500L);
        }
    }
}
