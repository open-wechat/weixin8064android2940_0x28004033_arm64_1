package g04;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.x1;
import p53.u0;
import r53.i3;
import rg0.j1;
import x90.x;

/* loaded from: classes10.dex */
public class r extends n55.d {

    /* renamed from: k, reason: collision with root package name */
    public List f234746k;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f234747l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f234748m;

    /* renamed from: n, reason: collision with root package name */
    public final LayoutInflater f234749n;

    /* renamed from: o, reason: collision with root package name */
    public int f234750o;

    /* renamed from: d, reason: collision with root package name */
    public int f234739d = 4;

    /* renamed from: e, reason: collision with root package name */
    public int f234740e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f234741f = 1;

    /* renamed from: g, reason: collision with root package name */
    public int f234742g = 2;

    /* renamed from: h, reason: collision with root package name */
    public int f234743h = 3;

    /* renamed from: i, reason: collision with root package name */
    public int[] f234744i = {R.string.jbq, R.string.jbo, R.string.jbj, R.string.jba};

    /* renamed from: j, reason: collision with root package name */
    public int[] f234745j = {R.string.jbr, R.string.jbp, R.string.jbk, R.string.jbb};

    /* renamed from: p, reason: collision with root package name */
    public int f234751p = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f234752q = false;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f234753r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f234754s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f234755t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f234756u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public p f234757v = null;

    public r(Context context) {
        this.f234748m = context;
        this.f234749n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // n55.d
    public View b(int i16, int i17, boolean z16, View view, ViewGroup viewGroup) {
        o oVar;
        View viewInflate;
        SnsMethodCalculate.markStartTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if (view == null) {
            int i18 = this.f234750o;
            LayoutInflater layoutInflater = this.f234749n;
            viewInflate = i18 == 1 ? layoutInflater.inflate(R.layout.cs_, (ViewGroup) null) : layoutInflater.inflate(R.layout.cs9, (ViewGroup) null);
            oVar = new o(this, null);
            oVar.f234731a = (TextView) viewInflate.findViewById(R.id.n9q);
            oVar.f234732b = (TextView) viewInflate.findViewById(R.id.n9p);
            oVar.f234733c = (TextView) viewInflate.findViewById(R.id.n9o);
            oVar.f234734d = (TextView) viewInflate.findViewById(R.id.n9n);
            oVar.f234735e = (ImageView) viewInflate.findViewById(R.id.n9h);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.n9m);
            oVar.f234736f = imageView;
            imageView.setOnClickListener(new n(this));
            viewInflate.setTag(oVar);
        } else {
            oVar = (o) view.getTag();
            viewInflate = view;
        }
        ImageView imageView2 = oVar.f234736f;
        SnsMethodCalculate.markStartTimeMs("initMoreBtnIndicator", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        Object tag = imageView2.getTag();
        if (tag == null || !(tag instanceof q)) {
            q qVar = new q(this);
            qVar.f234737a = i16;
            qVar.f234738b = i17;
            imageView2.setTag(qVar);
        } else {
            q qVar2 = (q) imageView2.getTag();
            qVar2.f234737a = i16;
            qVar2.f234738b = i17;
        }
        SnsMethodCalculate.markEndTimeMs("initMoreBtnIndicator", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        int size = this.f234747l.size();
        CharSequence charSequenceI = "";
        Context context = this.f234748m;
        if (i17 == size) {
            oVar.f234731a.setVisibility(8);
            oVar.f234732b.setVisibility(8);
            oVar.f234735e.setVisibility(8);
            oVar.f234736f.setVisibility(8);
            oVar.f234733c.setVisibility(0);
            oVar.f234734d.setVisibility(0);
            if (i16 == this.f234743h) {
                if (this.f234756u.size() > 0) {
                    String strC1 = x8.c1(i(this.f234756u), ",");
                    oVar.f234734d.setText("\u221a" + strC1);
                    oVar.f234734d.setVisibility(0);
                    oVar.f234734d.setTextColor(context.getResources().getColor(R.color.a6e));
                } else {
                    oVar.f234734d.setText("");
                    oVar.f234734d.setVisibility(8);
                }
            } else if (i16 == this.f234742g) {
                if (this.f234755t.size() > 0) {
                    String strC12 = x8.c1(i(this.f234755t), ",");
                    oVar.f234734d.setText("\u221a" + strC12);
                    oVar.f234734d.setVisibility(0);
                    oVar.f234734d.setTextColor(context.getResources().getColor(R.color.a6d));
                } else {
                    oVar.f234734d.setText("");
                    oVar.f234734d.setVisibility(8);
                }
            }
        } else {
            oVar.f234731a.setVisibility(0);
            oVar.f234732b.setVisibility(0);
            oVar.f234735e.setVisibility(0);
            oVar.f234736f.setVisibility(4);
            oVar.f234733c.setVisibility(8);
            oVar.f234734d.setVisibility(8);
            String str = (String) this.f234747l.get(i17);
            TextView textView = oVar.f234731a;
            ((w90.e) ((x) n0.c(x.class))).getClass();
            textView.setText(a0.i(context, str));
            TextView textView2 = oVar.f234732b;
            SnsMethodCalculate.markStartTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            List<String> listJ = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e(str));
            if (listJ == null || listJ.size() == 0) {
                SnsMethodCalculate.markEndTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            } else {
                ArrayList arrayList = new ArrayList(listJ.size());
                for (String str2 : listJ) {
                    u0 u0Var = (u0) n0.c(u0.class);
                    ((o53.a) u0Var).getClass();
                    arrayList.add(x1.c(str2));
                }
                String strC13 = x8.c1(arrayList, ",");
                ((w90.e) ((x) n0.c(x.class))).getClass();
                charSequenceI = a0.i(context, strC13);
                SnsMethodCalculate.markEndTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            }
            textView2.setText(charSequenceI);
            oVar.f234736f.setImageResource(R.raw.sns_label_more_btn);
            if (this.f234750o == 1) {
                if (i16 == this.f234742g) {
                    if (f(1, str)) {
                        oVar.f234735e.setImageResource(R.raw.sight_list_checkbox_selected);
                    } else {
                        oVar.f234735e.setImageResource(R.raw.sight_list_checkbox_unselected);
                    }
                } else if (i16 == this.f234743h) {
                    if (this.f234751p != i16) {
                        oVar.f234735e.setImageResource(R.raw.sight_list_checkbox_unselected_red);
                    } else {
                        oVar.f234735e.setImageResource(R.raw.sight_list_checkbox_selected_red);
                    }
                    if (f(2, str)) {
                        oVar.f234735e.setImageResource(R.raw.sight_list_checkbox_selected_red);
                    } else {
                        oVar.f234735e.setImageResource(R.raw.sight_list_checkbox_unselected_red);
                    }
                }
            } else if (i16 == this.f234742g) {
                if (f(1, str)) {
                    oVar.f234735e.setImageResource(R.raw.checkbox_selected);
                } else {
                    oVar.f234735e.setImageResource(R.drawable.f38060oo);
                }
            } else if (i16 == this.f234743h) {
                if (f(2, str)) {
                    oVar.f234735e.setImageResource(R.raw.checkbox_selected_red);
                } else {
                    oVar.f234735e.setImageResource(R.drawable.f38060oo);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return viewInflate;
    }

    @Override // n55.d
    public int c(int i16) {
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if ((!"visible".equals(this.f234746k.get(i16)) && !"invisible".equals(this.f234746k.get(i16))) || (arrayList = this.f234747l) == null) {
            SnsMethodCalculate.markEndTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            return 0;
        }
        int size = arrayList.size() + 1;
        SnsMethodCalculate.markEndTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return size;
    }

    public void d(String str) {
        SnsMethodCalculate.markStartTimeMs("addNewTopFive", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if (e() != null) {
            ArrayList arrayList = new ArrayList(e());
            if (!g(arrayList, str)) {
                if (arrayList.size() == 5) {
                    arrayList.remove(4);
                    arrayList.add(0, str);
                } else {
                    arrayList.add(0, str);
                }
                String strC1 = x8.c1(arrayList, ",");
                j1.i();
                j1.u().d().w(335875, strC1);
            }
        } else {
            j1.i();
            j1.u().d().w(335875, str);
        }
        SnsMethodCalculate.markEndTimeMs("addNewTopFive", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
    }

    public final List e() {
        SnsMethodCalculate.markStartTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        j1.i();
        String str = (String) j1.u().d().l(335875, null);
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            return null;
        }
        ArrayList arrayListP1 = x8.P1(str.split(","));
        SnsMethodCalculate.markEndTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return arrayListP1;
    }

    public final boolean f(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if (i16 == 1) {
            boolean zG = g(this.f234753r, str);
            SnsMethodCalculate.markEndTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            return zG;
        }
        boolean zG2 = g(this.f234754s, str);
        SnsMethodCalculate.markEndTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return zG2;
    }

    public final boolean g(List list, String str) {
        SnsMethodCalculate.markStartTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                SnsMethodCalculate.markEndTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getChild", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        Object obj = this.f234747l.get(i17);
        SnsMethodCalculate.markEndTimeMs("getChild", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return obj;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getChildId", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getChildId", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return 0L;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i16) {
        SnsMethodCalculate.markStartTimeMs("getGroup", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroup", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        SnsMethodCalculate.markStartTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        int i16 = this.f234739d;
        SnsMethodCalculate.markEndTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return i16;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getGroupId", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroupId", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return 0L;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i16, boolean z16, View view, ViewGroup viewGroup) {
        View viewInflate;
        o oVar;
        SnsMethodCalculate.markStartTimeMs("getGroupView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if (view == null || !(view.getTag() instanceof o)) {
            int i17 = this.f234750o;
            LayoutInflater layoutInflater = this.f234749n;
            viewInflate = i17 == 1 ? layoutInflater.inflate(R.layout.csc, (ViewGroup) null) : layoutInflater.inflate(R.layout.csb, (ViewGroup) null);
            oVar = new o(this, null);
            oVar.f234731a = (TextView) viewInflate.findViewById(R.id.n9q);
            oVar.f234735e = (ImageView) viewInflate.findViewById(R.id.n9h);
            oVar.f234732b = (TextView) viewInflate.findViewById(R.id.n9p);
            viewInflate.setTag(oVar);
        } else {
            oVar = (o) view.getTag();
            viewInflate = view;
        }
        SnsMethodCalculate.markStartTimeMs("dealWithGroupView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        oVar.f234731a.setText(this.f234744i[i16]);
        oVar.f234732b.setText(this.f234745j[i16]);
        int i18 = this.f234741f;
        Context context = this.f234748m;
        if (i16 == i18 || i16 == this.f234740e) {
            if (this.f234751p != i16) {
                oVar.f234735e.setImageResource(R.raw.radio_off);
            } else {
                oVar.f234735e.setImageResource(R.raw.radio_on);
                oVar.f234735e.setContentDescription(context.getString(R.string.igy));
            }
        } else if (i16 == this.f234742g) {
            if (this.f234751p != i16) {
                oVar.f234735e.setImageResource(R.raw.radio_off);
            } else {
                oVar.f234735e.setImageResource(R.raw.radio_on);
                oVar.f234735e.setContentDescription(context.getString(R.string.igy));
            }
        } else if (i16 == this.f234743h) {
            if (this.f234750o == 1) {
                if (this.f234751p != i16) {
                    oVar.f234735e.setImageResource(R.raw.radio_off);
                } else {
                    oVar.f234735e.setImageResource(R.raw.round_selector_checked_orange);
                    oVar.f234735e.setContentDescription(context.getString(R.string.igy));
                }
            } else if (this.f234751p != i16) {
                oVar.f234735e.setImageResource(R.raw.radio_off);
            } else {
                oVar.f234735e.setImageResource(R.raw.radio_on_red);
                oVar.f234735e.setContentDescription(context.getString(R.string.igy));
            }
        }
        SnsMethodCalculate.markEndTimeMs("dealWithGroupView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        if (!this.f234752q || i16 != this.f234741f) {
            SnsMethodCalculate.markEndTimeMs("getGroupView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            return viewInflate;
        }
        View view2 = new View(context);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/jsapi/JsapiSnsLabelUIAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/jsapi/JsapiSnsLabelUIAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("getGroupView", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return view2;
    }

    public void h(ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("setmLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        List listE = e();
        ArrayList arrayList2 = new ArrayList();
        if (listE == null || arrayList == null) {
            this.f234747l = arrayList;
        } else {
            Iterator it = ((ArrayList) listE).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (g(arrayList, str)) {
                    arrayList.remove(str);
                    arrayList2.add(str);
                }
            }
            arrayList.addAll(0, arrayList2);
            String strC1 = x8.c1(arrayList2, ",");
            j1.i();
            j1.u().d().w(335875, strC1);
            this.f234747l = arrayList;
        }
        SnsMethodCalculate.markEndTimeMs("setmLabelNames", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        SnsMethodCalculate.markStartTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return false;
    }

    public final List i(List list) {
        SnsMethodCalculate.markStartTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        LinkedList linkedList = new LinkedList();
        j1.i();
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            return linkedList;
        }
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
            return linkedList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strL2 = (String) it.next();
            j1.i();
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strL2, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                strL2 = d3VarN.l2();
            }
            linkedList.add(strL2);
        }
        SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return linkedList;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("isChildSelectable", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("isChildSelectable", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUIAdapter");
        return true;
    }
}
