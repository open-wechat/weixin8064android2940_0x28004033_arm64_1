package com.tencent.mm.plugin.brandservice.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextMenu;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import bk1.q;
import bk1.s;
import bk1.t;
import bu0.x2;
import bu0.z;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceLocalSearchUI;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.VerticalScrollBar;
import com.tencent.mm.ui.base.sortview.BaseSortView;
import com.tencent.mm.ui.widget.dialog.r3;
import dk1.b;
import dk1.c;
import dk1.d;
import dk1.e;
import dk1.f;
import dk1.h;
import dk1.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import o55.r;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import tw4.t4;
import vj.o;
import vw4.j;
import vw4.l;
import vw4.m;
import vw4.n;
import wq4.im;
import x90.x;

/* loaded from: classes7.dex */
public class BrandServiceSortView extends BaseSortView implements s, AdapterView.OnItemLongClickListener, View.OnCreateContextMenuListener, j {

    /* renamed from: J */
    public static final /* synthetic */ int f88611J = 0;
    public r3 A;
    public boolean B;
    public h C;
    public int D;
    public int E;
    public String F;
    public View G;
    public TextView H;
    public final t4 I;

    /* renamed from: s */
    public final HashMap f88612s;

    /* renamed from: t */
    public final t f88613t;

    /* renamed from: u */
    public int f88614u;

    /* renamed from: v */
    public r f88615v;

    /* renamed from: w */
    public String f88616w;

    /* renamed from: x */
    public ListView f88617x;

    /* renamed from: y */
    public i f88618y;

    /* renamed from: z */
    public boolean f88619z;

    public BrandServiceSortView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f88612s = new HashMap();
        t tVar = new t();
        this.f88613t = tVar;
        this.f88614u = 251658241;
        this.B = true;
        this.D = 0;
        this.E = 0;
        this.I = new f(this);
        setDataSetObserver(this);
        setShowFooterView(false);
        i();
        LinkedList linkedList = tVar.f16643d;
        if (!linkedList.contains(this)) {
            m2.j("MicroMsg.BrandService.BrandServiceMgr", "addListener:add", null);
            linkedList.add(this);
        }
        this.f88615v = new r(getContext());
        setOnItemClickListener(new b(this));
        setOnItemLongClickListener(this);
    }

    public static List g(BrandServiceSortView brandServiceSortView, List list) {
        d3 d3Var;
        brandServiceSortView.getClass();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < list.size(); i16++) {
            im imVar = (im) list.get(i16);
            if (imVar != null && (d3Var = imVar.f401715e) != null) {
                n nVar = new n();
                nVar.f387048b = imVar;
                int iC1 = d3Var.c1();
                if (iC1 >= 97 && iC1 <= 122) {
                    iC1 -= 32;
                }
                if (iC1 < 65 || iC1 > 90) {
                    nVar.f387047a = "#";
                } else {
                    nVar.f387047a = ((char) iC1) + "";
                }
                arrayList.add(nVar);
            }
        }
        return arrayList;
    }

    public static void h(BrandServiceSortView brandServiceSortView) {
        m mVar = brandServiceSortView.f186276g;
        mVar.c(mVar.f387044d);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public View b() {
        return View.inflate(getContext(), R.layout.o7, this);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public boolean c(String str, n nVar) {
        d3 d3Var;
        if (!x8.K0(str) && nVar != null) {
            this.F = str;
            im imVar = (im) nVar.f387048b;
            if (imVar == null || (d3Var = imVar.f401715e) == null) {
                m2.s("MicroMsg.BrandServiceSortView", "BrandServiceItem or contact is null.", null);
            } else {
                String strL2 = d3Var.l2();
                String strY0 = d3Var.Y0();
                String strZ0 = d3Var.Z0();
                String upperCase = str.toUpperCase();
                if (!x8.K0(strL2) && strL2.toUpperCase().indexOf(upperCase) != -1) {
                    return true;
                }
                if (!x8.K0(strY0) && strY0.toUpperCase().indexOf(upperCase) != -1) {
                    return true;
                }
                if (!x8.K0(strZ0) && strZ0.toUpperCase().startsWith(upperCase)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.D = (int) motionEvent.getRawX();
            this.E = (int) motionEvent.getRawY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public i getITransferToChildOnTouchListener() {
        return this.f88618y;
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public l getItemViewCreator() {
        return new e(this);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public ListView getListView() {
        this.f88617x = (ListView) findViewById(R.id.i3y);
        if (this.G == null) {
            View viewInflate = View.inflate(getContext(), R.layout.a2z, null);
            this.G = viewInflate;
            if (this.f88617x != null && viewInflate != null) {
                this.H = (TextView) viewInflate.findViewById(R.id.cjm);
                this.f88617x.addFooterView(this.G, null, false);
            }
        }
        return this.f88617x;
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public View getNoResultView() {
        return findViewById(R.id.kch);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public VerticalScrollBar getScrollBar() {
        return (VerticalScrollBar) findViewById(R.id.mwe);
    }

    public void i() {
        u0 u0Var = t0.f344539d;
        c cVar = new c(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(cVar, 1000L, false);
        t tVar = this.f88613t;
        d dVar = new d(this);
        tVar.getClass();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        ma5.h.a().i(new bk1.r(tVar, linkedList, linkedList2)).s(new q(tVar, linkedList, linkedList2, dVar));
    }

    public void j() {
        if (j1.a()) {
            ((ArrayList) x2.Ta().f17852a).clear();
        }
        t tVar = this.f88613t;
        tVar.getClass();
        j1.d().s(387, tVar);
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Object obj;
        if (contextMenuInfo == null) {
            m2.j("MicroMsg.BrandServiceSortView", "menuInfo is null.", null);
            return;
        }
        m2.j("MicroMsg.BrandServiceSortView", "onCreateContextMenu", null);
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        n nVar = (n) ((AdapterView) view).getItemAtPosition(adapterContextMenuInfo.position);
        if (nVar == null || (obj = nVar.f387048b) == null) {
            m2.j("MicroMsg.BrandServiceSortView", "SortEntity(%s) is null or its data is null.", nVar);
            return;
        }
        d3 d3Var = ((im) obj).f401715e;
        if (d3Var == null) {
            m2.e("MicroMsg.BrandServiceSortView", "onCreateContextMenu, contact is null", null);
            return;
        }
        this.f88616w = d3Var.h1();
        String strL2 = d3Var.l2();
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        ((w90.e) xVar).getClass();
        contextMenu.setHeaderTitle(a0.i(context, strL2));
        o oVarB = z.b(d3Var.h1());
        if (oVarB == null || oVarB.Q0()) {
            return;
        }
        contextMenu.add(adapterContextMenuInfo.position, 0, 0, R.string.gqb);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i iVar = this.f88618y;
        if (iVar != null) {
            ((BrandServiceLocalSearchUI) iVar).hideVKB();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        r rVar = this.f88615v;
        rVar.f316746t = view;
        rVar.g(adapterView, i16, j16, this, this.I, this.D, this.E);
        return true;
    }

    public void setDelegate(h hVar) {
        this.C = hVar;
    }

    public void setITransferToChildOnTouchListener(i iVar) {
        this.f88618y = iVar;
    }

    public void setReturnResult(boolean z16) {
        this.f88619z = z16;
    }

    public void setServiceType(int i16) {
        this.f88614u = i16;
        i();
    }

    public void setShowFooterView(boolean z16) {
        f(this.H, z16);
    }
}
