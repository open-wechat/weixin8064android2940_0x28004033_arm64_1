package h6;

import am5.h;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import sj.e;
import uq1.j;

/* loaded from: classes11.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArrayList f259215d = new CopyOnWriteArrayList();

    /* renamed from: e, reason: collision with root package name */
    public static volatile b f259216e;

    public static b a() {
        if (f259216e == null) {
            synchronized (b.class) {
                if (f259216e == null) {
                    f259216e = new b();
                }
            }
        }
        return f259216e;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
                Objects.toString(activity);
                sj.a aVar = ch5.b.f23893a;
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                a.a aVar = (a.a) ((a) it.next());
                aVar.f15b.f18b.e(activity);
                aVar.f15b.f19c.remove(Integer.valueOf(activity.hashCode()));
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
                Objects.toString(activity);
                sj.a aVar = ch5.b.f23893a;
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostDestroyed(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostPaused(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStarted(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStopped(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreDestroyed(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPrePaused(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreResumed(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStopped(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).a(activity);
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                ((a) it.next()).getClass();
                Objects.toString(activity);
                sj.a aVar = ch5.b.f23893a;
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(final Activity activity) {
        Iterator it = f259215d.iterator();
        while (it.hasNext()) {
            try {
                a.a aVar = (a.a) ((a) it.next());
                aVar.getClass();
                a.b bVar = aVar.f15b;
                final j6.a aVarF = j6.a.f();
                if (activity == null) {
                    aVarF.getClass();
                } else {
                    aVarF.f277416f.post(new Runnable() { // from class: j6.a$$d
                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            a aVar2 = aVarF;
                            if (aVar2.f277412b) {
                                Activity activity2 = activity;
                                String simpleName = activity2.getClass().getSimpleName();
                                String strB = a.b.c().b();
                                Long l16 = (Long) a.b.c().f19c.get(Integer.valueOf(activity2.hashCode()));
                                long jLongValue = l16 != null ? l16.longValue() : System.currentTimeMillis();
                                String str = b.a() + ";" + b.g();
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("action", 8);
                                    jSONObject.put("uin", strB);
                                    jSONObject.put("startTime", jLongValue);
                                    jSONObject.put("pageName", simpleName);
                                    jSONObject.put("screenInfo", str);
                                    jSONObject.put("data", "");
                                } catch (JSONException unused) {
                                }
                                if (aVar2.f277413c != 1) {
                                    ((h) aVar2.f277414d).f(jSONObject.toString());
                                    return;
                                }
                                e eVar = a.b.c().f23g;
                                if (eVar != null) {
                                    ((j) eVar).b(jSONObject.toString());
                                }
                            }
                        }
                    });
                }
                bVar.f18b.e(activity);
                bVar.f19c.remove(Integer.valueOf(activity.hashCode()));
            } catch (Exception e16) {
                ch5.b.a("enricwu", e16.getMessage());
            }
        }
    }
}
