package q04;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.SnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.ni;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.gk;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.x1;
import oq4.l;
import oy1.e;
import p53.u0;
import r53.i3;
import rg0.j1;
import x90.x;

/* loaded from: classes10.dex */
public class a extends n55.d {

    /* renamed from: t, reason: collision with root package name */
    public static int f332091t = 0;

    /* renamed from: u, reason: collision with root package name */
    public static int f332092u = 1;

    /* renamed from: v, reason: collision with root package name */
    public static int f332093v = 1 + 1;

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f332094w;

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f332095x;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f332096d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f332097e;

    /* renamed from: f, reason: collision with root package name */
    public final LayoutInflater f332098f;

    /* renamed from: g, reason: collision with root package name */
    public int f332099g;

    /* renamed from: h, reason: collision with root package name */
    public int f332100h = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f332101i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f332102j = false;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f332103k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f332104l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f332105m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f332106n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f332107o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f332108p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f332109q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f332110r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public c f332111s = null;

    static {
        a3.j(R.string.jbm);
        new ArrayList();
        f332094w = new int[]{R.string.jbq, R.string.jbo, R.string.jbj, R.string.jba};
        f332095x = new int[]{R.string.jbr, R.string.jbp, R.string.jbk, R.string.jbb};
    }

    public a(Context context) {
        this.f332097e = context;
        this.f332098f = (LayoutInflater) context.getSystemService("layout_inflater");
        SnsMethodCalculate.markStartTimeMs("initWithConfig", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        if (((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_from_chatroom_enable, 1) == 1) {
            f332091t = 0;
            f332092u = 1;
        } else {
            f332091t = -1;
            f332092u = 0;
        }
        f332093v = f332092u + 1;
        m2.j("MicroMsg.Sns.AnimatedExpandableListAdapter", "initWithConfig %s %s %s", Integer.valueOf(f332091t), Integer.valueOf(f332092u), Integer.valueOf(f332093v));
        SnsMethodCalculate.markEndTimeMs("initWithConfig", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
    }

    @Override // n55.d
    public View b(int i16, int i17, boolean z16, View view, ViewGroup viewGroup) {
        b bVar;
        View viewInflate;
        SnsMethodCalculate.markStartTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        if (view == null) {
            int i18 = this.f332099g;
            LayoutInflater layoutInflater = this.f332098f;
            viewInflate = i18 == 1 ? layoutInflater.inflate(R.layout.cs_, (ViewGroup) null) : layoutInflater.inflate(R.layout.cs9, (ViewGroup) null);
            bVar = new b(this);
            bVar.f332113a = (TextView) viewInflate.findViewById(R.id.n9q);
            bVar.f332114b = (TextView) viewInflate.findViewById(R.id.n9p);
            bVar.f332115c = (TextView) viewInflate.findViewById(R.id.n9o);
            bVar.f332116d = (TextView) viewInflate.findViewById(R.id.n9n);
            bVar.f332117e = (ImageView) viewInflate.findViewById(R.id.n9h);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.n9m);
            bVar.f332118f = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: q04.a$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    String str;
                    String str2;
                    Object child;
                    a aVar = this.f332112d;
                    aVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$getRealChildView$0", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/visiblerange/oldversion/OldSnsLabelUIAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", aVar, array);
                    d dVar = (view2.getTag() == null || !(view2.getTag() instanceof d)) ? null : (d) view2.getTag();
                    if (dVar == null) {
                        m2.s("MicroMsg.Sns.AnimatedExpandableListAdapter", "dividerIv tag is null.", null);
                        ie0.a.h(aVar, "com/tencent/mm/plugin/sns/ui/visiblerange/oldversion/OldSnsLabelUIAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        SnsMethodCalculate.markEndTimeMs("lambda$getRealChildView$0", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
                        return;
                    }
                    c cVar = aVar.f332111s;
                    if (cVar != null) {
                        SnsMethodCalculate.markStartTimeMs("onInnerViewClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$1");
                        int i19 = dVar.f332119a;
                        int i26 = dVar.f332120b;
                        int i27 = SnsLabelUI.D;
                        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                        SnsLabelUI snsLabelUI = ((ni) cVar).f160030a;
                        snsLabelUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("gotoEditTag", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                        a aVar2 = snsLabelUI.f157453n;
                        if (aVar2 == null || (child = aVar2.getChild(i19, i26)) == null || !(child instanceof String)) {
                            str = "lambda$getRealChildView$0";
                            str2 = "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter";
                        } else {
                            String str3 = (String) child;
                            String strE = ((kz2.b) lz2.a.a()).e(str3);
                            Intent intent = new Intent();
                            str = "lambda$getRealChildView$0";
                            intent.putExtra("label_id", strE);
                            intent.putExtra("label_name", str3);
                            intent.putExtra("is_show_delete", false);
                            intent.putExtra("key_label_click_source", 3);
                            intent.putExtra("last_page_source_type", 1);
                            str2 = "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter";
                            if (((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                                m2.j("MicroMsg.SnsLabelUI", "startActivity ContactEditLabel ", null);
                                l.n(snsLabelUI.getContext(), "label", ".ui.ContactEditLabel", intent, 4002);
                            } else {
                                m2.j("MicroMsg.SnsLabelUI", "startActivity ContactLabelEditUI ", null);
                                l.n(snsLabelUI.getContext(), "label", ".ui.ContactLabelEditUI", intent, 4002);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("gotoEditTag", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsLabelUI");
                        SnsMethodCalculate.markEndTimeMs("onInnerViewClick", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$1");
                    } else {
                        str = "lambda$getRealChildView$0";
                        str2 = "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter";
                    }
                    ie0.a.h(aVar, "com/tencent/mm/plugin/sns/ui/visiblerange/oldversion/OldSnsLabelUIAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs(str, str2);
                }
            });
            viewInflate.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
            viewInflate = view;
        }
        int i19 = f332092u;
        CharSequence charSequenceI = "";
        Context context = this.f332097e;
        if (i17 == i19) {
            bVar.f332113a.setVisibility(8);
            bVar.f332114b.setVisibility(8);
            bVar.f332117e.setVisibility(8);
            bVar.f332118f.setVisibility(8);
            bVar.f332115c.setVisibility(0);
            bVar.f332116d.setVisibility(0);
            SnsMethodCalculate.markStartTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            SnsMethodCalculate.markEndTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            bVar.f332115c.setText(context.getResources().getString(R.string.jbs));
            if (i16 == 3) {
                if (this.f332106n.size() > 0) {
                    String strC1 = x8.c1(i(this.f332106n), ",");
                    TextView textView = bVar.f332116d;
                    x xVar = (x) n0.c(x.class);
                    float textSize = bVar.f332116d.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(a0.j(context, "\u221a" + strC1, textSize));
                    bVar.f332116d.setVisibility(0);
                    bVar.f332116d.setTextColor(context.getResources().getColor(R.color.a6e));
                } else {
                    bVar.f332116d.setText("");
                    bVar.f332116d.setVisibility(8);
                }
            } else if (i16 == 2) {
                if (this.f332105m.size() > 0) {
                    String strC12 = x8.c1(i(this.f332105m), ",");
                    TextView textView2 = bVar.f332116d;
                    x xVar2 = (x) n0.c(x.class);
                    float textSize2 = bVar.f332116d.getTextSize();
                    ((w90.e) xVar2).getClass();
                    textView2.setText(a0.j(context, "\u221a" + strC12, textSize2));
                    bVar.f332116d.setVisibility(0);
                    bVar.f332116d.setTextColor(context.getResources().getColor(R.color.a6d));
                } else {
                    bVar.f332116d.setText("");
                    bVar.f332116d.setVisibility(8);
                }
            }
        } else if (i17 == f332091t) {
            bVar.f332113a.setVisibility(8);
            bVar.f332117e.setVisibility(8);
            bVar.f332118f.setVisibility(8);
            bVar.f332115c.setVisibility(0);
            bVar.f332114b.setVisibility(8);
            bVar.f332116d.setVisibility(0);
            SnsMethodCalculate.markStartTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            SnsMethodCalculate.markEndTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            bVar.f332115c.setText(context.getResources().getString(R.string.jbw));
            if (i16 == 3) {
                if (this.f332108p.size() > 0) {
                    String strC13 = x8.c1(i(this.f332108p), ",");
                    bVar.f332116d.setText("\u221a" + strC13);
                    bVar.f332116d.setVisibility(0);
                    bVar.f332116d.setTextColor(context.getResources().getColor(R.color.a6e));
                } else {
                    bVar.f332116d.setText("");
                    bVar.f332116d.setVisibility(8);
                }
            } else if (i16 == 2) {
                if (this.f332107o.size() > 0) {
                    String strC14 = x8.c1(i(this.f332107o), ",");
                    bVar.f332116d.setText("\u221a" + strC14);
                    bVar.f332116d.setVisibility(0);
                    bVar.f332116d.setTextColor(context.getResources().getColor(R.color.a6d));
                } else {
                    bVar.f332116d.setText("");
                    bVar.f332116d.setVisibility(8);
                }
            }
        } else {
            int i26 = i17 - f332093v;
            ImageView imageView2 = bVar.f332118f;
            SnsMethodCalculate.markStartTimeMs("initMoreBtnIndicator", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            Object tag = imageView2.getTag();
            if (tag == null || !(tag instanceof d)) {
                d dVar = new d(this);
                dVar.f332119a = i16;
                dVar.f332120b = i26;
                imageView2.setTag(dVar);
            } else {
                d dVar2 = (d) imageView2.getTag();
                dVar2.f332119a = i16;
                dVar2.f332120b = i26;
            }
            SnsMethodCalculate.markEndTimeMs("initMoreBtnIndicator", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            bVar.f332113a.setVisibility(0);
            bVar.f332114b.setVisibility(0);
            bVar.f332117e.setVisibility(0);
            bVar.f332118f.setVisibility(0);
            bVar.f332115c.setVisibility(8);
            bVar.f332116d.setVisibility(8);
            String str = (String) this.f332096d.get(i26);
            TextView textView3 = bVar.f332113a;
            ((w90.e) ((x) n0.c(x.class))).getClass();
            textView3.setText(a0.i(context, str));
            TextView textView4 = bVar.f332114b;
            SnsMethodCalculate.markStartTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            List<String> listJ = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e(str));
            if (listJ == null || listJ.size() == 0) {
                SnsMethodCalculate.markEndTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            } else {
                ArrayList arrayList = new ArrayList(listJ.size());
                for (String str2 : listJ) {
                    u0 u0Var = (u0) n0.c(u0.class);
                    ((o53.a) u0Var).getClass();
                    arrayList.add(x1.c(str2));
                }
                String strC15 = x8.c1(arrayList, ",");
                ((w90.e) ((x) n0.c(x.class))).getClass();
                charSequenceI = a0.i(context, strC15);
                SnsMethodCalculate.markEndTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            }
            textView4.setText(charSequenceI);
            bVar.f332118f.setImageDrawable(gk.e(context, R.raw.sns_label_more_btn, context.getResources().getColor(R.color.BW_50)));
            if (this.f332099g == 1) {
                if (i16 == 2) {
                    if (f(1, str)) {
                        bVar.f332117e.setImageResource(R.raw.sight_list_checkbox_selected);
                    } else {
                        bVar.f332117e.setImageResource(R.raw.sight_list_checkbox_unselected);
                    }
                } else if (i16 == 3) {
                    if (this.f332100h != i16) {
                        bVar.f332117e.setImageResource(R.raw.sight_list_checkbox_unselected_red);
                    } else {
                        bVar.f332117e.setImageResource(R.raw.sight_list_checkbox_selected_red);
                    }
                    if (f(2, str)) {
                        bVar.f332117e.setImageResource(R.raw.sight_list_checkbox_selected_red);
                    } else {
                        bVar.f332117e.setImageResource(R.raw.sight_list_checkbox_unselected_red);
                    }
                }
            } else if (i16 == 2) {
                if (f(1, str)) {
                    bVar.f332117e.setImageResource(R.raw.checkbox_selected);
                } else {
                    bVar.f332117e.setImageResource(R.drawable.f38060oo);
                }
            } else if (i16 == 3) {
                if (f(2, str)) {
                    bVar.f332117e.setImageResource(R.raw.checkbox_selected_red);
                } else {
                    bVar.f332117e.setImageResource(R.drawable.f38060oo);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return viewInflate;
    }

    @Override // n55.d
    public int c(int i16) {
        SnsMethodCalculate.markStartTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        if (i16 <= 1 || this.f332096d == null) {
            SnsMethodCalculate.markEndTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            return 0;
        }
        SnsMethodCalculate.markStartTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        int size = this.f332096d.size() + f332093v;
        SnsMethodCalculate.markEndTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return size;
    }

    public void d(String str) {
        SnsMethodCalculate.markStartTimeMs("addNewTopFive", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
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
        SnsMethodCalculate.markEndTimeMs("addNewTopFive", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
    }

    public final List e() {
        SnsMethodCalculate.markStartTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        j1.i();
        String str = (String) j1.u().d().l(335875, null);
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            return null;
        }
        ArrayList arrayListP1 = x8.P1(str.split(","));
        SnsMethodCalculate.markEndTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return arrayListP1;
    }

    public final boolean f(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        if (i16 == 1) {
            boolean zG = g(this.f332103k, str);
            SnsMethodCalculate.markEndTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            return zG;
        }
        boolean zG2 = g(this.f332104l, str);
        SnsMethodCalculate.markEndTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return zG2;
    }

    public final boolean g(List list, String str) {
        SnsMethodCalculate.markStartTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                SnsMethodCalculate.markEndTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getChild", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        Object obj = this.f332096d.get(i17);
        SnsMethodCalculate.markEndTimeMs("getChild", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return obj;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getChildId", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getChildId", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return 0L;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i16) {
        SnsMethodCalculate.markStartTimeMs("getGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroup", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        SnsMethodCalculate.markStartTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return 4;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getGroupId", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroupId", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return 0L;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i16, boolean z16, View view, ViewGroup viewGroup) {
        View viewInflate;
        b bVar;
        SnsMethodCalculate.markStartTimeMs("getGroupView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        if (view == null || !(view.getTag() instanceof b)) {
            int i17 = this.f332099g;
            LayoutInflater layoutInflater = this.f332098f;
            viewInflate = i17 == 1 ? layoutInflater.inflate(R.layout.csc, (ViewGroup) null) : layoutInflater.inflate(R.layout.csb, (ViewGroup) null);
            bVar = new b(this);
            bVar.f332113a = (TextView) viewInflate.findViewById(R.id.n9q);
            bVar.f332117e = (ImageView) viewInflate.findViewById(R.id.n9h);
            bVar.f332114b = (TextView) viewInflate.findViewById(R.id.n9p);
            viewInflate.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
            viewInflate = view;
        }
        SnsMethodCalculate.markStartTimeMs("dealWithGroupView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        bVar.f332113a.setText(f332094w[i16]);
        bVar.f332114b.setText(f332095x[i16]);
        bVar.f332114b.setTextColor(a3.a(R.color.FG_1));
        m2.j("MicroMsg.Sns.AnimatedExpandableListAdapter", "dealWithGroupView: groupPosition:%d, mGroupSelect:%d", Integer.valueOf(i16), Integer.valueOf(this.f332100h));
        Context context = this.f332097e;
        if (i16 == 0 || i16 == 1) {
            if (this.f332100h != i16) {
                bVar.f332117e.setImageResource(R.raw.radio_off);
            } else {
                bVar.f332117e.setImageResource(R.raw.radio_on);
                bVar.f332117e.setContentDescription(context.getString(R.string.igy));
            }
        } else if (i16 != 2) {
            if (i16 == 3) {
                if (this.f332099g == 1) {
                    if (this.f332100h != i16) {
                        bVar.f332117e.setImageResource(R.raw.radio_off);
                    } else {
                        bVar.f332117e.setImageResource(R.raw.round_selector_checked_orange);
                        bVar.f332117e.setContentDescription(context.getString(R.string.igy));
                    }
                } else if (this.f332100h != i16) {
                    bVar.f332117e.setImageResource(R.raw.radio_off);
                } else {
                    bVar.f332117e.setImageResource(R.raw.radio_on_red);
                    bVar.f332117e.setContentDescription(context.getString(R.string.igy));
                }
            }
        } else if (this.f332100h != i16) {
            bVar.f332117e.setImageResource(R.raw.radio_off);
        } else {
            bVar.f332117e.setImageResource(R.raw.radio_on);
            bVar.f332117e.setContentDescription(context.getString(R.string.igy));
        }
        SnsMethodCalculate.markEndTimeMs("dealWithGroupView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        if (this.f332102j && i16 == 1) {
            View view2 = new View(context);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/visiblerange/oldversion/OldSnsLabelUIAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/visiblerange/oldversion/OldSnsLabelUIAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("getGroupView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            return view2;
        }
        if (!this.f332101i || (i16 != 1 && i16 != 2)) {
            SnsMethodCalculate.markEndTimeMs("getGroupView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            return viewInflate;
        }
        View view3 = new View(context);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/visiblerange/oldversion/OldSnsLabelUIAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/visiblerange/oldversion/OldSnsLabelUIAdapter", "getGroupView", "(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("getGroupView", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return view3;
    }

    public void h(ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("setmLabelNames", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        List listE = e();
        ArrayList arrayList2 = new ArrayList();
        if (listE == null || arrayList == null) {
            this.f332096d = arrayList;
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
            this.f332096d = arrayList;
        }
        SnsMethodCalculate.markEndTimeMs("setmLabelNames", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        SnsMethodCalculate.markStartTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return false;
    }

    public final List i(List list) {
        SnsMethodCalculate.markStartTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        LinkedList linkedList = new LinkedList();
        j1.i();
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
            return linkedList;
        }
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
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
        SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return linkedList;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("isChildSelectable", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("isChildSelectable", "com.tencent.mm.plugin.sns.ui.visiblerange.oldversion.OldSnsLabelUIAdapter");
        return true;
    }
}
