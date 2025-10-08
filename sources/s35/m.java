package s35;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.MMFragmentActivity$$a;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class m {

    /* renamed from: g */
    public static final boolean f351716g;

    /* renamed from: h */
    public static l f351717h;

    /* renamed from: i */
    public static final m f351718i;

    /* renamed from: j */
    public static final WeakHashMap f351719j;

    /* renamed from: a */
    public final WeakReference f351720a;

    /* renamed from: c */
    public final boolean f351722c;

    /* renamed from: f */
    public WeakReference f351725f;

    /* renamed from: b */
    public final Set f351721b = new HashSet();

    /* renamed from: d */
    public boolean f351723d = false;

    /* renamed from: e */
    public int f351724e = 0;

    static {
        boolean zBooleanValue = false;
        try {
            zBooleanValue = ((Boolean) Class.forName("android.os.Build").getMethod("hasSmartBar", new Class[0]).invoke(null, new Object[0])).booleanValue();
        } catch (Exception unused) {
            String str = Build.DEVICE;
            if (str.equals("mx2")) {
                zBooleanValue = true;
            } else if (!str.equals("mx")) {
                str.equals("m9");
            }
        }
        f351716g = true ^ zBooleanValue;
        f351718i = new j(null);
        f351719j = new WeakHashMap();
    }

    public m(Activity activity) {
        l lVar;
        boolean z16 = false;
        this.f351720a = new WeakReference(activity);
        if (activity != null && (lVar = f351717h) != null) {
            ((MMFragmentActivity$$a) lVar).getClass();
            String str = MMFragmentActivity.EXTRA_USE_SYSTEM_DEFAULT_ENTER_EXIT_ANIM;
            if (ui.b(activity) || oj.z(activity.getTaskId())) {
                z16 = true;
            }
        }
        this.f351722c = z16;
    }

    public static m b(Activity activity) {
        if (!f351716g || activity == null) {
            return f351718i;
        }
        WeakHashMap weakHashMap = f351719j;
        m mVar = (m) weakHashMap.get(activity);
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(activity);
        weakHashMap.put(activity, mVar2);
        return mVar2;
    }

    public static m c(Activity activity) {
        return (!f351716g || activity == null) ? f351718i : (m) f351719j.get(activity);
    }

    public void a() {
        WeakReference weakReference = this.f351725f;
        View view = weakReference == null ? null : (View) weakReference.get();
        if (view != null) {
            view.setOnApplyWindowInsetsListener(null);
        }
    }

    public void d(k kVar) {
        View childAt;
        if (!this.f351723d) {
            this.f351723d = true;
            Activity activity = (Activity) this.f351720a.get();
            if (activity != null && activity.getWindow() != null) {
                m mVarC = c(activity);
                if (mVarC != null) {
                    mVarC.a();
                }
                try {
                    ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= viewGroup.getChildCount()) {
                            childAt = null;
                            break;
                        }
                        childAt = viewGroup.getChildAt(i16);
                        if (!"android:status:background".equals(childAt.getTransitionName()) && !"android:navigation:background".equals(childAt.getTransitionName())) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    if (childAt == null) {
                        childAt = viewGroup;
                    }
                    childAt.setOnApplyWindowInsetsListener(new i(this, viewGroup));
                    childAt.requestApplyInsets();
                    this.f351725f = new WeakReference(childAt);
                } catch (Exception e16) {
                    this.f351723d = false;
                    m2.e("MicroMsg.StatusBarHeightWatcher", "setOnApplyWindowInsetsListener e=%s", e16);
                }
            }
        }
        if (kVar != null) {
            ((HashSet) this.f351721b).add(new WeakReference(kVar));
            int i17 = this.f351724e;
            if (i17 > 0) {
                kVar.h6(i17);
            }
        }
    }

    public void e() {
        WeakReference weakReference = this.f351725f;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((View) this.f351725f.get()).requestApplyInsets();
    }

    public void f(k kVar) {
        if (kVar != null) {
            Set set = this.f351721b;
            Iterator it = new LinkedList(set).iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (kVar == weakReference.get() || weakReference.get() == null) {
                    ((HashSet) set).remove(weakReference);
                }
            }
        }
    }
}
