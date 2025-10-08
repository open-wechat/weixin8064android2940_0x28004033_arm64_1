package q93;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.ui.MultiTaskPanelContainer;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import r93.e0;
import zq.q;

/* loaded from: classes9.dex */
public abstract class b implements h93.b {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f333976d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f333977e;

    /* renamed from: f, reason: collision with root package name */
    public final String f333978f;

    /* renamed from: g, reason: collision with root package name */
    public MultiTaskPanelContainer f333979g;

    /* renamed from: h, reason: collision with root package name */
    public View f333980h;

    /* renamed from: i, reason: collision with root package name */
    public h93.h f333981i;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f333982m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f333983n;

    public b(AppCompatActivity activity, Bundle bundle) {
        o.g(activity, "activity");
        this.f333976d = activity;
        this.f333977e = bundle;
        this.f333978f = "MicroMsg.MultiTask.MultiTaskPanelItem";
        this.f333982m = new HashSet();
        this.f333983n = new HashMap();
    }

    public final h93.h a(int i16, String id6) {
        o.g(id6, "id");
        for (h93.h hVar : this.f333982m) {
            if (hVar.F4(i16)) {
                HashMap map = this.f333983n;
                if (map.containsKey(id6) && o.b(hVar, map.get(id6))) {
                    return hVar;
                }
            }
        }
        return null;
    }

    public final h93.h b(int i16, String id6) {
        MultiTaskPanelContainer multiTaskPanelContainer;
        o.g(id6, "id");
        Iterator it = this.f333982m.iterator();
        while (it.hasNext()) {
            h93.h hVar = (h93.h) it.next();
            if (hVar.F4(i16)) {
                HashMap map = this.f333983n;
                if (map.containsKey(id6) && o.b(hVar, map.get(id6))) {
                    return hVar;
                }
            }
        }
        Class cls = (Class) i1.f141633v.get(Integer.valueOf(i16));
        if (cls == null) {
            Iterator it5 = ((zq.e) ((zq.c) zq.g.f(u50.e.class)).all()).iterator();
            while (it5.hasNext()) {
                q qVar = (q) it5.next();
                if (qVar.hasKey(Integer.valueOf(i16))) {
                    u50.e eVar = (u50.e) qVar.get();
                    cls = eVar != null ? eVar.get(i16) : null;
                }
            }
        }
        if (cls != null) {
            h93.h hVarD = d(id6, cls);
            if ((hVarD != null ? hVarD.K() : null) == h93.a.f260156f && (multiTaskPanelContainer = this.f333979g) != null) {
                View viewInflate = this.f333976d.getLayoutInflater().inflate(hVarD.getLayoutId(), (ViewGroup) null);
                multiTaskPanelContainer.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
                if (viewInflate != null) {
                    hVarD.setRootView(viewInflate);
                    View rootView = hVarD.getRootView();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(rootView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/panel/BaseMultiTaskPanel", "getSnapShotUIC", "(ILjava/lang/String;)Lcom/tencent/mm/plugin/multitask/ui/MultiTaskUIComponent;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    rootView.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(rootView, "com/tencent/mm/plugin/multitask/ui/panel/BaseMultiTaskPanel", "getSnapShotUIC", "(ILjava/lang/String;)Lcom/tencent/mm/plugin/multitask/ui/MultiTaskUIComponent;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                hVarD.B3(null);
                return hVarD;
            }
        }
        return null;
    }

    public final h93.h c(MultiTaskInfo multiTaskInfo) {
        o.g(multiTaskInfo, "multiTaskInfo");
        int i16 = multiTaskInfo.field_type;
        this.f333981i = null;
        for (h93.h hVar : this.f333982m) {
            if (hVar.F4(i16)) {
                HashMap map = this.f333983n;
                if (map.containsKey(multiTaskInfo.field_id) && o.b(hVar, map.get(multiTaskInfo.field_id))) {
                    if (hVar.K() == h93.a.f260154d) {
                        View rootView = hVar.getRootView();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(rootView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/panel/BaseMultiTaskPanel", "getUIComponent", "(Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;)Lcom/tencent/mm/plugin/multitask/ui/MultiTaskUIComponent;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        rootView.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(rootView, "com/tencent/mm/plugin/multitask/ui/panel/BaseMultiTaskPanel", "getUIComponent", "(Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;)Lcom/tencent/mm/plugin/multitask/ui/MultiTaskUIComponent;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    this.f333981i = hVar;
                    f();
                    return hVar;
                }
            }
        }
        HashMap map2 = i1.f141633v;
        Class cls = (Class) i1.f141633v.get(Integer.valueOf(i16));
        if (cls == null) {
            for (q qVar : ((zq.c) zq.g.f(u50.e.class)).all()) {
                if (qVar.hasKey(Integer.valueOf(i16))) {
                    u50.e eVar = (u50.e) qVar.get();
                    cls = eVar != null ? eVar.get(i16) : null;
                }
            }
        }
        if (cls == null) {
            return null;
        }
        h93.h hVarD = d(multiTaskInfo.field_id, cls);
        AppCompatActivity activity = this.f333976d;
        if (hVarD != null) {
            o.g(activity, "activity");
            ((MultiTaskUIC) z.f207384a.a(activity).a(MultiTaskUIC.class)).getClass();
        } else {
            hVarD = null;
        }
        if ((hVarD != null ? hVarD.K() : null) == h93.a.f260154d) {
            MultiTaskPanelContainer multiTaskPanelContainer = this.f333979g;
            if (multiTaskPanelContainer != null) {
                View viewInflate = activity.getLayoutInflater().inflate(hVarD.getLayoutId(), (ViewGroup) null);
                multiTaskPanelContainer.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
                if (viewInflate != null) {
                    hVarD.setRootView(viewInflate);
                }
                Bundle bundle = this.f333977e;
                hVarD.onCreateBefore(bundle);
                hVarD.B3(multiTaskInfo);
                hVarD.onCreate(bundle);
                hVarD.onCreateAfter(bundle);
                hVarD.onStart();
                if ((activity instanceof MMFragmentActivity) && !((MMFragmentActivity) activity).isPaused()) {
                    hVarD.onResume();
                    hVarD.G3();
                }
            }
        } else {
            MultiTaskPanelContainer multiTaskPanelContainer2 = this.f333979g;
            if (multiTaskPanelContainer2 != null && hVarD != null) {
                hVarD.setRootView(multiTaskPanelContainer2);
            }
        }
        this.f333981i = hVarD;
        return hVarD;
    }

    public final h93.h d(String str, Class cls) {
        h93.h hVar;
        if (d05.o.class.isAssignableFrom(cls)) {
            try {
                hVar = (h93.h) cls.getConstructor(AppCompatActivity.class).newInstance(this.f333976d);
            } catch (IllegalAccessException e16) {
                throw new RuntimeException("Cannot create an instance of " + cls, e16);
            } catch (InstantiationException e17) {
                throw new RuntimeException("Cannot create an instance of " + cls, e17);
            } catch (NoSuchMethodException e18) {
                throw new RuntimeException("Cannot create an instance of " + cls, e18);
            } catch (InvocationTargetException e19) {
                throw new RuntimeException("Cannot create an instance of " + cls, e19);
            }
        } else {
            hVar = null;
        }
        if (hVar != null) {
            this.f333982m.add(hVar);
            if (str != null) {
            }
        }
        return hVar;
    }

    public void e() {
        Object[] objArr = new Object[1];
        h93.h hVar = this.f333981i;
        objArr[0] = hVar != null ? hVar.toString() : null;
        m2.j(this.f333978f, "onMultiTaskPagePause, uic: %s", objArr);
        h93.h hVar2 = this.f333981i;
        if (hVar2 != null) {
            hVar2.F3();
        }
    }

    public void f() {
        Object[] objArr = new Object[1];
        h93.h hVar = this.f333981i;
        objArr[0] = hVar != null ? hVar.toString() : null;
        m2.j(this.f333978f, "onMultiTaskPageResume, uic: %s", objArr);
        h93.h hVar2 = this.f333981i;
        if (hVar2 != null) {
            hVar2.G3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.o.g(r4, r0)
            java.util.HashMap r0 = r3.f333983n
            boolean r1 = r0.containsKey(r4)
            if (r1 == 0) goto L5e
            java.lang.Object r1 = r0.get(r4)
            h93.h r1 = (h93.h) r1
            java.util.HashSet r2 = r3.f333982m
            java.util.Collection r2 = kotlin.jvm.internal.m0.a(r2)
            r2.remove(r1)
            r0.remove(r4)
            r4 = 0
            if (r1 == 0) goto L27
            h93.a r0 = r1.K()
            goto L28
        L27:
            r0 = r4
        L28:
            h93.a r2 = h93.a.f260154d
            if (r0 == r2) goto L36
            if (r1 == 0) goto L32
            h93.a r4 = r1.K()
        L32:
            h93.a r0 = h93.a.f260156f
            if (r4 != r0) goto L57
        L36:
            android.view.View r4 = r1.getRootView()
            android.view.ViewParent r4 = r4.getParent()
            if (r4 == 0) goto L57
            android.view.View r4 = r1.getRootView()
            android.view.ViewParent r4 = r4.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.o.e(r4, r0)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            android.view.View r0 = r1.getRootView()
            r4.removeView(r0)
        L57:
            if (r1 == 0) goto L5c
            r1.E3()
        L5c:
            r4 = 1
            return r4
        L5e:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: q93.b.g(java.lang.String):boolean");
    }

    @Override // d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // d05.g
    public void onBeforeFinish(Intent intent) {
    }

    @Override // d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        h93.h hVarA = a(0, "MultiTaskForMinusScreen");
        if (hVarA != null) {
            ((e0) hVarA).onConfigurationChanged(newConfig);
        }
    }

    @Override // d05.g
    public void onCreateAfter(Bundle bundle) {
    }

    @Override // d05.g
    public void onCreateBefore(Bundle bundle) {
    }

    @Override // d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // d05.g
    public void onPause() {
        m2.j(this.f333978f, "onPause", null);
    }

    @Override // d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
    }

    @Override // d05.g
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // d05.g
    public void onResume() {
        m2.j(this.f333978f, "onResume", null);
    }

    @Override // d05.g
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // d05.g
    public void onStart() {
        m2.j(this.f333978f, "onStart", null);
    }

    @Override // d05.g
    public void onStop() {
        m2.j(this.f333978f, "onStop", null);
    }
}
