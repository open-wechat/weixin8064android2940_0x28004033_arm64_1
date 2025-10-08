package qc2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.ListIterator;
import ph5.n0;
import wq4.gw3;
import wq4.jo1;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f335454a;

    /* renamed from: b, reason: collision with root package name */
    public final String f335455b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f335456c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f335457d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f335458e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f335459f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f335460g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f335461h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f335462i;

    /* renamed from: j, reason: collision with root package name */
    public di5.a f335463j;

    /* renamed from: k, reason: collision with root package name */
    public g f335464k;

    /* renamed from: l, reason: collision with root package name */
    public long f335465l;

    /* renamed from: m, reason: collision with root package name */
    public long f335466m;

    /* renamed from: n, reason: collision with root package name */
    public LinkedHashMap f335467n;

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f335468o;

    /* renamed from: p, reason: collision with root package name */
    public long f335469p;

    /* renamed from: q, reason: collision with root package name */
    public int f335470q;

    /* renamed from: r, reason: collision with root package name */
    public final int f335471r;

    /* renamed from: s, reason: collision with root package name */
    public final char f335472s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedHashMap f335473t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f335474u;

    /* renamed from: v, reason: collision with root package name */
    public int f335475v;

    /* renamed from: w, reason: collision with root package name */
    public int f335476w;

    public f0(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f335454a = root;
        this.f335455b = "FinderLiveGiftPkgChooseView";
        this.f335456c = oh5.h.a(new a0(this));
        this.f335457d = oh5.h.a(new x(this));
        oh5.g gVarA = oh5.h.a(new y(this));
        oh5.g gVarA2 = oh5.h.a(new r(this));
        oh5.g gVarA3 = oh5.h.a(new u(this));
        this.f335458e = gVarA3;
        this.f335459f = oh5.h.a(new t(this));
        oh5.g gVarA4 = oh5.h.a(new b0(this));
        this.f335460g = gVarA4;
        oh5.g gVarA5 = oh5.h.a(new c0(this));
        this.f335461h = gVarA5;
        this.f335464k = new g(0, 0L, new LinkedList());
        this.f335467n = new LinkedHashMap();
        this.f335468o = new LinkedList();
        this.f335471r = 999;
        this.f335472s = '\u2005';
        this.f335473t = new LinkedHashMap();
        this.f335474u = oh5.h.a(w.f335521d);
        this.f335475v = -1;
        ((View) ((oh5.n) gVarA).getValue()).setOnClickListener(new h(this));
        ((View) ((oh5.n) gVarA2).getValue()).setOnClickListener(new i(this));
        ((View) ((oh5.n) gVarA3).getValue()).setOnClickListener(new j(this));
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) gVarA4).getValue();
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        wxRecyclerView.setAdapter((p) ((oh5.n) gVarA5).getValue());
    }

    public final void a(boolean z16) {
        di5.l lVar;
        oh5.g gVar = this.f335456c;
        if (((LiveBottomSheetPanel) ((oh5.n) gVar).getValue()).isShowing) {
            LinkedHashMap linkedHashMap = this.f335473t;
            linkedHashMap.forEach(s.f335517a);
            linkedHashMap.clear();
            LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(liveBottomSheetPanel, "<get-reChooseGiftPanel>(...)");
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
            if (z16 && (lVar = this.f335462i) != null) {
                lVar.invoke(null);
            }
            View view = this.f335454a;
            Context context = view.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                View currentFocus = activity.getCurrentFocus();
                IBinder windowToken = currentFocus != null ? currentFocus.getWindowToken() : null;
                if (windowToken != null) {
                    Object systemService = view.getContext().getSystemService("input_method");
                    kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
                }
            }
            this.f335475v = -1;
        }
    }

    public final void b() throws Resources.NotFoundException {
        Object obj;
        Object next;
        gw3 gw3Var;
        Iterator it = this.f335468o.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((gw3) next).getInteger(0) == this.f335470q) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        gw3 gw3Var2 = (gw3) next;
        if (gw3Var2 == null) {
            return;
        }
        LinkedList linkedList = this.f335464k.f335479c;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : linkedList) {
            f fVar = (f) obj2;
            if (fVar.f335452a && fVar.f335453b.getInteger(1) > 0) {
                arrayList.add(obj2);
            }
        }
        Iterator it5 = arrayList.iterator();
        long integer = 0;
        while (it5.hasNext()) {
            jo1 jo1Var = (jo1) this.f335467n.get(((f) it5.next()).f335453b.getString(0));
            integer += (long) (r8.f335453b.getInteger(1) * (jo1Var != null ? jo1Var.getFloat(9) : 0.0f));
        }
        this.f335464k.f335478b = integer;
        long j16 = this.f335469p + integer;
        if (j16 <= ((gw3) n0.V(this.f335468o)).getLong(1)) {
            gw3Var = (gw3) n0.V(this.f335468o);
        } else {
            LinkedList linkedList2 = this.f335468o;
            ListIterator listIterator = linkedList2.listIterator(linkedList2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIterator.previous();
                if (j16 >= ((gw3) objPrevious).getLong(1)) {
                    obj = objPrevious;
                    break;
                }
            }
            gw3Var = (gw3) obj;
            if (gw3Var == null) {
                gw3Var = (gw3) n0.g0(this.f335468o);
            }
        }
        int integer2 = gw3Var.getInteger(0);
        long j17 = gw3Var2.getLong(1);
        View view = this.f335454a;
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9);
        Drawable drawableE = gk.e(view.getContext(), R.raw.coin_icon, is4.a.d(view.getContext(), R.color.aaq));
        drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        y45.n nVar = new y45.n(drawableE, 1);
        int i16 = this.f335470q;
        oh5.g gVar = this.f335458e;
        oh5.g gVar2 = this.f335459f;
        if (integer2 < i16) {
            SpannableString spannableString = new SpannableString(view.getContext().getResources().getString(R.string.din, Long.valueOf(j17 - j16)));
            String string = view.getContext().getResources().getString(R.string.dio);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int iH = wk5.n0.H(spannableString, this.f335472s, 0, false, 6, null);
            spannableString.setSpan(nVar, iH, iH + 1, 34);
            int I = wk5.n0.I(spannableString, string, 0, false, 6, null);
            if (I >= 0 && string.length() + I < spannableString.length()) {
                spannableString.setSpan(new ForegroundColorSpan(view.getContext().getResources().getColor(R.color.a2y)), I, string.length() + I, 34);
            }
            ((TextView) ((oh5.n) gVar2).getValue()).setText(spannableString);
            this.f335464k.f335477a = this.f335470q;
            ((View) ((oh5.n) gVar).getValue()).setEnabled(false);
            return;
        }
        if (i16 < integer2) {
            SpannableString spannableString2 = new SpannableString(view.getContext().getResources().getString(R.string.dil, Long.valueOf(integer), Integer.valueOf(integer2)));
            int iH2 = wk5.n0.H(spannableString2, this.f335472s, 0, false, 6, null);
            spannableString2.setSpan(nVar, iH2, iH2 + 1, 34);
            ((TextView) ((oh5.n) gVar2).getValue()).setText(spannableString2);
            this.f335464k.f335477a = integer2;
            ((View) ((oh5.n) gVar).getValue()).setEnabled(true);
            return;
        }
        SpannableString spannableString3 = new SpannableString(view.getContext().getResources().getString(R.string.dim, Long.valueOf(integer)));
        int iH3 = wk5.n0.H(spannableString3, this.f335472s, 0, false, 6, null);
        spannableString3.setSpan(nVar, iH3, iH3 + 1, 34);
        ((TextView) ((oh5.n) gVar2).getValue()).setText(spannableString3);
        this.f335464k.f335477a = this.f335470q;
        ((View) ((oh5.n) gVar).getValue()).setEnabled(true);
    }
}
