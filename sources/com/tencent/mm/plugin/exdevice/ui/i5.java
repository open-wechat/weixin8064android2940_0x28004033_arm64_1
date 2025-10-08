package com.tencent.mm.plugin.exdevice.ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.o47;

/* loaded from: classes7.dex */
public class i5 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f93959d;

    /* renamed from: e, reason: collision with root package name */
    public List f93960e;

    /* renamed from: f, reason: collision with root package name */
    public Map f93961f;

    /* renamed from: h, reason: collision with root package name */
    public String f93963h;

    /* renamed from: i, reason: collision with root package name */
    public b7 f93964i;

    /* renamed from: m, reason: collision with root package name */
    public final String f93965m;

    /* renamed from: o, reason: collision with root package name */
    public o47 f93967o;

    /* renamed from: p, reason: collision with root package name */
    public List f93968p;

    /* renamed from: n, reason: collision with root package name */
    public boolean f93966n = false;

    /* renamed from: q, reason: collision with root package name */
    public final d7 f93969q = new d7();

    /* renamed from: r, reason: collision with root package name */
    public final View.OnClickListener f93970r = new d5(this);

    /* renamed from: s, reason: collision with root package name */
    public final View.OnClickListener f93971s = new e5(this);

    /* renamed from: t, reason: collision with root package name */
    public final View.OnClickListener f93972t = new f5(this);

    /* renamed from: g, reason: collision with root package name */
    public final String f93962g = nt0.w1.s();

    public i5(Context context, String str) {
        this.f93959d = context;
        this.f93965m = str;
    }

    public List a(ArrayList arrayList, ArrayList arrayList2, boolean z16) {
        if (arrayList == null) {
            try {
                arrayList = new ArrayList();
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ExdeviceRankAdapter", "ap: rank exception,null info", null);
                return new ArrayList();
            }
        }
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        List listD = d(arrayList, arrayList2, z16);
        this.f93968p = listD;
        return listD;
    }

    public vv1.d c(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vv1.d dVar = (vv1.d) it.next();
            if (str.equalsIgnoreCase(dVar.field_username)) {
                return dVar;
            }
        }
        return null;
    }

    public final List d(ArrayList arrayList, ArrayList arrayList2, boolean z16) {
        boolean z17;
        LinkedList linkedList = new LinkedList(arrayList);
        ArrayList arrayList3 = new ArrayList();
        String str = this.f93962g;
        vv1.d dVarC = c(str, arrayList2);
        String str2 = this.f93965m;
        d7 d7Var = this.f93969q;
        if (dVarC != null) {
            d7Var.f93888e = dVarC;
            d7Var.f93885b = 3;
            if (dVarC.field_score == 0) {
                m14.e eVar = (m14.e) bv4.n0.c(m14.e.class);
                Activity activity = (Activity) this.f93959d;
                l14.w wVar = (l14.w) eVar;
                wVar.getClass();
                com.tencent.mm.sdk.platformtools.x3.h(new l14.v(wVar, activity, str));
            }
        } else {
            d7Var.f93888e = null;
            d7Var.f93886c = str2;
            d7Var.f93887d = str;
            d7Var.f93885b = 7;
        }
        if (z16) {
            d7Var.f93884a = 2;
        } else {
            d7Var.f93884a = 1;
        }
        arrayList3.add(d7Var.a());
        d7Var.f93884a = 0;
        arrayList3.add(d7Var.a());
        f(linkedList, str);
        ArrayList arrayList4 = new ArrayList();
        linkedList.size();
        linkedList.toString();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            vv1.d dVar = (vv1.d) it.next();
            d7Var.f93888e = dVar;
            d7Var.f93884a = 1;
            d7Var.f93885b = 4;
            arrayList4.add(d7Var.a());
            if (linkedList.size() > 0) {
                String str3 = dVar.field_username;
                try {
                    Iterator it5 = linkedList.iterator();
                    while (it5.hasNext()) {
                        if (((vv1.c) it5.next()).field_username.equalsIgnoreCase(str3)) {
                            z17 = true;
                            break;
                        }
                    }
                } catch (Exception e16) {
                    e16.toString();
                }
                z17 = false;
                if (z17) {
                    d7Var.f93888e = dVar;
                    d7Var.f93884a = 1;
                    d7Var.f93885b = 2;
                    arrayList3.add(d7Var.a());
                    f(linkedList, dVar.field_username);
                }
            }
        }
        if (linkedList.size() > 0) {
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                d7Var.f93887d = ((vv1.c) it6.next()).field_username;
                d7Var.f93886c = str2;
                d7Var.f93888e = null;
                d7Var.f93884a = 1;
                d7Var.f93885b = 6;
                arrayList3.add(d7Var.a());
            }
        }
        if (arrayList3.size() > 2) {
            ((e7) arrayList3.get(arrayList3.size() - 1)).f93904c = 2 | ((e7) arrayList3.get(arrayList3.size() - 1)).f93904c | 1;
            d7Var.f93884a = 0;
            d7Var.f93888e = null;
            arrayList3.add(d7Var.a());
        }
        if (arrayList4.size() > 1) {
            ((e7) arrayList4.get(arrayList4.size() - 1)).f93904c = 5;
        }
        arrayList3.addAll(arrayList4);
        arrayList2.size();
        arrayList2.toString();
        arrayList3.size();
        arrayList3.toString();
        return arrayList3;
    }

    public final void f(LinkedList linkedList, String str) {
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                vv1.c cVar = (vv1.c) it.next();
                if (cVar.field_username.equalsIgnoreCase(str)) {
                    cVar.toString();
                    it.remove();
                }
            }
        }
    }

    public void g(o47 o47Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceRankAdapter", "setMySelfInfo: mySelfInfo:%s", o47Var);
        this.f93967o = o47Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f93960e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (e7) this.f93960e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return ((e7) this.f93960e.get(i16)).f93903b;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01b6  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r31, android.view.View r32, android.view.ViewGroup r33) {
        /*
            Method dump skipped, instructions count: 1802
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.ui.i5.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        return false;
    }
}
