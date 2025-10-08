package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMListPopupWindow;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class l2 implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, View.OnKeyListener {

    /* renamed from: m, reason: collision with root package name */
    public final Context f189694m;

    /* renamed from: n, reason: collision with root package name */
    public final LayoutInflater f189695n;

    /* renamed from: o, reason: collision with root package name */
    public ViewGroup f189696o;

    /* renamed from: p, reason: collision with root package name */
    public k2 f189697p;

    /* renamed from: q, reason: collision with root package name */
    public MMListPopupWindow f189698q;

    /* renamed from: s, reason: collision with root package name */
    public int f189700s;

    /* renamed from: u, reason: collision with root package name */
    public int f189702u;

    /* renamed from: d, reason: collision with root package name */
    public AdapterView.OnItemClickListener f189688d = null;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f189689e = Boolean.FALSE;

    /* renamed from: f, reason: collision with root package name */
    public String f189690f = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f189691g = false;

    /* renamed from: h, reason: collision with root package name */
    public final Map f189692h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final List f189693i = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final int f189699r = R.style.f50152rz;

    /* renamed from: t, reason: collision with root package name */
    public bu0.g0 f189701t = null;

    public l2(Context context, ViewGroup viewGroup) {
        this.f189694m = null;
        this.f189697p = null;
        this.f189694m = context;
        this.f189696o = viewGroup;
        this.f189695n = (LayoutInflater) context.getSystemService("layout_inflater");
        a();
        this.f189697p = new k2(this, null);
    }

    public boolean a() {
        MMListPopupWindow mMListPopupWindow = this.f189698q;
        if (!(mMListPopupWindow != null && mMListPopupWindow.f185879g.isShowing())) {
            return false;
        }
        this.f189698q.a();
        return true;
    }

    public boolean b(bu0.g0 g0Var, int i16, int i17, boolean z16) {
        MMListPopupWindow mMListPopupWindow = this.f189698q;
        if (!(mMListPopupWindow != null && mMListPopupWindow.f185879g.isShowing())) {
            return c(g0Var, i16, i17, z16);
        }
        boolean zA = a();
        if (g0Var == null) {
            return zA;
        }
        bu0.g0 g0Var2 = this.f189701t;
        return (g0Var2.f17827a == g0Var.f17827a && g0Var2.f17830d.equals(g0Var.f17830d)) ? zA : zA & c(g0Var, i16, i17, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(bu0.g0 r12, int r13, int r14, boolean r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.l2.c(bu0.g0, int, int, boolean):boolean");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChatFooterCustomSubmenu", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChatFooterCustomSubmenu", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChatFooterCustomSubmenu", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/ChatFooterCustomSubmenu", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
