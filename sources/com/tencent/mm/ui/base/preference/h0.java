package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class h0 extends BaseAdapter implements r {

    /* renamed from: d */
    public final o0 f186215d;

    /* renamed from: n */
    public final SharedPreferences f186222n;

    /* renamed from: o */
    public final Context f186223o;

    /* renamed from: u */
    public final ListView f186229u;

    /* renamed from: x */
    public q0 f186232x;

    /* renamed from: e */
    public final LinkedList f186216e = new LinkedList();

    /* renamed from: f */
    public final HashMap f186217f = new HashMap();

    /* renamed from: g */
    public final HashSet f186218g = new HashSet();

    /* renamed from: h */
    public final LinkedList f186219h = new LinkedList();

    /* renamed from: i */
    public final HashMap f186220i = new HashMap();

    /* renamed from: m */
    public final HashMap f186221m = new HashMap();

    /* renamed from: p */
    public final List f186224p = new LinkedList();

    /* renamed from: q */
    public final CopyOnWriteArrayList f186225q = new CopyOnWriteArrayList();

    /* renamed from: r */
    public int[] f186226r = new int[0];

    /* renamed from: s */
    public boolean f186227s = false;

    /* renamed from: t */
    public boolean f186228t = false;

    /* renamed from: v */
    public boolean f186230v = true;

    /* renamed from: w */
    public boolean f186231w = true;

    /* renamed from: y */
    public final q3 f186233y = new e0(this, Looper.getMainLooper());

    /* renamed from: z */
    public long f186234z = 0;
    public long A = 0;

    public h0(Context context, ListView listView, SharedPreferences sharedPreferences) {
        this.f186215d = new o0(context);
        this.f186223o = context;
        this.f186229u = listView;
        this.f186222n = sharedPreferences;
    }

    public static String k(Preference preference) {
        String str = preference.f186190q;
        if (str != null && str.length() > 0) {
            return preference.f186190q;
        }
        return "_anonymous_pref@" + preference.hashCode();
    }

    public static String l(Preference preference) {
        return preference.getClass().getName() + "L" + preference.u() + ExifInterface.LONGITUDE_WEST + preference.H;
    }

    public static boolean p(int i16) {
        return i16 == R.layout.byv || i16 == R.layout.c11 || i16 == R.layout.c13 || i16 == R.layout.b3d;
    }

    public static void s(Preference preference, SharedPreferences sharedPreferences) {
        if (preference instanceof CheckBoxPreference) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
            if (checkBoxPreference.f186195v) {
                checkBoxPreference.W(sharedPreferences.getBoolean(preference.f186190q, ((CheckBoxPreference) preference).V()));
            }
        }
        if (preference instanceof DialogPreference) {
            DialogPreference dialogPreference = (DialogPreference) preference;
            if (dialogPreference.f186195v) {
                String string = sharedPreferences.getString(preference.f186190q, null);
                i iVar = dialogPreference.K;
                iVar.f186239h = string;
            }
        }
        if (preference instanceof EditPreference) {
            EditPreference editPreference = (EditPreference) preference;
            if (editPreference.f186195v) {
                String string2 = sharedPreferences.getString(preference.f186190q, null);
                editPreference.N = string2;
                editPreference.P(string2);
            }
        }
    }

    public void a(g0 g0Var) {
        List list = this.f186224p;
        if (((LinkedList) list).contains(g0Var)) {
            return;
        }
        ((LinkedList) list).add(g0Var);
    }

    public void c(AbsListView.OnScrollListener onScrollListener) {
        if (onScrollListener == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f186225q;
        if (copyOnWriteArrayList.size() == 0) {
            this.f186229u.setOnScrollListener(new f0(this));
        }
        if (copyOnWriteArrayList.contains(onScrollListener)) {
            return;
        }
        copyOnWriteArrayList.add(onScrollListener);
    }

    public void d(Preference preference, int i16) {
        f(preference, i16);
        if (this.f186227s) {
            return;
        }
        notifyDataSetChanged();
    }

    public final void f(Preference preference, int i16) {
        String strK = k(preference);
        this.f186217f.put(strK, preference);
        LinkedList linkedList = this.f186216e;
        if (i16 == -1) {
            i16 = linkedList.size();
        }
        linkedList.add(i16, strK);
        HashMap map = this.f186220i;
        if (!map.containsKey(l(preference)) && this.f186227s) {
            map.put(l(preference), Integer.valueOf(map.size()));
        }
        String str = preference.f186196w;
        if (str != null) {
            this.f186221m.put(str + "|" + preference.f186190q, preference.f186190q);
        }
    }

    public void g(int i16) {
        this.f186227s = true;
        o0 o0Var = this.f186215d;
        o0Var.getClass();
        XmlResourceParser xml = o0Var.f186260a.getResources().getXml(i16);
        try {
            o0Var.c(xml, this, true);
            xml.close();
            this.f186227s = false;
            ListView listView = this.f186229u;
            if (listView == null) {
                notifyDataSetChanged();
            } else {
                listView.setAdapter((ListAdapter) this);
                notifyDataSetChanged();
            }
        } catch (Throwable th6) {
            xml.close();
            throw th6;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f186219h.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f186217f.get(this.f186219h.get(i16));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        LinkedList linkedList = this.f186219h;
        if (i16 > linkedList.size() - 1) {
            return -1;
        }
        Integer num = (Integer) this.f186220i.get(l((Preference) this.f186217f.get(linkedList.get(i16))));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View view2;
        ViewGroup viewGroup2;
        LinkedList linkedList = this.f186219h;
        if (i16 > linkedList.size()) {
            return view;
        }
        Preference preference = (Preference) this.f186217f.get(linkedList.get(i16));
        if (preference instanceof CheckBoxPreference) {
            preference.L(this.f186232x);
        }
        if (this.f186220i.containsKey(l(preference))) {
            view2 = view;
            viewGroup2 = viewGroup;
        } else {
            viewGroup2 = viewGroup;
            view2 = null;
        }
        View viewB = preference.B(view2, viewGroup2);
        viewB.setTag(R.id.pgt, linkedList.get(i16));
        int i17 = this.f186226r[i16];
        View viewFindViewById = viewB.findViewById(R.id.cgi);
        View viewFindViewById2 = viewB.findViewById(R.id.ofy);
        if (viewFindViewById != null) {
            View viewFindViewById3 = viewFindViewById.findViewById(R.id.oct);
            viewFindViewById.getPaddingLeft();
            viewFindViewById.getPaddingRight();
            viewFindViewById.getPaddingTop();
            viewFindViewById.getPaddingBottom();
            int paddingLeft = viewB.getPaddingLeft();
            int paddingRight = viewB.getPaddingRight();
            int paddingTop = viewB.getPaddingTop();
            int paddingBottom = viewB.getPaddingBottom();
            int i18 = i17 & 2;
            Context context = this.f186223o;
            if (i18 != 0) {
                int paddingLeft2 = viewFindViewById.getPaddingLeft();
                if (this.f186231w) {
                    viewFindViewById.setBackground(lk.d(context, R.attr.gp));
                }
                viewFindViewById.setPadding(paddingLeft2, 0, 0, 0);
                if (viewFindViewById3 != null && viewFindViewById3.getBackground() != null) {
                    viewFindViewById3.setBackground(null);
                }
            } else if (viewFindViewById3 != null) {
                int paddingTop2 = viewFindViewById3.getPaddingTop();
                int paddingBottom2 = viewFindViewById3.getPaddingBottom();
                viewFindViewById3.setBackground(lk.d(context, R.attr.gp));
                viewFindViewById3.setPadding(0, paddingTop2, 0, paddingBottom2);
                if (viewFindViewById.getBackground() != null) {
                    viewFindViewById.setBackground(null);
                }
            }
            viewB.setBackgroundResource(R.drawable.azm);
            viewB.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        }
        if (viewFindViewById2 != null) {
            if ((i17 & 1) == 0 || !this.f186230v) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/base/preference/MMPreferenceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/base/preference/MMPreferenceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/base/preference/MMPreferenceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/base/preference/MMPreferenceAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        Iterator it = this.f186224p.iterator();
        while (it.hasNext()) {
            ((g0) it.next()).a(viewB, preference);
        }
        return viewB;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        if (!this.f186228t) {
            this.f186228t = true;
        }
        return Math.max(1, this.f186220i.size());
    }

    public Preference h(String str) {
        return (Preference) this.f186217f.get(str);
    }

    public List j() {
        ArrayList arrayList = new ArrayList(this.f186217f.values());
        Collections.sort(arrayList, new d0(this));
        return arrayList;
    }

    public CheckBoxPreference m(String str, boolean z16) {
        HashSet hashSet = this.f186218g;
        if (z16) {
            if (hashSet.contains(str)) {
                return null;
            }
            hashSet.add(str);
        } else if (!hashSet.remove(str)) {
            return null;
        }
        notifyDataSetChanged();
        return null;
    }

    public int n(String str) {
        return this.f186216e.indexOf(str);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        if (oj.y()) {
            if (qy1.d.g().i("clicfg_hwmagic_mmpreference_notify_switch", 1, true, true) == 1) {
                hashCode();
                System.currentTimeMillis();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j16 = this.A;
                if (j16 == 0 || jCurrentTimeMillis - j16 <= 5000 || jCurrentTimeMillis - this.f186234z >= 1000) {
                    r();
                    this.f186234z = jCurrentTimeMillis;
                    return;
                }
                q3 q3Var = this.f186233y;
                boolean zHasMessages = q3Var.hasMessages(1);
                m2.j("MicroMsg.MMPreferenceAdapter", "ignore notifyDataSetChanged(%s %s), had:%s", Long.valueOf(this.f186234z), Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(zHasMessages));
                if (zHasMessages) {
                    return;
                }
                q3Var.sendEmptyMessageDelayed(1, 1000L);
                return;
            }
        }
        r();
    }

    public int o(String str) {
        LinkedList linkedList = this.f186219h;
        if (linkedList == null) {
            return -1;
        }
        return linkedList.indexOf(str);
    }

    public boolean q(String str) {
        return !this.f186218g.contains(str);
    }

    public final void r() {
        HashMap map;
        LinkedList linkedList = this.f186219h;
        linkedList.clear();
        Iterator it = this.f186216e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f186217f;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            if (!this.f186218g.contains(str)) {
                if (map.get(str) == null) {
                    m2.e("MicroMsg.MMPreferenceAdapter", "not found pref by key " + str, null);
                } else {
                    linkedList.add(str);
                }
            }
        }
        if (!linkedList.isEmpty()) {
            ((Preference) map.get(linkedList.get(0))).u();
        }
        HashSet hashSet = new HashSet();
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            Preference preference = (Preference) map.get(linkedList.get(i16));
            if ((preference instanceof PreferenceCategory) && x8.K0(preference.f186190q) && i16 != 0) {
                Preference preference2 = (Preference) map.get(linkedList.get(i16 - 1));
                if (preference2 instanceof PreferenceCategory) {
                    if (x8.K0(preference2.f186190q) && (preference2.z() == null || preference2.z().toString().trim().length() <= 0)) {
                        hashSet.add(k(preference2));
                    } else if (x8.K0(preference.f186190q) && (preference.z() == null || preference.z().toString().trim().length() <= 0)) {
                        hashSet.add(k(preference));
                    }
                }
            }
        }
        linkedList.removeAll(hashSet);
        int[] iArr = new int[linkedList.size()];
        this.f186226r = iArr;
        if (iArr.length <= 0) {
            super.notifyDataSetChanged();
            return;
        }
        int length = iArr.length;
        SharedPreferences sharedPreferences = this.f186222n;
        if (length == 1) {
            int iU = ((Preference) map.get(linkedList.get(0))).u();
            Preference preference3 = (Preference) map.get(linkedList.get(0));
            if (!p(iU)) {
                this.f186226r[0] = 4;
            } else if (preference3 instanceof CheckBoxPreference) {
                int[] iArr2 = this.f186226r;
                int i17 = iArr2[0] | 8;
                iArr2[0] = i17;
                iArr2[0] = i17 | 1;
            } else {
                this.f186226r[0] = 3;
            }
            s((Preference) map.get(linkedList.get(0)), sharedPreferences);
            super.notifyDataSetChanged();
            return;
        }
        for (int i18 = 0; i18 < linkedList.size(); i18++) {
            s((Preference) map.get(linkedList.get(i18)), sharedPreferences);
            Preference preference4 = (Preference) map.get(linkedList.get(i18));
            int iU2 = preference4.u();
            if (p(iU2)) {
                if (preference4 instanceof CheckBoxPreference) {
                    int[] iArr3 = this.f186226r;
                    iArr3[i18] = iArr3[i18] | 8;
                }
                if (i18 == 0) {
                    int[] iArr4 = this.f186226r;
                    int i19 = iArr4[i18] | 1;
                    iArr4[i18] = i19;
                    iArr4[i18] = i19 | 16;
                } else {
                    if (i18 == linkedList.size() - 1) {
                        int[] iArr5 = this.f186226r;
                        iArr5[i18] = iArr5[i18] | 2;
                    }
                    int iU3 = ((Preference) map.get(linkedList.get(i18 - 1))).u();
                    if ((iU3 != R.layout.byv && iU3 != R.layout.b3d && iU3 != R.layout.a2l) || iU3 == R.layout.c11 || iU3 == R.layout.c13) {
                        int[] iArr6 = this.f186226r;
                        iArr6[i18] = iArr6[i18] | 1;
                    }
                }
            } else if (iU2 != R.layout.c0d) {
                int[] iArr7 = this.f186226r;
                int i26 = iArr7[i18] | 4;
                iArr7[i18] = i26;
                if (i18 == 0) {
                    iArr7[i18] = i26 | 16;
                } else {
                    int i27 = i18 - 1;
                    int iU4 = ((Preference) map.get(linkedList.get(i27))).u();
                    if (p(iU4) || iU4 == R.layout.c0d) {
                        int[] iArr8 = this.f186226r;
                        iArr8[i27] = iArr8[i27] | 2;
                    }
                }
            } else if (i18 == 0) {
                int[] iArr9 = this.f186226r;
                int i28 = iArr9[i18] | 4;
                iArr9[i18] = i28;
                iArr9[i18] = i28 | 16;
            } else {
                int i29 = i18 - 1;
                int iU5 = ((Preference) map.get(linkedList.get(i29))).u();
                if (iU5 == R.layout.byv || iU5 == R.layout.c11 || iU5 == R.layout.c13) {
                    int[] iArr10 = this.f186226r;
                    iArr10[i29] = iArr10[i29] | 2;
                }
            }
        }
        super.notifyDataSetChanged();
    }

    public void t() {
        this.f186219h.clear();
        this.f186217f.clear();
        this.f186216e.clear();
        this.f186218g.clear();
        notifyDataSetChanged();
    }

    public void u(AbsListView.OnScrollListener onScrollListener) {
        if (onScrollListener == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f186225q;
        copyOnWriteArrayList.remove(onScrollListener);
        if (copyOnWriteArrayList.size() == 0) {
            this.f186229u.setOnScrollListener(null);
        }
    }

    public boolean v(Preference preference) {
        if (preference == null) {
            return false;
        }
        String strK = k(preference);
        this.f186216e.remove(strK);
        this.f186217f.remove(strK);
        this.f186218g.remove(preference.f186190q);
        notifyDataSetChanged();
        return true;
    }

    public boolean w(String str) {
        return v(h(str));
    }
}
