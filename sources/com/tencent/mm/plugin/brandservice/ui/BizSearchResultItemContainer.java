package com.tencent.mm.plugin.brandservice.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bk1.d0;
import bk1.e0;
import ck1.k;
import ck1.k2;
import ck1.l;
import ck1.m;
import ck1.n;
import ck1.o;
import ck1.p;
import ck1.q;
import ck1.r;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import rg0.j1;
import tw4.e1;
import wq4.kk5;
import wq4.un;
import wq4.wj5;

/* loaded from: classes12.dex */
public class BizSearchResultItemContainer extends LinearLayout implements u0 {

    /* renamed from: d */
    public ListView f88546d;

    /* renamed from: e */
    public m f88547e;

    /* renamed from: f */
    public TextView f88548f;

    /* renamed from: g */
    public r f88549g;

    /* renamed from: h */
    public p f88550h;

    /* renamed from: i */
    public e0 f88551i;

    /* renamed from: m */
    public q f88552m;

    /* renamed from: n */
    public int f88553n;

    /* renamed from: o */
    public long[] f88554o;

    /* renamed from: p */
    public int f88555p;

    /* renamed from: q */
    public boolean f88556q;

    /* renamed from: r */
    public int f88557r;

    public BizSearchResultItemContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f88553n = 0;
        View viewInflate = View.inflate(getContext(), R.layout.cj1, this);
        this.f88549g = new r(null);
        this.f88550h = new p(null);
        this.f88548f = (TextView) viewInflate.findViewById(R.id.df0);
        this.f88546d = (ListView) viewInflate.findViewById(R.id.m1r);
    }

    public void a(String str, int i16) {
        if (this.f88547e.isEmpty()) {
            this.f88548f.setVisibility(8);
        }
        if (str == null) {
            return;
        }
        String strTrim = str.trim();
        if ("".equals(strTrim)) {
            return;
        }
        if ((!strTrim.equals(this.f88549g.f24533b) || this.f88556q) && !this.f88549g.f24536e) {
            this.f88547e.g();
            this.f88550h.a(0);
            r rVar = this.f88549g;
            rVar.f24537f = false;
            rVar.f24536e = false;
            rVar.f24535d = 0;
            rVar.f24533b = null;
            rVar.f24532a = 1;
            rVar.f24536e = true;
            rVar.f24533b = strTrim;
            this.f88555p = i16;
            if (this.f88557r != 1) {
                j1.d().a(1070, this);
                r rVar2 = this.f88549g;
                this.f88551i = new e0(rVar2.f24533b, rVar2.f24534c, this.f88553n);
                j1.d().g(this.f88551i);
            } else {
                long[] jArr = this.f88554o;
                if (jArr.length == 0) {
                    m2.j("MicroMsg.BrandService.BizSearchResultItemContainer", "business type size is 0.", null);
                    return;
                } else {
                    b(strTrim, i16, jArr[0]);
                    this.f88550h.a(0);
                }
            }
            q qVar = this.f88552m;
            if (qVar != null) {
                SearchOrRecommendBizUI searchOrRecommendBizUI = (SearchOrRecommendBizUI) qVar;
                searchOrRecommendBizUI.f88607e = e1.P(searchOrRecommendBizUI.getContext(), searchOrRecommendBizUI.getString(R.string.yv), searchOrRecommendBizUI.getString(R.string.bkc), true, true, new k2(searchOrRecommendBizUI));
            }
        }
    }

    public final void b(String str, int i16, long j16) {
        this.f88549g.f24536e = true;
        j1.d().a(1071, this);
        m mVar = this.f88547e;
        long[] jArr = this.f88554o;
        k kVarK = mVar.k(jArr[jArr.length - 1]);
        un unVar = null;
        List list = kVarK != null ? kVarK.f24497h : null;
        if (list == null || list.size() == 0) {
            m2.j("MicroMsg.BrandService.BizSearchResultItemContainer", "Get business content by type failed.(keyword : %s, offset : %s, businessType : %s)", str, Integer.valueOf(i16), Long.valueOf(j16));
        } else {
            unVar = (un) list.get(list.size() - 1);
        }
        j1.d().g(new d0(str, j16, i16, this.f88553n, unVar != null ? unVar.f411791m : ""));
        this.f88550h.a(1);
    }

    public m getAdapter() {
        return this.f88547e;
    }

    public q getIOnSearchStateChangedListener() {
        return this.f88552m;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        int i19;
        un unVar;
        SearchOrRecommendBizUI searchOrRecommendBizUI;
        ProgressDialog progressDialog;
        m2.j("MicroMsg.BrandService.BizSearchResultItemContainer", "errType (%d) , errCode (%d) , errMsg (errMsg)", Integer.valueOf(i16), Integer.valueOf(i17), str);
        q qVar = this.f88552m;
        if (qVar != null && (progressDialog = (searchOrRecommendBizUI = (SearchOrRecommendBizUI) qVar).f88607e) != null) {
            progressDialog.dismiss();
            searchOrRecommendBizUI.f88607e = null;
        }
        if (i16 != 0 || i17 != 0) {
            this.f88549g.f24536e = false;
            this.f88556q = true;
            String strG = x8.G(str);
            if (x8.K0(strG)) {
                strG = getContext().getString(R.string.fdr, Integer.valueOf(i16), Integer.valueOf(i17));
            }
            a.makeText(getContext(), strG, 0).show();
            return;
        }
        this.f88556q = false;
        if (n1Var == null) {
            m2.e("MicroMsg.BrandService.BizSearchResultItemContainer", "scene is null.", null);
            return;
        }
        if (n1Var.getType() == 1070) {
            m2.j("MicroMsg.BrandService.BizSearchResultItemContainer", "BizSearchHomePage.", null);
            j1.d().s(1070, this);
            kk5 kk5Var = ((e0) n1Var).f16613h;
            LinkedList linkedList = kk5Var != null ? kk5Var.f403216e : null;
            this.f88547e.n(this.f88549g.f24533b, linkedList);
            m mVar = this.f88547e;
            long[] jArr = this.f88554o;
            k kVarK = mVar.k(jArr[jArr.length - 1]);
            i19 = (kVarK == null || kVarK.f24496g) ? 0 : kVarK.f24492c;
            i18 = i19 != 0 ? 2 : 3;
            if (linkedList != null && linkedList.size() > 0 && (unVar = (un) linkedList.get(linkedList.size() - 1)) != null) {
                this.f88549g.f24535d = unVar.f411792n + this.f88555p;
            }
        } else {
            if (n1Var.getType() != 1071) {
                m2.e("MicroMsg.BrandService.BizSearchResultItemContainer", "Error type(%d).", Integer.valueOf(n1Var.getType()));
                return;
            }
            j1.d().s(1071, this);
            m2.j("MicroMsg.BrandService.BizSearchResultItemContainer", "BizSearchDetailPage.", null);
            wj5 wj5Var = ((d0) n1Var).f16601f;
            un unVar2 = wj5Var == null ? null : wj5Var.f413491d;
            if (unVar2 == null || unVar2.f411789h == null) {
                m2.e("MicroMsg.BrandService.BizSearchResultItemContainer", "BusinessContent or itemList is null.", null);
            }
            int i26 = unVar2 == null ? 0 : unVar2.f411786e;
            i18 = i26 != 0 ? 2 : 3;
            this.f88547e.f(unVar2, true);
            if (unVar2 != null) {
                this.f88549g.f24535d = unVar2.f411792n + this.f88555p;
            }
            i19 = i26;
        }
        if (this.f88547e.isEmpty()) {
            new q3(Looper.getMainLooper()).post(new o(this));
        } else {
            this.f88549g.f24537f = true;
        }
        this.f88549g.f24532a = i19;
        this.f88550h.a(i18);
        this.f88549g.f24536e = false;
    }

    public void setAdapter(m mVar) {
        this.f88547e = mVar;
        if (mVar == null) {
            this.f88546d.setAdapter((ListAdapter) mVar);
            return;
        }
        mVar.getClass();
        ListView listView = this.f88546d;
        p pVar = this.f88550h;
        Context context = getContext();
        pVar.getClass();
        View viewInflate = View.inflate(context, R.layout.bsg, null);
        pVar.f24524a = viewInflate.findViewById(R.id.imc);
        pVar.f24525b = viewInflate.findViewById(R.id.im1);
        pVar.f24526c = viewInflate.findViewById(R.id.imi);
        View view = pVar.f24524a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$FooterController", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$FooterController", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = pVar.f24525b;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$FooterController", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$FooterController", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = pVar.f24526c;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$FooterController", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$FooterController", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        listView.addFooterView(viewInflate, null, false);
        this.f88546d.setAdapter((ListAdapter) this.f88547e);
        this.f88546d.setOnScrollListener(new n(this));
        this.f88546d.setOnItemClickListener(this.f88547e);
        if (this.f88549g.f24534c == 0) {
            setBusinessTypes(1);
        }
    }

    public void setAddContactScene(int i16) {
        this.f88547e.f24505i = i16;
    }

    public void setBusinessTypes(long... jArr) {
        if (jArr == null || jArr.length <= 0) {
            return;
        }
        this.f88554o = jArr;
        this.f88549g.f24534c = 0L;
        for (long j16 : jArr) {
            this.f88549g.f24534c |= j16;
        }
        m mVar = this.f88547e;
        mVar.getClass();
        if (jArr.length > 0) {
            mVar.f24511r = jArr;
        }
    }

    public void setIOnSearchStateChangedListener(q qVar) {
        this.f88552m = qVar;
    }

    public void setMode(int i16) {
        this.f88557r = i16;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        super.setOnTouchListener(onTouchListener);
        this.f88546d.setOnTouchListener(onTouchListener);
    }

    public void setReporter(l lVar) {
        m mVar = this.f88547e;
        if (mVar != null) {
            mVar.f24512s = lVar;
        }
    }

    public void setScene(int i16) {
        this.f88553n = i16;
        this.f88547e.getClass();
    }
}
