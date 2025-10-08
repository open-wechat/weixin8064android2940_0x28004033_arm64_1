package com.tencent.mm.plugin.fav.ui.widget;

import a12.a0;
import a12.b0;
import a12.c0;
import a12.d0;
import a12.e0;
import a12.f0;
import a12.j0;
import a12.k0;
import a12.l0;
import a12.m0;
import a12.n0;
import a12.z;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.l7;
import com.tencent.mm.plugin.fav.ui.m7;
import com.tencent.mm.plugin.fav.ui.q7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTagPanel;
import is4.a;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0007\r\u000e\u000f\u0010\u0011\u0012\u0002B%\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bB\u001d\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\n\u0010\fJ\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/fav/ui/widget/FavTopTagPanel;", "Lcom/tencent/mm/ui/base/MMTagPanel;", "La12/f0;", "getSearchInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "a12/z", "a12/a0", "a12/b0", "a12/c0", "a12/d0", "a12/e0", "ui-fav_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FavTopTagPanel extends MMTagPanel {

    /* renamed from: q1, reason: collision with root package name */
    public static final String f95874q1;
    public final ArrayList M;
    public final HashMap N;
    public int P;
    public c0 Q;
    public d0 R;
    public a0 S;
    public b0 T;
    public z U;
    public final ArrayList V;
    public final ArrayList W;

    /* renamed from: l1, reason: collision with root package name */
    public int f95875l1;

    /* renamed from: p0, reason: collision with root package name */
    public final ArrayList f95876p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f95877p1;

    /* renamed from: x0, reason: collision with root package name */
    public String f95878x0;

    /* renamed from: y0, reason: collision with root package name */
    public String f95879y0;

    static {
        String strR = a.r(a3.f181960a, R.string.c_1);
        o.f(strR, "getString(...)");
        f95874q1 = strR;
    }

    public FavTopTagPanel(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.M = new ArrayList();
        this.N = new HashMap();
        this.P = 1;
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.f95876p0 = new ArrayList();
        this.f95878x0 = "";
        this.f95879y0 = "";
        this.f95875l1 = 1;
        l();
    }

    private final void l() throws Resources.NotFoundException {
        setHintTextSize(a.f(getContext(), R.dimen.f36742ja));
        setEditHint(f95874q1);
        setEditTextColor(a.d(getContext(), R.color.f35557fa));
        setTagNormalTextColorRes(R.color.aaw);
        setTagSelectedTextColorRes(R.color.aaq);
        setTagEditTextBG(0);
        k(true);
        this.f185985o = false;
        this.f185986p = true;
        setUnUseBackground(true);
        this.F.setSingleLine();
        setCallBack(new k0(this));
        getEditTextView().setOnFocusChangeListener(new l0(getEditTextView().getOnFocusChangeListener(), this));
        getEditTextView().setOnClickListener(new m0(this));
        this.L = new n0(this);
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void f() {
        m2.j("MicroMsg.FavTopTagPanel", "[clearEditFocus] cursor visible close", null);
        super.f();
        if (!x8.K0(getEditText())) {
            String editText = getEditText();
            o.f(editText, "getEditText(...)");
            v(new e0(editText, 3, true));
            getEditTextView().setText("");
        }
        getEditTextView().setCursorVisible(false);
    }

    public final f0 getSearchInfo() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.addAll(this.V);
        arrayList2.addAll(this.W);
        ArrayList arrayList4 = this.f95876p0;
        arrayList3.addAll(arrayList4);
        if (!x8.K0(getEditText()) && !arrayList4.contains(getEditText())) {
            arrayList3.add(getEditText());
        }
        return new f0(arrayList, arrayList2, arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    @Override // com.tencent.mm.ui.base.FlowLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        /*
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            int r1 = r0.P
            int r2 = r0.f185655g
            if (r1 == r2) goto L5a
            r3 = 3
            if (r2 > r3) goto L5a
            kotlin.jvm.internal.c0 r3 = new kotlin.jvm.internal.c0
            r3.<init>()
            r4 = 1
            r3.f292771d = r4
            r5 = 0
            if (r2 >= r1) goto L1b
            if (r2 == r4) goto L1b
            r3.f292771d = r5
        L1b:
            boolean r1 = r0.isInLayout()
            if (r1 == 0) goto L28
            boolean r1 = r0.isLayoutRequested()
            if (r1 != 0) goto L3f
            goto L40
        L28:
            android.view.ViewParent r1 = r0.getParent()
        L2c:
            if (r1 == 0) goto L3b
            boolean r2 = r1.isLayoutRequested()
            if (r2 == 0) goto L36
            r1 = r4
            goto L3c
        L36:
            android.view.ViewParent r1 = r1.getParent()
            goto L2c
        L3b:
            r1 = r5
        L3c:
            if (r1 != 0) goto L3f
            goto L40
        L3f:
            r4 = r5
        L40:
            if (r4 == 0) goto L52
            a12.c0 r1 = r0.Q
            if (r1 == 0) goto L5a
            int r2 = r0.getHeight()
            boolean r3 = r3.f292771d
            com.tencent.mm.plugin.fav.ui.k7 r1 = (com.tencent.mm.plugin.fav.ui.k7) r1
            r1.a(r2, r3)
            goto L5a
        L52:
            a12.o0 r1 = new a12.o0
            r1.<init>(r0, r3)
            r0.post(r1)
        L5a:
            int r1 = r0.f185655g
            r0.P = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel.onLayout(boolean, int, int, int, int):void");
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void q() {
        if (getEditTextView() != null) {
            getEditTextView().setVisibility(0);
        }
        super.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(a12.e0 r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel.v(a12.e0):void");
    }

    public final void w(View view) {
        view.setBackground(a.i(getContext(), R.drawable.f38274u0));
        view.invalidate();
        postDelayed(new j0(view, this), 300L);
    }

    public final void x(boolean z16, int i16) {
        d0 d0Var;
        if (this.M.size() > 0) {
            getEditTextView().setHint("");
        } else {
            getEditTextView().setHint(f95874q1);
        }
        if (!z16 || (d0Var = this.R) == null) {
            return;
        }
        m2.j("MicroMsg.FavTopFilter", "[onPanelChange] onPanelChange type = " + i16, null);
        q7 q7Var = ((m7) d0Var).f95597a;
        q7.a(q7Var);
        if (i16 != 19) {
            q7Var.c();
        }
        q7Var.f95683j.post(new l7(q7Var));
    }

    public final void y(e0 panelInfo, boolean z16, int i16) {
        o.g(panelInfo, "panelInfo");
        View view = (View) this.N.get(panelInfo);
        ArrayList arrayList = this.M;
        if (view != null) {
            removeView(view);
            arrayList.remove(panelInfo);
            m2.j("MicroMsg.FavTopTagPanel", "[removePanel] remove panel from list, panel = " + panelInfo, null);
            String str = panelInfo.f444a;
            int i17 = panelInfo.f445b;
            if (i17 == 2) {
                this.W.remove(str);
            }
            if (i17 == 1) {
                this.V.remove(str);
            }
            if (i17 == 3) {
                this.f95876p0.remove(str);
            }
            x(z16, i16);
        }
        if (arrayList.size() == 0) {
            getEditTextView().requestFocus();
        }
    }

    public FavTopTagPanel(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.M = new ArrayList();
        this.N = new HashMap();
        this.P = 1;
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.f95876p0 = new ArrayList();
        this.f95878x0 = "";
        this.f95879y0 = "";
        this.f95875l1 = 1;
        l();
    }
}
