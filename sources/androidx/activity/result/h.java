package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import s3.m;

/* loaded from: classes12.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public Random f4914a = new Random();

    /* renamed from: b, reason: collision with root package name */
    public final Map f4915b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map f4916c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map f4917d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f4918e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final transient Map f4919f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Map f4920g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Bundle f4921h = new Bundle();

    public final boolean a(int i16, int i17, Intent intent) {
        b bVar;
        String str = (String) ((HashMap) this.f4915b).get(Integer.valueOf(i16));
        if (str == null) {
            return false;
        }
        f fVar = (f) ((HashMap) this.f4919f).get(str);
        if (fVar == null || (bVar = fVar.f4910a) == null || !this.f4918e.contains(str)) {
            ((HashMap) this.f4920g).remove(str);
            this.f4921h.putParcelable(str, new ActivityResult(i17, intent));
            return true;
        }
        bVar.a(fVar.f4911b.c(i17, intent));
        this.f4918e.remove(str);
        return true;
    }

    public abstract void b(int i16, e0.b bVar, Object obj, m mVar);

    public final void c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f4918e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f4914a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        Bundle bundle3 = this.f4921h;
        bundle3.putAll(bundle2);
        for (int i16 = 0; i16 < stringArrayList.size(); i16++) {
            String str = stringArrayList.get(i16);
            Map map = this.f4916c;
            HashMap map2 = (HashMap) map;
            boolean zContainsKey = map2.containsKey(str);
            Map map3 = this.f4915b;
            if (zContainsKey) {
                Integer num = (Integer) map2.remove(str);
                if (!bundle3.containsKey(str)) {
                    ((HashMap) map3).remove(num);
                }
            }
            int iIntValue = integerArrayList.get(i16).intValue();
            String str2 = stringArrayList.get(i16);
            ((HashMap) map3).put(Integer.valueOf(iIntValue), str2);
            ((HashMap) map).put(str2, Integer.valueOf(iIntValue));
        }
    }

    public final c d(final String str, y yVar, final e0.b bVar, final b bVar2) {
        o lifecycle = yVar.getLifecycle();
        if (lifecycle.b().a(n.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + yVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        f(str);
        Map map = this.f4917d;
        g gVar = (g) ((HashMap) map).get(str);
        if (gVar == null) {
            gVar = new g(lifecycle);
        }
        v vVar = new v() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.v
            public void onStateChanged(y yVar2, androidx.lifecycle.m mVar) {
                boolean zEquals = androidx.lifecycle.m.ON_START.equals(mVar);
                String str2 = str;
                h hVar = this.f4899g;
                if (!zEquals) {
                    if (androidx.lifecycle.m.ON_STOP.equals(mVar)) {
                        ((HashMap) hVar.f4919f).remove(str2);
                        return;
                    } else {
                        if (androidx.lifecycle.m.ON_DESTROY.equals(mVar)) {
                            hVar.g(str2);
                            return;
                        }
                        return;
                    }
                }
                Map map2 = hVar.f4919f;
                b bVar3 = bVar2;
                e0.b bVar4 = bVar;
                ((HashMap) map2).put(str2, new f(bVar3, bVar4));
                if (((HashMap) hVar.f4920g).containsKey(str2)) {
                    Object obj = ((HashMap) hVar.f4920g).get(str2);
                    ((HashMap) hVar.f4920g).remove(str2);
                    bVar3.a(obj);
                }
                ActivityResult activityResult = (ActivityResult) hVar.f4921h.getParcelable(str2);
                if (activityResult != null) {
                    hVar.f4921h.remove(str2);
                    bVar3.a(bVar4.c(activityResult.f4894d, activityResult.f4895e));
                }
            }
        };
        gVar.f4912a.a(vVar);
        gVar.f4913b.add(vVar);
        ((HashMap) map).put(str, gVar);
        return new d(this, str, bVar);
    }

    public final c e(String str, e0.b bVar, b bVar2) {
        f(str);
        ((HashMap) this.f4919f).put(str, new f(bVar2, bVar));
        Map map = this.f4920g;
        if (((HashMap) map).containsKey(str)) {
            Object obj = ((HashMap) map).get(str);
            ((HashMap) map).remove(str);
            bVar2.a(obj);
        }
        Bundle bundle = this.f4921h;
        ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str);
        if (activityResult != null) {
            bundle.remove(str);
            bVar2.a(bVar.c(activityResult.f4894d, activityResult.f4895e));
        }
        return new e(this, str, bVar);
    }

    public final void f(String str) {
        Map map = this.f4916c;
        if (((Integer) ((HashMap) map).get(str)) != null) {
            return;
        }
        int iNextInt = this.f4914a.nextInt(2147418112);
        while (true) {
            int i16 = iNextInt + 65536;
            Map map2 = this.f4915b;
            if (!((HashMap) map2).containsKey(Integer.valueOf(i16))) {
                ((HashMap) map2).put(Integer.valueOf(i16), str);
                ((HashMap) map).put(str, Integer.valueOf(i16));
                return;
            }
            iNextInt = this.f4914a.nextInt(2147418112);
        }
    }

    public final void g(String str) {
        Integer num;
        if (!this.f4918e.contains(str) && (num = (Integer) ((HashMap) this.f4916c).remove(str)) != null) {
            ((HashMap) this.f4915b).remove(num);
        }
        ((HashMap) this.f4919f).remove(str);
        Map map = this.f4920g;
        if (((HashMap) map).containsKey(str)) {
            Objects.toString(((HashMap) map).get(str));
            ((HashMap) map).remove(str);
        }
        Bundle bundle = this.f4921h;
        if (bundle.containsKey(str)) {
            Objects.toString(bundle.getParcelable(str));
            bundle.remove(str);
        }
        Map map2 = this.f4917d;
        g gVar = (g) ((HashMap) map2).get(str);
        if (gVar != null) {
            ArrayList arrayList = gVar.f4913b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                gVar.f4912a.c((v) it.next());
            }
            arrayList.clear();
            ((HashMap) map2).remove(str);
        }
    }
}
