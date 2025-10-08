package ko1;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailOldUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class w2 extends BaseAdapter implements com.tencent.mm.ui.gridviewheaders.t {

    /* renamed from: t */
    public static int f292508t;

    /* renamed from: u */
    public static final String[] f292509u = {"application/msword", "application/pdf", "application/vnd.ms-excel", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"};

    /* renamed from: v */
    public static final int[] f292510v = {R.color.if_res_0x7f06043f, R.color.ig, R.color.ij, R.color.ih, R.color.ih, R.color.ij, R.color.if_res_0x7f06043f};

    /* renamed from: e */
    public final CleanChattingDetailOldUI f292512e;

    /* renamed from: g */
    public final String f292514g;

    /* renamed from: h */
    public final int[] f292515h;

    /* renamed from: i */
    public final long f292516i;

    /* renamed from: m */
    public final long f292517m;

    /* renamed from: n */
    public boolean f292518n;

    /* renamed from: o */
    public boolean f292519o = false;

    /* renamed from: p */
    public final com.tencent.mm.ui.gridviewheaders.m f292520p = new w2$$a(this);

    /* renamed from: q */
    public final AdapterView.OnItemClickListener f292521q = new x2(this);

    /* renamed from: r */
    public final com.tencent.mm.sdk.platformtools.q3 f292522r = new y2(this);

    /* renamed from: s */
    public final AbsListView.OnScrollListener f292523s = new z2(this);

    /* renamed from: d */
    public final HashSet f292511d = new HashSet();

    /* renamed from: f */
    public final ArrayList f292513f = new ArrayList();

    public w2(CleanChattingDetailOldUI cleanChattingDetailOldUI, String str, int[] iArr, long j16, long j17) {
        this.f292512e = cleanChattingDetailOldUI;
        this.f292514g = str;
        this.f292515h = iArr;
        this.f292516i = j16;
        this.f292517m = j17;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public jo1.l getItem(int i16) {
        return (jo1.l) this.f292513f.get(i16);
    }

    public final void c() {
        HashSet hashSet = this.f292511d;
        int size = hashSet.size();
        CleanChattingDetailOldUI cleanChattingDetailOldUI = this.f292512e;
        cleanChattingDetailOldUI.getClass();
        cleanChattingDetailOldUI.f90333h.setEnabled(size > 0);
        boolean zIsEmpty = hashSet.isEmpty();
        ArrayList arrayList = this.f292513f;
        cleanChattingDetailOldUI.f90331f.setText(!zIsEmpty && hashSet.size() == arrayList.size() ? R.string.aq8 : R.string.hu);
        Iterator it = hashSet.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            j16 += ((jo1.l) arrayList.get(((Integer) it.next()).intValue())).f281570a;
        }
        if (j16 > 0) {
            cleanChattingDetailOldUI.f90332g.setText(cleanChattingDetailOldUI.getString(R.string.bom, ho1.l0.b(j16)));
        } else {
            cleanChattingDetailOldUI.f90332g.setText("");
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f292513f.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(final int i16, View view, ViewGroup viewGroup) {
        c3 c3Var;
        View viewInflate;
        System.currentTimeMillis();
        CleanChattingDetailOldUI cleanChattingDetailOldUI = this.f292512e;
        if (view == null) {
            viewInflate = cleanChattingDetailOldUI.getLayoutInflater().inflate(R.layout.j8, viewGroup, false);
            c3Var = new c3();
            c3Var.f291869a = (MMImageView) viewInflate.findViewById(R.id.chd);
            c3Var.f291872d = (CheckBox) viewInflate.findViewById(R.id.mie);
            c3Var.f291873e = viewInflate.findViewById(R.id.mig);
            c3Var.f291874f = viewInflate.findViewById(R.id.mkj);
            c3Var.f291875g = viewInflate.findViewById(R.id.lp1);
            c3Var.f291870b = viewInflate.findViewById(R.id.oro);
            c3Var.f291871c = (TextView) viewInflate.findViewById(R.id.ors);
            c3Var.f291876h = (TextView) viewInflate.findViewById(R.id.oru);
            c3Var.f291877i = (TextView) viewInflate.findViewById(R.id.k3s);
            c3Var.f291878j = (TextView) viewInflate.findViewById(R.id.rw);
            viewInflate.setTag(c3Var);
        } else {
            c3Var = (c3) view.getTag();
            viewInflate = view;
        }
        jo1.l item = getItem(i16);
        boolean z16 = (c3Var.f291869a.getTag() == null || String.valueOf(c3Var.f291869a.getTag()).equals(item.f281573d)) ? false : true;
        c3Var.f291869a.setTag(item.f281573d);
        vu0.a.b().a(null, c3Var.f291869a);
        c3Var.f291873e.setOnClickListener(new View.OnClickListener() { // from class: ko1.w2$$c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                w2 w2Var = this.f292526d;
                w2Var.getClass();
                ArrayList arrayList = new ArrayList();
                int i17 = i16;
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", w2Var, array);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingDetailAdapter", "select position=%d", Integer.valueOf(i17));
                HashSet hashSet = w2Var.f292511d;
                if (!hashSet.remove(Integer.valueOf(i17))) {
                    hashSet.add(Integer.valueOf(i17));
                }
                w2Var.c();
                w2Var.notifyDataSetChanged();
                ie0.a.h(w2Var, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (this.f292511d.contains(Integer.valueOf(i16))) {
            c3Var.f291872d.setChecked(true);
            View view2 = c3Var.f291874f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            c3Var.f291872d.setChecked(false);
            View view3 = c3Var.f291874f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c3Var.f291869a.setVisibility(0);
        c3Var.f291878j.setVisibility(8);
        if (item.f281571b == 3) {
            View view4 = c3Var.f291870b;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = c3Var.f291871c;
            int i17 = item.f281580k;
            textView.setText(i17 >= 0 ? x8.u(i17) : "");
        } else {
            View view5 = c3Var.f291870b;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i18 = item.f281571b;
        if (i18 == 4) {
            c3Var.f291876h.setText(R.string.b82);
            c3Var.f291876h.setVisibility(0);
            String str = item.f281573d;
            if (str != null) {
                TextView textView2 = c3Var.f291877i;
                String str2 = item.f281578i;
                if (str2 == null) {
                    z7 z7VarA = z7.a(str);
                    String str3 = z7VarA.f199965f;
                    if (str3 != null) {
                        String strK = e8.k(str3, false, false);
                        if (!str3.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    String strSubstring = z7VarA.f199965f;
                    int iLastIndexOf = strSubstring.lastIndexOf("/");
                    if (iLastIndexOf >= 0) {
                        strSubstring = strSubstring.substring(iLastIndexOf + 1);
                    }
                    str2 = strSubstring;
                }
                textView2.setText(str2);
                c3Var.f291877i.setVisibility(0);
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(w6.o(item.f281573d));
                int iBinarySearch = mimeTypeFromExtension == null ? -1 : Arrays.binarySearch(f292509u, mimeTypeFromExtension);
                c3Var.f291869a.setImageDrawable(new ColorDrawable(cleanChattingDetailOldUI.getResources().getColor(iBinarySearch >= 0 ? f292510v[iBinarySearch] : R.color.ii)));
            }
            View view6 = c3Var.f291875g;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (i18 == 5 || i18 == 6) {
            c3Var.f291876h.setText(i18 == 5 ? R.string.b84 : R.string.b83);
            TextView textView3 = c3Var.f291877i;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = c3Var.f291877i.getContext();
            String str4 = item.f281578i;
            float textSize = c3Var.f291877i.getTextSize();
            ((w90.e) xVar).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str4, textSize));
            c3Var.f291876h.setVisibility(0);
            c3Var.f291877i.setVisibility(0);
            View view7 = c3Var.f291875g;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wu0.f fVar = new wu0.f();
            fVar.f417288i = 1;
            fVar.f417283d = false;
            int i19 = f292508t;
            fVar.f417290k = i19;
            fVar.f417289j = i19;
            fVar.f417285f = item.f281573d;
            if (c3Var.f291869a.getDrawable() == null || z16) {
                fVar.f417298s = false;
                vu0.a.b().h(item.f281573d, c3Var.f291869a, fVar.a());
            }
        } else {
            if (f292508t == 0) {
                f292508t = viewInflate.getMeasuredWidth();
            }
            wu0.f fVar2 = new wu0.f();
            fVar2.f417288i = 1;
            fVar2.f417283d = false;
            int i26 = f292508t;
            fVar2.f417290k = i26;
            fVar2.f417289j = i26;
            if (item.f281571b == 1) {
                fVar2.f417285f = item.f281573d;
                wu0.g gVarA = fVar2.a();
                if (c3Var.f291869a.getDrawable() == null || z16) {
                    fVar2.f417298s = false;
                    vu0.a.b().h(item.f281573d, c3Var.f291869a, gVarA);
                }
            } else if (item.f281577h == 486539313) {
                fVar2.f417285f = au.a.b(item.f281572c);
                fVar2.f417288i = 5;
                vu0.a.b().h(item.f281572c, c3Var.f291869a, fVar2.a());
            } else {
                fVar2.f417285f = item.f281572c;
                wu0.g gVarA2 = fVar2.a();
                if (c3Var.f291869a.getDrawable() == null || z16) {
                    fVar2.f417298s = false;
                    vu0.a.b().h(item.f281572c, c3Var.f291869a, gVarA2);
                }
            }
            c3Var.f291876h.setVisibility(8);
            c3Var.f291877i.setVisibility(8);
            View view8 = c3Var.f291875g;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        System.currentTimeMillis();
        return viewInflate;
    }
}
