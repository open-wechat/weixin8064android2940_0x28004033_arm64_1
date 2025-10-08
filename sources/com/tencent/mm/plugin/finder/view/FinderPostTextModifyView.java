package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.uv;
import com.tencent.mm.plugin.finder.convert.vv;
import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.k04;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eB%\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u0004\u00a2\u0006\u0004\b\u001d\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderPostTextModifyView;", "Landroid/widget/RelativeLayout;", "Landroidx/recyclerview/widget/m2;", "getItemDecoration", "", "getLeftLen", "getModLen", "Lcom/tencent/mm/plugin/finder/view/ko;", "callback", "Loh5/f0;", "setModifyCallback", "", "Lsf2/n6;", "getDeleteList", "Landroid/view/View;", "d", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "contentView", "y", "Loh5/g;", "getModifyLimit", "()I", "modifyLimit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPostTextModifyView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final View contentView;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f123600e;

    /* renamed from: f, reason: collision with root package name */
    public final View f123601f;

    /* renamed from: g, reason: collision with root package name */
    public final WeButton f123602g;

    /* renamed from: h, reason: collision with root package name */
    public final View f123603h;

    /* renamed from: i, reason: collision with root package name */
    public final MMEditText f123604i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f123605m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f123606n;

    /* renamed from: o, reason: collision with root package name */
    public final RecyclerView f123607o;

    /* renamed from: p, reason: collision with root package name */
    public String f123608p;

    /* renamed from: q, reason: collision with root package name */
    public int f123609q;

    /* renamed from: r, reason: collision with root package name */
    public int f123610r;

    /* renamed from: s, reason: collision with root package name */
    public sf2.p6 f123611s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f123612t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f123613u;

    /* renamed from: v, reason: collision with root package name */
    public int f123614v;

    /* renamed from: w, reason: collision with root package name */
    public int f123615w;

    /* renamed from: x, reason: collision with root package name */
    public ko f123616x;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public final oh5.g modifyLimit;

    public FinderPostTextModifyView(Context context) {
        super(context);
        this.f123608p = "";
        this.f123611s = sf2.p6.f355523e;
        this.f123612t = new LinkedList();
        this.f123613u = new ArrayList();
        this.modifyLimit = oh5.h.b(oh5.i.f319905f, new gg(this));
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.e6l, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.t3h);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.contentView = viewFindViewById;
        int iH = com.tencent.mm.ui.nk.h(getContext());
        View viewFindViewById2 = viewInflate.findViewById(R.id.t3j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123600e = textView;
        com.tencent.mm.ui.wj.d(textView, com.tencent.mm.ui.wj.a(textView) + iH);
        textView.setText(e(false));
        View viewFindViewById3 = viewInflate.findViewById(R.id.t3k);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123603h = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.t3l);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123601f = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.t3m);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        WeButton weButton = (WeButton) viewFindViewById5;
        this.f123602g = weButton;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Object systemService = context2.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        weButton.setTextSize(1, (14.0f * displayMetrics.density) / context2.getResources().getDisplayMetrics().density);
        vc4.c cVar = vc4.c.f380935a;
        cVar.f(weButton);
        weButton.setEnabled(true);
        cVar.f(viewFindViewById4);
        View viewFindViewById6 = viewInflate.findViewById(R.id.t3o);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById6;
        this.f123604i = mMEditText;
        View viewFindViewById7 = viewInflate.findViewById(R.id.t3p);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123605m = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.t3n);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123606n = (TextView) viewFindViewById8;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.t3i);
        this.f123607o = recyclerView;
        if (recyclerView != null) {
            com.tencent.mm.ui.wj.d(recyclerView, com.tencent.mm.ui.wj.a(recyclerView) + iH);
        }
        viewFindViewById4.setOnClickListener(new bg(this));
        weButton.setOnClickListener(new cg(this));
        mMEditText.addTextChangedListener(new dg(this));
        f();
    }

    private final androidx.recyclerview.widget.m2 getItemDecoration() {
        return new fg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getLeftLen() {
        return getModifyLimit() - getModLen();
    }

    private final int getModLen() {
        return this.f123611s == sf2.p6.f355523e ? this.f123614v : this.f123615w;
    }

    private final int getModifyLimit() {
        return ((Number) this.modifyLimit.getValue()).intValue();
    }

    public final boolean b(String selectAtStr, int i16, int i17, sf2.p6 textType) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(selectAtStr, "selectAtStr");
        kotlin.jvm.internal.o.g(textType, "textType");
        this.f123611s = textType;
        if (g(i16, i17, textType)) {
            return false;
        }
        if (com.tencent.mm.ui.tools.q3.f(selectAtStr) <= getLeftLen()) {
            return true;
        }
        m();
        return false;
    }

    public final List c(sf2.p6 textType) {
        kotlin.jvm.internal.o.g(textType, "textType");
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f123612t) {
            sf2.n6 n6Var = (sf2.n6) obj;
            boolean z16 = false;
            if (n6Var.f355491e == textType) {
                if (n6Var.f355487a.length() > 0) {
                    if (n6Var.f355488b.length() > 0) {
                        z16 = true;
                    }
                }
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List d(int i16, int i17, sf2.p6 p6Var) {
        List listC = c(p6Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            sf2.n6 n6Var = (sf2.n6) obj;
            int i18 = n6Var.f355489c;
            boolean z16 = true;
            if (i16 < i18 || i17 > n6Var.f355490d) {
                if (!(i16 <= i18 && i18 < i17)) {
                    int i19 = i16 + 1;
                    int i26 = n6Var.f355490d;
                    if (!(i19 <= i26 && i26 < i17)) {
                        z16 = false;
                    }
                }
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String e(boolean z16) throws Resources.NotFoundException {
        String string = getContext().getResources().getString(z16 ? R.string.nqk : R.string.nqh, Integer.valueOf(getModifyLimit() / 2));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void f() {
        RecyclerView recyclerView = this.f123607o;
        if (recyclerView != null) {
            FlowLayoutManager flowLayoutManager = new FlowLayoutManager();
            flowLayoutManager.f116386s = getModifyLimit() + 2;
            recyclerView.setLayoutManager(flowLayoutManager);
        }
        if (recyclerView != null) {
            recyclerView.N(getItemDecoration());
        }
        if (recyclerView == null) {
            return;
        }
        recyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.view.FinderPostTextModifyView$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                sf2.p6 p6Var = sf2.p6.f355522d;
                if (type == 0) {
                    return new vv();
                }
                Context context = this.this$0.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                return new uv(context, new eg(this.this$0));
            }
        }, this.f123613u, false));
    }

    public final boolean g(int i16, int i17, sf2.p6 p6Var) throws Resources.NotFoundException {
        int iOrdinal = (getModLen() >= getModifyLimit() ? sf2.j.f355418e : ((ArrayList) d(i16, i17, p6Var)).isEmpty() ^ true ? sf2.j.f355419f : sf2.j.f355417d).ordinal();
        if (iOrdinal == 1) {
            Context context = getContext();
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = getContext().getResources().getString(R.string.nfz, Integer.valueOf(getModifyLimit() / 2));
            b4Var.c();
            return true;
        }
        if (iOrdinal != 2) {
            return false;
        }
        List listD = d(i16, i17, p6Var);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
        String string = getContext().getResources().getString(R.string.nfw, Integer.valueOf(((ArrayList) listD).size()));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        r1Var.g(string);
        r1Var.a(true);
        r1Var.j(getContext().getResources().getString(R.string.f46319sg));
        r1Var.m(R.string.f46478x1);
        r1Var.k(getContext().getResources().getColor(R.color.Link_100));
        r1Var.l(new hg(listD, this));
        r1Var.o();
        return true;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final List<sf2.n6> getDeleteList() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f123612t) {
            if (((sf2.n6) obj).f355492f == sf2.a.f355240f) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void h(String newAtStr, String selectAtStr, int i16, int i17, sf2.p6 textType, k04 k04Var) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(newAtStr, "newAtStr");
        kotlin.jvm.internal.o.g(selectAtStr, "selectAtStr");
        kotlin.jvm.internal.o.g(textType, "textType");
        if (com.tencent.mm.ui.tools.q3.f(newAtStr) > getLeftLen()) {
            m();
            return;
        }
        j(selectAtStr, i16, i17);
        p(selectAtStr, newAtStr, this.f123611s, false);
        int length = newAtStr.length() - selectAtStr.length();
        o(length, i16);
        q(new sf2.n6(selectAtStr, newAtStr, i16, length + i17, textType, sf2.a.f355239e, sf2.k.f355437e, 0, k04Var, 0L, 640, null));
        n();
        k();
        ko koVar = this.f123616x;
        if (koVar != null) {
            ko.X0(koVar, selectAtStr, newAtStr, i16, i17, textType, false, false, 64, null);
        }
    }

    public final void i(sf2.n6 modModel) {
        kotlin.jvm.internal.o.g(modModel, "modModel");
        sf2.p6 p6Var = modModel.f355491e;
        String str = modModel.f355487a;
        String str2 = modModel.f355488b;
        p(str, str2, p6Var, true);
        this.f123612t.remove(modModel);
        n();
        if (this.f123613u.isEmpty()) {
            l();
        }
        o(str.length() - str2.length(), modModel.f355489c);
        ko koVar = this.f123616x;
        if (koVar != null) {
            ko.X0(koVar, modModel.f355488b, modModel.f355487a, modModel.f355489c, modModel.f355490d, modModel.f355491e, true, false, 64, null);
        }
    }

    public final void j(String str, int i16, int i17) throws Resources.NotFoundException {
        oh5.l lVar;
        this.f123609q = i16;
        int leftLen = getLeftLen();
        if (com.tencent.mm.ui.tools.q3.f(str) <= leftLen) {
            this.f123608p = str;
            this.f123610r = i17;
            return;
        }
        int length = str.length();
        int i18 = 1;
        while (true) {
            if (i18 >= length) {
                lVar = new oh5.l(Integer.valueOf(length), str);
                break;
            }
            String strSubstring = str.substring(0, i18);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            if ((com.tencent.mm.ui.tools.q3.f(strSubstring) - leftLen) / 2 == 0) {
                lVar = new oh5.l(Integer.valueOf(i18), strSubstring);
                break;
            }
            i18++;
        }
        this.f123608p = (String) lVar.f319908e;
        this.f123610r = this.f123609q + ((Number) lVar.f319907d).intValue();
        int i19 = leftLen / 2;
        String string = getContext().getResources().getString(R.string.nqg, Integer.valueOf(i19), Integer.valueOf(i19));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Context context = getContext();
        int i26 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = string;
        b4Var.c();
    }

    public final void k() {
        this.f123600e.setVisibility(8);
        View view = this.f123603h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView", "showResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView", "showResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = this.f123607o;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        ko koVar = this.f123616x;
        if (koVar != null) {
            ((vi2.u0) koVar).C3();
        }
    }

    public final void l() {
        this.f123600e.setVisibility(0);
        View view = this.f123603h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView", "showTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView", "showTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ko koVar = this.f123616x;
        if (koVar != null) {
            ((vi2.u0) koVar).C3();
        }
    }

    public final void m() throws Resources.NotFoundException {
        String string = getContext().getResources().getString(R.string.f47291ng1);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Context context = getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = string;
        b4Var.c();
    }

    public final void n() {
        androidx.recyclerview.widget.c2 adapter;
        ArrayList arrayList = this.f123613u;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        LinkedList linkedList = this.f123612t;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((sf2.n6) next).f355491e == sf2.p6.f355523e) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList3.add(new sf2.o6((sf2.n6) it5.next()));
        }
        int modifyLimit = getModifyLimit() / 2;
        if (!arrayList3.isEmpty()) {
            String string = getContext().getResources().getString(R.string.nqe);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int iCeil = (int) Math.ceil(this.f123614v / 2.0f);
            String string2 = getContext().getResources().getString(R.string.nqf, Integer.valueOf(iCeil), Integer.valueOf(modifyLimit));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            arrayList.add(new sf2.o6(new sf2.n6(string, string2, 0, 0, sf2.p6.f355522d, null, null, iCeil, null, 0L, com.tencent.mm.plugin.appbrand.jsapi.s3.CTRL_INDEX, null)));
            arrayList.addAll(arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : linkedList) {
            if (((sf2.n6) obj).f355491e == sf2.p6.f355524f) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList(ph5.d0.q(arrayList4, 10));
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            arrayList5.add(new sf2.o6((sf2.n6) it6.next()));
        }
        if (!arrayList5.isEmpty()) {
            String string3 = getContext().getResources().getString(R.string.nqj);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = getContext().getResources().getString(R.string.nqf, Integer.valueOf(this.f123615w / 2), Integer.valueOf(modifyLimit));
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            arrayList.add(new sf2.o6(new sf2.n6(string3, string4, 0, 0, sf2.p6.f355522d, null, null, (int) Math.ceil(this.f123615w / 2.0f), null, 0L, com.tencent.mm.plugin.appbrand.jsapi.s3.CTRL_INDEX, null)));
            arrayList.addAll(arrayList5);
        }
        RecyclerView recyclerView = this.f123607o;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void o(int i16, int i17) {
        int i18;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostTextModifyView", "[updateIndex] offSet:" + i16 + " startIndex:" + i17, null);
            for (sf2.n6 n6Var : this.f123612t) {
                StringBuilder sb6 = new StringBuilder("[updateIndex] before old:");
                sb6.append(n6Var.f355487a);
                sb6.append(" new:");
                String str = n6Var.f355488b;
                sb6.append(str);
                sb6.append(" start:");
                sb6.append(n6Var.f355489c);
                sb6.append(" end:");
                sb6.append(n6Var.f355490d);
                com.tencent.mm.sdk.platformtools.m2.j("FinderPostTextModifyView", sb6.toString(), null);
                if (n6Var.f355491e == this.f123611s && (i18 = n6Var.f355489c) >= i17) {
                    n6Var.f355489c = i18 + i16;
                    n6Var.f355490d += i16;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderPostTextModifyView", "[updateIndex] after old:" + n6Var.f355487a + " new:" + str + " start:" + n6Var.f355489c + " end:" + n6Var.f355490d, null);
                }
            }
        }
    }

    public final void p(String str, String str2, sf2.p6 p6Var, boolean z16) {
        int iF = com.tencent.mm.ui.tools.q3.f(str);
        int iF2 = com.tencent.mm.ui.tools.q3.f(str2);
        int iMax = Math.max(iF, iF2);
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostTextModifyView", "[getTextLen] oldLen:" + iF + " newLen:" + iF2 + " realLen:" + iMax, null);
        if (z16) {
            iMax = -iMax;
        }
        if (p6Var == sf2.p6.f355523e) {
            this.f123614v += iMax;
        } else {
            this.f123615w += iMax;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032 A[EDGE_INSN: B:24:0x0032->B:18:0x0032 BREAK  A[LOOP:0: B:3:0x0006->B:27:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[LOOP:0: B:3:0x0006->B:27:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(sf2.n6 r7) {
        /*
            r6 = this;
            java.util.LinkedList r0 = r6.f123612t
            java.util.Iterator r1 = r0.iterator()
        L6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()
            r3 = r2
            sf2.n6 r3 = (sf2.n6) r3
            int r4 = r3.f355489c
            int r5 = r7.f355489c
            if (r4 < r5) goto L2d
            int r4 = r3.f355490d
            int r5 = r7.f355490d
            if (r4 > r5) goto L2d
            sf2.a r4 = sf2.a.f355240f
            sf2.a r3 = r3.f355492f
            if (r3 != r4) goto L2d
            sf2.a r3 = sf2.a.f355239e
            sf2.a r4 = r7.f355492f
            if (r4 != r3) goto L2d
            r3 = 1
            goto L2e
        L2d:
            r3 = 0
        L2e:
            if (r3 == 0) goto L6
            goto L32
        L31:
            r2 = 0
        L32:
            sf2.n6 r2 = (sf2.n6) r2
            if (r2 == 0) goto L39
            r0.remove(r2)
        L39:
            r0.add(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderPostTextModifyView.q(sf2.n6):void");
    }

    public final void setModifyCallback(ko callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f123616x = callback;
    }

    public FinderPostTextModifyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f123608p = "";
        this.f123611s = sf2.p6.f355523e;
        this.f123612t = new LinkedList();
        this.f123613u = new ArrayList();
        this.modifyLimit = oh5.h.b(oh5.i.f319905f, new gg(this));
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.e6l, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.t3h);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.contentView = viewFindViewById;
        int iH = com.tencent.mm.ui.nk.h(getContext());
        View viewFindViewById2 = viewInflate.findViewById(R.id.t3j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123600e = textView;
        com.tencent.mm.ui.wj.d(textView, com.tencent.mm.ui.wj.a(textView) + iH);
        textView.setText(e(false));
        View viewFindViewById3 = viewInflate.findViewById(R.id.t3k);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123603h = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.t3l);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123601f = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.t3m);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        WeButton weButton = (WeButton) viewFindViewById5;
        this.f123602g = weButton;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Object systemService = context2.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        weButton.setTextSize(1, (14.0f * displayMetrics.density) / context2.getResources().getDisplayMetrics().density);
        vc4.c cVar = vc4.c.f380935a;
        cVar.f(weButton);
        weButton.setEnabled(true);
        cVar.f(viewFindViewById4);
        View viewFindViewById6 = viewInflate.findViewById(R.id.t3o);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById6;
        this.f123604i = mMEditText;
        View viewFindViewById7 = viewInflate.findViewById(R.id.t3p);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123605m = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.t3n);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123606n = (TextView) viewFindViewById8;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.t3i);
        this.f123607o = recyclerView;
        if (recyclerView != null) {
            com.tencent.mm.ui.wj.d(recyclerView, com.tencent.mm.ui.wj.a(recyclerView) + iH);
        }
        viewFindViewById4.setOnClickListener(new bg(this));
        weButton.setOnClickListener(new cg(this));
        mMEditText.addTextChangedListener(new dg(this));
        f();
    }

    public FinderPostTextModifyView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f123608p = "";
        this.f123611s = sf2.p6.f355523e;
        this.f123612t = new LinkedList();
        this.f123613u = new ArrayList();
        this.modifyLimit = oh5.h.b(oh5.i.f319905f, new gg(this));
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.e6l, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(R.id.t3h);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.contentView = viewFindViewById;
        int iH = com.tencent.mm.ui.nk.h(getContext());
        View viewFindViewById2 = viewInflate.findViewById(R.id.t3j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f123600e = textView;
        com.tencent.mm.ui.wj.d(textView, com.tencent.mm.ui.wj.a(textView) + iH);
        textView.setText(e(false));
        View viewFindViewById3 = viewInflate.findViewById(R.id.t3k);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123603h = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.t3l);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123601f = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.t3m);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        WeButton weButton = (WeButton) viewFindViewById5;
        this.f123602g = weButton;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Object systemService = context2.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        weButton.setTextSize(1, (14.0f * displayMetrics.density) / context2.getResources().getDisplayMetrics().density);
        vc4.c cVar = vc4.c.f380935a;
        cVar.f(weButton);
        weButton.setEnabled(true);
        cVar.f(viewFindViewById4);
        View viewFindViewById6 = viewInflate.findViewById(R.id.t3o);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById6;
        this.f123604i = mMEditText;
        View viewFindViewById7 = viewInflate.findViewById(R.id.t3p);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f123605m = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.t3n);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f123606n = (TextView) viewFindViewById8;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.t3i);
        this.f123607o = recyclerView;
        if (recyclerView != null) {
            com.tencent.mm.ui.wj.d(recyclerView, com.tencent.mm.ui.wj.a(recyclerView) + iH);
        }
        viewFindViewById4.setOnClickListener(new bg(this));
        weButton.setOnClickListener(new cg(this));
        mMEditText.addTextChangedListener(new dg(this));
        f();
    }
}
