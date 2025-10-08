package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class c0 extends BaseAdapter {

    /* renamed from: e */
    public final Context f136090e;

    /* renamed from: p */
    public double f136098p;

    /* renamed from: q */
    public double f136099q;

    /* renamed from: r */
    public String f136100r;

    /* renamed from: s */
    public String f136101s;

    /* renamed from: d */
    public final List f136089d = new ArrayList();

    /* renamed from: f */
    public int f136091f = 0;

    /* renamed from: g */
    public byte[] f136092g = null;

    /* renamed from: h */
    public boolean f136093h = false;

    /* renamed from: i */
    public String f136094i = "";

    /* renamed from: m */
    public String f136095m = "";

    /* renamed from: n */
    public boolean f136096n = false;

    /* renamed from: o */
    public boolean f136097o = false;

    public c0(Context context) {
        this.f136090e = context;
    }

    public void a(List list, byte[] bArr, boolean z16, String str) {
        String str2 = this.f136094i;
        if (str2 == null || !str2.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PoiAdapter", "old key, dismiss it %s %s.", this.f136094i, str);
            return;
        }
        List list2 = this.f136089d;
        int size = ((ArrayList) list2).size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d0 d0Var = (d0) it.next();
            d0Var.f136120q = size;
            size++;
            ((ArrayList) list2).add(d0Var);
        }
        this.f136092g = bArr;
        this.f136093h = z16;
        notifyDataSetChanged();
    }

    public void c() {
        this.f136092g = null;
        this.f136093h = false;
        this.f136094i = "";
        ((ArrayList) this.f136089d).clear();
        this.f136091f = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: d */
    public d0 getItem(int i16) {
        return (d0) ((ArrayList) this.f136089d).get(i16);
    }

    public final String f(CharSequence charSequence, double d16, double d17) {
        String strZ1;
        int iDistanceBetween = (int) TencentLocationUtils.distanceBetween(this.f136098p, this.f136099q, d16, d17);
        if (iDistanceBetween < 100) {
            strZ1 = is4.a.r(this.f136090e, R.string.lf6);
        } else if (iDistanceBetween >= 1000) {
            strZ1 = x8.z1("%.1fkm", Double.valueOf(iDistanceBetween / 1000.0d));
        } else {
            strZ1 = iDistanceBetween + "m";
        }
        if (x8.J0(charSequence)) {
            return strZ1;
        }
        return strZ1 + APLogFileUtil.SEPARATOR_LOG + ((Object) charSequence);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f136089d).size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        b0 b0Var;
        View view2;
        Context context = this.f136090e;
        if (view == null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.c_2, viewGroup, false);
            b0Var = new b0();
            b0Var.f136081a = viewInflate.findViewById(R.id.kyl);
            b0Var.f136083c = (TextView) viewInflate.findViewById(R.id.kyn);
            b0Var.f136084d = (TextView) viewInflate.findViewById(R.id.kym);
            b0Var.f136082b = viewInflate.findViewById(R.id.kyp);
            viewInflate.setTag(b0Var);
            view2 = viewInflate;
        } else {
            b0Var = (b0) view.getTag();
            view2 = view;
        }
        b0 b0Var2 = b0Var;
        d0 d0Var = (d0) ((ArrayList) this.f136089d).get(i16);
        int i17 = d0Var.f136116m;
        if (1 == i17 || 2 == i17) {
            TextView textView = b0Var2.f136083c;
            String str = d0Var.f136105b;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
            b0Var2.f136084d.setVisibility(8);
        } else {
            b0Var2.f136084d.setVisibility(0);
        }
        String string = x8.K0(d0Var.f136104a) ? context.getResources().getString(R.string.ggf) : d0Var.f136104a;
        String strConcat = d0Var.f136109f;
        if (strConcat == null) {
            strConcat = "";
        }
        String str2 = d0Var.f136110g;
        if (str2 == null) {
            str2 = "";
        }
        if (!x8.K0(this.f136100r) && strConcat.equals(this.f136100r)) {
            strConcat = (x8.K0(this.f136101s) || str2.equals(this.f136101s)) ? "" : str2;
        } else if (!strConcat.startsWith(str2)) {
            strConcat = strConcat.concat(str2);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strConcat);
        String str3 = d0Var.f136111h;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        String string2 = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string2);
        String str4 = d0Var.f136112i;
        if (str4 == null) {
            str4 = "";
        }
        sb7.append(str4);
        String string3 = sb7.toString();
        if (x8.K0(string3)) {
            String str5 = d0Var.f136105b;
            string3 = str5 != null ? str5 : "";
        }
        if (!this.f136096n) {
            b0Var2.f136083c.setText(string);
            b0Var2.f136084d.setText(f(string3, d0Var.f136107d, d0Var.f136106c));
        } else if (x8.K0(this.f136095m)) {
            b0Var2.f136083c.setText(string);
            b0Var2.f136084d.setText(f(string3, d0Var.f136107d, d0Var.f136106c));
        } else {
            Spannable spannableC = es2.q.c(context, string, this.f136095m);
            Spannable spannableC2 = es2.q.c(context, string3, this.f136095m);
            b0Var2.f136083c.setText(spannableC);
            b0Var2.f136084d.setText(f(spannableC2, d0Var.f136107d, d0Var.f136106c));
        }
        if (i16 == this.f136091f) {
            View view3 = b0Var2.f136082b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/PoiAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/location/ui/impl/PoiAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view4 = b0Var2.f136082b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/location/ui/impl/PoiAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/location/ui/impl/PoiAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return view2;
    }
}
