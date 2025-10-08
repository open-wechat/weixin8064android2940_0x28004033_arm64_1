package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.gd.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes11.dex */
public final class gd<T extends a> {

    /* renamed from: c, reason: collision with root package name */
    private static final int f31004c = 50;

    /* renamed from: e, reason: collision with root package name */
    private static final int f31005e = 40;

    /* renamed from: a, reason: collision with root package name */
    private final ft f31006a;

    /* renamed from: b, reason: collision with root package name */
    private final int f31007b;

    /* renamed from: d, reason: collision with root package name */
    private Set<T> f31008d;

    /* renamed from: f, reason: collision with root package name */
    private List<gd<T>> f31009f;

    public interface a {
        fu a();
    }

    private gd(double d16, double d17, double d18, double d19) {
        this(new ft(d16, d17, d18, d19));
    }

    private boolean b(T t16) {
        fu fuVarA = t16.a();
        if (!this.f31006a.a(fuVarA.f30905a, fuVarA.f30906b)) {
            return false;
        }
        double d16 = fuVarA.f30905a;
        double d17 = fuVarA.f30906b;
        gd<T> gdVar = this;
        while (true) {
            List<gd<T>> list = gdVar.f31009f;
            if (list == null) {
                break;
            }
            ft ftVar = gdVar.f31006a;
            gdVar = d17 < ftVar.f30904f ? d16 < ftVar.f30903e ? list.get(0) : list.get(1) : d16 < ftVar.f30903e ? list.get(2) : list.get(3);
        }
        Set<T> set = gdVar.f31008d;
        if (set == null) {
            return false;
        }
        return set.remove(t16);
    }

    public final void a(T t16) {
        fu fuVarA = t16.a();
        if (this.f31006a.a(fuVarA.f30905a, fuVarA.f30906b)) {
            a(fuVarA.f30905a, fuVarA.f30906b, t16);
        }
    }

    public gd(ft ftVar) {
        this(ftVar, 0);
    }

    private gd(double d16, double d17, double d18, double d19, int i16) {
        this(new ft(d16, d17, d18, d19), i16);
    }

    private gd(ft ftVar, int i16) {
        this.f31009f = null;
        this.f31006a = ftVar;
        this.f31007b = i16;
    }

    private void a(double d16, double d17, T t16) {
        gd<T> gdVar = this;
        while (true) {
            List<gd<T>> list = gdVar.f31009f;
            if (list == null) {
                break;
            }
            ft ftVar = gdVar.f31006a;
            if (d17 < ftVar.f30904f) {
                if (d16 < ftVar.f30903e) {
                    gdVar = list.get(0);
                } else {
                    gdVar = list.get(1);
                }
            } else if (d16 < ftVar.f30903e) {
                gdVar = list.get(2);
            } else {
                gdVar = list.get(3);
            }
        }
        if (gdVar.f31008d == null) {
            gdVar.f31008d = new HashSet();
        }
        gdVar.f31008d.add(t16);
        if (gdVar.f31008d.size() <= 50 || gdVar.f31007b >= 40) {
            return;
        }
        gdVar.a();
    }

    private boolean b(double d16, double d17, T t16) {
        gd<T> gdVar = this;
        while (true) {
            List<gd<T>> list = gdVar.f31009f;
            if (list == null) {
                break;
            }
            ft ftVar = gdVar.f31006a;
            if (d17 < ftVar.f30904f) {
                if (d16 < ftVar.f30903e) {
                    gdVar = list.get(0);
                } else {
                    gdVar = list.get(1);
                }
            } else if (d16 < ftVar.f30903e) {
                gdVar = list.get(2);
            } else {
                gdVar = list.get(3);
            }
        }
        Set<T> set = gdVar.f31008d;
        if (set == null) {
            return false;
        }
        return set.remove(t16);
    }

    private void a() {
        ArrayList arrayList = new ArrayList(4);
        this.f31009f = arrayList;
        ft ftVar = this.f31006a;
        arrayList.add(new gd(ftVar.f30899a, ftVar.f30903e, ftVar.f30900b, ftVar.f30904f, this.f31007b + 1));
        List<gd<T>> list = this.f31009f;
        ft ftVar2 = this.f31006a;
        list.add(new gd<>(ftVar2.f30903e, ftVar2.f30901c, ftVar2.f30900b, ftVar2.f30904f, this.f31007b + 1));
        List<gd<T>> list2 = this.f31009f;
        ft ftVar3 = this.f31006a;
        list2.add(new gd<>(ftVar3.f30899a, ftVar3.f30903e, ftVar3.f30904f, ftVar3.f30902d, this.f31007b + 1));
        List<gd<T>> list3 = this.f31009f;
        ft ftVar4 = this.f31006a;
        list3.add(new gd<>(ftVar4.f30903e, ftVar4.f30901c, ftVar4.f30904f, ftVar4.f30902d, this.f31007b + 1));
        Set<T> set = this.f31008d;
        this.f31008d = null;
        for (T t16 : set) {
            a(t16.a().f30905a, t16.a().f30906b, t16);
        }
    }

    private void b() {
        this.f31009f = null;
        Set<T> set = this.f31008d;
        if (set != null) {
            set.clear();
        }
    }

    public final Collection<T> a(ft ftVar) {
        ArrayList arrayList = new ArrayList();
        a(ftVar, arrayList);
        return arrayList;
    }

    private void a(ft ftVar, Collection<T> collection) {
        if (this.f31006a.a(ftVar)) {
            List<gd<T>> list = this.f31009f;
            if (list != null) {
                Iterator<gd<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(ftVar, collection);
                }
                return;
            }
            Set<T> set = this.f31008d;
            if (set != null) {
                ft ftVar2 = this.f31006a;
                if (ftVar2.f30899a >= ftVar.f30899a && ftVar2.f30901c <= ftVar.f30901c && ftVar2.f30900b >= ftVar.f30900b && ftVar2.f30902d <= ftVar.f30902d) {
                    collection.addAll(set);
                    return;
                }
                for (T t16 : set) {
                    fu fuVarA = t16.a();
                    if (ftVar.a(fuVarA.f30905a, fuVarA.f30906b)) {
                        collection.add(t16);
                    }
                }
            }
        }
    }
}
