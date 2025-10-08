package kf5;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.Preference;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import com.tencent.weui.base.preference.CheckBoxPreference;
import com.tencent.weui.base.preference.PreferenceCategory;
import com.tencent.weui.base.preference.PreferenceSmallCategory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g extends BaseAdapter implements b {

    /* renamed from: d, reason: collision with root package name */
    public final h f289130d;

    /* renamed from: n, reason: collision with root package name */
    public final SharedPreferences f289137n;

    /* renamed from: o, reason: collision with root package name */
    public final Context f289138o;

    /* renamed from: s, reason: collision with root package name */
    public Preference.OnPreferenceChangeListener f289142s;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f289131e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f289132f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f289133g = new HashSet();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f289134h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f289135i = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f289136m = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public int[] f289139p = new int[0];

    /* renamed from: q, reason: collision with root package name */
    public boolean f289140q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f289141r = false;

    public g(Context context, SharedPreferences sharedPreferences) {
        this.f289130d = new h(context);
        this.f289138o = context;
        this.f289137n = sharedPreferences;
    }

    public static String d(Preference preference) {
        return preference.getClass().getName() + "L" + preference.getLayoutResource() + ExifInterface.LONGITUDE_WEST + preference.getWidgetLayoutResource();
    }

    public static boolean f(int i16) {
        return i16 == R.layout.byv || i16 == R.layout.f45316c11 || i16 == R.layout.f45318c13;
    }

    public static void g(Preference preference, SharedPreferences sharedPreferences) {
        if (preference instanceof CheckBoxPreference) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
            if (checkBoxPreference.isPersistent()) {
                checkBoxPreference.f204089d = sharedPreferences.getBoolean(preference.getKey(), ((CheckBoxPreference) preference).h());
            }
        }
    }

    public final void a(Preference preference, int i16) {
        String key;
        if (preference.getKey() == null || preference.getKey().length() <= 0) {
            key = "_anonymous_pref@" + preference.hashCode();
        } else {
            key = preference.getKey();
        }
        this.f289132f.put(key, preference);
        LinkedList linkedList = this.f289131e;
        if (i16 == -1) {
            i16 = linkedList.size();
        }
        linkedList.add(i16, key);
        HashMap map = this.f289135i;
        if (!map.containsKey(d(preference)) && !this.f289141r) {
            map.put(d(preference), Integer.valueOf(map.size()));
        }
        if (preference.getDependency() != null) {
            this.f289136m.put(preference.getDependency() + "|" + preference.getKey(), preference.getKey());
        }
    }

    public Preference c(String str) {
        return (Preference) this.f289132f.get(str);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f289134h.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f289132f.get(this.f289134h.get(i16));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        LinkedList linkedList = this.f289134h;
        if (i16 > linkedList.size()) {
            return -1;
        }
        Integer num = (Integer) this.f289135i.get(d((Preference) this.f289132f.get(linkedList.get(i16))));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        int i17;
        LinkedList linkedList = this.f289134h;
        if (i16 > linkedList.size()) {
            return view;
        }
        Preference preference = (Preference) this.f289132f.get(linkedList.get(i16));
        if (preference instanceof CheckBoxPreference) {
            preference.setOnPreferenceChangeListener(this.f289142s);
        }
        View view2 = preference.getView(!this.f289135i.containsKey(d(preference)) ? null : view, viewGroup);
        int i18 = this.f289139p[i16];
        View viewFindViewById = view2.findViewById(R.id.cgi);
        int i19 = 0;
        if (viewFindViewById == null) {
            kk.a("MicroMsg.WeUIPreferenceAdapter", "find content view error", new Object[0]);
            return view2;
        }
        View viewFindViewById2 = view2.findViewById(android.R.id.widget_frame);
        if ((i18 & 4) == 0) {
            int paddingLeft = viewFindViewById.getPaddingLeft();
            int paddingRight = viewFindViewById.getPaddingRight();
            int paddingTop = viewFindViewById.getPaddingTop();
            int paddingBottom = viewFindViewById.getPaddingBottom();
            int paddingLeft2 = view2.getPaddingLeft();
            int paddingRight2 = view2.getPaddingRight();
            int paddingTop2 = view2.getPaddingTop();
            int paddingBottom2 = view2.getPaddingBottom();
            if ((i18 & 8) != 0) {
                i19 = (i16 == linkedList.size() + (-1) || (i16 == linkedList.size() + (-2) && (getItem(linkedList.size() + (-1)) instanceof PreferenceCategory)) || (i18 & 2) != 0) ? R.drawable.f38748ap3 : R.drawable.bfj;
                i17 = R.color.aaw;
            } else if ((i18 & 16) == 0 && (i18 & 2) != 0) {
                i17 = R.drawable.azm;
            } else {
                i17 = R.drawable.azm;
                i19 = R.drawable.bfj;
            }
            viewFindViewById.setBackgroundResource(i19);
            viewFindViewById.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(i19);
            }
            view2.setBackgroundResource(i17);
            view2.setPadding(paddingLeft2, paddingTop2, paddingRight2, paddingBottom2);
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        if (!this.f289141r) {
            this.f289141r = true;
        }
        return Math.max(1, this.f289135i.size());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        HashMap map;
        int i16;
        LinkedList linkedList = this.f289134h;
        linkedList.clear();
        Iterator it = this.f289131e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f289132f;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            if (!this.f289133g.contains(str)) {
                if (map.get(str) == null) {
                    kk.b("MicroMsg.WeUIPreferenceAdapter", "not found pref by key " + str, new Object[0]);
                } else {
                    linkedList.add(str);
                }
            }
        }
        if (!linkedList.isEmpty() && f(((Preference) map.get(linkedList.get(0))).getLayoutResource())) {
            a(new PreferenceSmallCategory(this.f289138o, null), 0);
        }
        HashSet hashSet = new HashSet();
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            if (i17 != 0) {
            }
        }
        linkedList.removeAll(hashSet);
        int[] iArr = new int[linkedList.size()];
        this.f289139p = iArr;
        if (iArr.length <= 0) {
            return;
        }
        int length = iArr.length;
        SharedPreferences sharedPreferences = this.f289137n;
        if (length == 1) {
            int layoutResource = ((Preference) map.get(linkedList.get(0))).getLayoutResource();
            Preference preference = (Preference) map.get(linkedList.get(0));
            if (!f(layoutResource)) {
                this.f289139p[0] = 4;
            } else if (preference instanceof CheckBoxPreference) {
                int[] iArr2 = this.f289139p;
                iArr2[0] = iArr2[0] | 8;
            } else {
                this.f289139p[0] = 3;
            }
            g((Preference) map.get(linkedList.get(0)), sharedPreferences);
            super.notifyDataSetChanged();
            return;
        }
        for (i16 = 0; i16 < linkedList.size(); i16++) {
            g((Preference) map.get(linkedList.get(i16)), sharedPreferences);
            Preference preference2 = (Preference) map.get(linkedList.get(i16));
            int layoutResource2 = preference2.getLayoutResource();
            if (f(layoutResource2)) {
                if (preference2 instanceof CheckBoxPreference) {
                    int[] iArr3 = this.f289139p;
                    iArr3[i16] = iArr3[i16] | 8;
                } else if (i16 == 0) {
                    int[] iArr4 = this.f289139p;
                    iArr4[i16] = iArr4[i16] | 1;
                } else {
                    if (i16 == linkedList.size() - 1) {
                        int[] iArr5 = this.f289139p;
                        iArr5[i16] = iArr5[i16] | 2;
                    }
                    int layoutResource3 = ((Preference) map.get(linkedList.get(i16 - 1))).getLayoutResource();
                    if (layoutResource3 != R.layout.byv || layoutResource3 == R.layout.f45316c11 || layoutResource3 == R.layout.f45318c13) {
                        int[] iArr6 = this.f289139p;
                        iArr6[i16] = iArr6[i16] | 1;
                    }
                }
            } else if (layoutResource2 != R.layout.c0d) {
                int[] iArr7 = this.f289139p;
                iArr7[i16] = iArr7[i16] | 4;
                if (i16 != 0) {
                    int i18 = i16 - 1;
                    int layoutResource4 = ((Preference) map.get(linkedList.get(i18))).getLayoutResource();
                    if (f(layoutResource4) || layoutResource4 == R.layout.c0d) {
                        int[] iArr8 = this.f289139p;
                        iArr8[i18] = iArr8[i18] | 2;
                    }
                }
            } else if (i16 == 0) {
                int[] iArr9 = this.f289139p;
                iArr9[i16] = iArr9[i16] | 4;
            } else {
                int[] iArr10 = this.f289139p;
                iArr10[i16] = iArr10[i16] | 16;
                int i19 = i16 - 1;
                int layoutResource5 = ((Preference) map.get(linkedList.get(i19))).getLayoutResource();
                if (layoutResource5 == R.layout.byv || layoutResource5 == R.layout.f45316c11 || layoutResource5 == R.layout.f45318c13) {
                    int[] iArr11 = this.f289139p;
                    iArr11[i19] = iArr11[i19] | 2;
                }
            }
        }
        super.notifyDataSetChanged();
    }
}
