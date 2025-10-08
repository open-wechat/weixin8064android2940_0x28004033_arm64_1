package ux1;

import android.content.Intent;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentActivity;
import com.tencent.mm.ui.component.UIComponentFragment;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a */
    public String f376730a;

    /* renamed from: b */
    public String f376731b;

    /* renamed from: c */
    public boolean f376732c;

    /* renamed from: d */
    public boolean f376733d;

    /* renamed from: e */
    public final sx1.f f376734e;

    /* renamed from: f */
    public WeakReference f376735f;
    private Field field_activity;
    private Field field_fragments;

    /* renamed from: g */
    public WeakReference f376736g;

    /* renamed from: i */
    public int f376738i;

    /* renamed from: j */
    public boolean f376739j;

    /* renamed from: l */
    public final HashMap f376741l;

    /* renamed from: m */
    public final g f376742m;

    /* renamed from: h */
    public int f376737h = -1;

    /* renamed from: k */
    public final Object f376740k = new Object();

    public h() throws NoSuchFieldException, SecurityException {
        this.f376733d = true;
        this.f376738i = -1;
        HashMap map = new HashMap();
        this.f376741l = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("onUserVisibleFragmentChange", "(ZILcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;)V"));
        arrayList.add(new Pair("onFragmentChange", "(IIII)V"));
        map.put("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$", new Pair("com/tencent/mm/plugin/finder/view/FinderFragmentChangeObserver", arrayList));
        try {
            Field declaredField = FinderFragmentChangeObserver.class.getDeclaredField(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            this.field_activity = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Field declaredField2 = FinderFragmentChangeObserver.class.getDeclaredField("fragments");
            this.field_fragments = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.FinderFragmentCallback", e16, "FinderFragmentCallback reflect crash: " + e16.getMessage(), new Object[0]);
        }
        this.f376738i = -1;
        this.f376730a = null;
        this.f376731b = null;
        this.f376732c = false;
        this.f376733d = true;
        this.f376734e = new sx1.f();
        this.f376742m = new g(this);
    }

    public static final UIComponentActivity a(h hVar, Object obj) {
        hVar.getClass();
        try {
            Field field = hVar.field_activity;
            Object obj2 = field != null ? field.get(obj) : null;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.ui.component.UIComponentActivity");
            return (UIComponentActivity) obj2;
        } catch (Exception unused) {
            return null;
        }
    }

    public final UIComponentFragment b(Object obj, int i16) {
        if (obj != null && i16 >= 0) {
            try {
                return c(obj, i16);
            } catch (Exception unused) {
                WeakReference weakReference = this.f376736g;
                return weakReference != null ? (UIComponentFragment) weakReference.get() : null;
            }
        }
        WeakReference weakReference2 = this.f376736g;
        if (weakReference2 != null) {
            return (UIComponentFragment) weakReference2.get();
        }
        return null;
    }

    public final UIComponentFragment c(Object obj, int i16) {
        if (i16 < 0) {
            return null;
        }
        try {
            Field field = this.field_fragments;
            Object obj2 = field != null ? field.get(obj) : null;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Object obj3 = ((List) obj2).get(i16);
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.ui.component.UIComponentFragment");
            return (UIComponentFragment) obj3;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.FinderFragmentCallback", e16, "getFragment exception: " + e16.getMessage(), new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(androidx.fragment.app.FragmentActivity r9, long r10) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ux1.h.d(androidx.fragment.app.FragmentActivity, long):void");
    }

    public final void e(FragmentActivity activity, long j16) {
        Fragment fragmentC;
        String stringExtra;
        kotlin.jvm.internal.o.g(activity, "activity");
        sx1.f fVar = this.f376734e;
        if (fVar != null) {
            vx1.g gVar = new vx1.g(null, null, 0L, 0L, 0L, null, null, 0, false, null, null, null, false, 0, false, 0, 0, null, 262143, null);
            fVar.f359481d = gVar;
            gVar.f387078a = by1.g.aa().ya();
            vx1.g gVar2 = fVar.f359481d;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("statyTimeStaticHome");
                throw null;
            }
            gVar2.f387079b = fx1.b.h(activity.getClass().getName());
            vx1.g gVar3 = fVar.f359481d;
            if (gVar3 == null) {
                kotlin.jvm.internal.o.o("statyTimeStaticHome");
                throw null;
            }
            gVar3.f387081d = j16;
            gVar3.f387084g = "143";
            j[] jVarArr = j.f376747d;
            gVar3.f387085h = 0;
            Intent intent = activity.getIntent();
            if (intent == null || (stringExtra = intent.getStringExtra("key_extra_info")) == null) {
                stringExtra = "";
            }
            gVar3.f387087j = stringExtra;
            vx1.g gVar4 = fVar.f359481d;
            if (gVar4 == null) {
                kotlin.jvm.internal.o.o("statyTimeStaticHome");
                throw null;
            }
            String str = gVar4.f387087j;
            rz.m.f350841a = str != null ? str : "";
            m2.j("HABBYGE-MALI.FinderHomeMonitor", "onFinderHomeUIResume...", null);
        }
        if (this.f376731b != null && !kotlin.jvm.internal.o.b(activity.getClass().getName(), this.f376731b) && !this.f376732c) {
            this.f376732c = false;
            this.f376731b = null;
            this.f376730a = null;
            if (fVar != null) {
                fVar.e(activity, j16, true);
                return;
            }
            return;
        }
        if (this.f376732c) {
            this.f376732c = false;
            this.f376731b = null;
            this.f376730a = null;
        } else {
            if (fVar == null || (fragmentC = fVar.c(activity)) == null) {
                return;
            }
            fVar.b(activity, fragmentC, j16, 2);
        }
    }
}
