package com.tencent.mm.plugin.brandservice.ui;

import android.content.Context;
import android.database.Cursor;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import bu0.m;
import bu0.x2;
import ck1.e0;
import ck1.i0;
import ck1.l0;
import ck1.m0;
import ck1.n0;
import ck1.p1;
import ck1.s0;
import ck1.t0;
import ck1.v0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.VerticalScrollBar;
import com.tencent.mm.ui.base.sortview.BaseSortView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import vj.o;
import vw4.l;
import vw4.n;
import w90.e;
import wq4.im;
import x90.x;

/* loaded from: classes7.dex */
public class EnterpriseBizContactListView extends BaseSortView {
    public final p1 A;
    public List B;

    /* renamed from: s, reason: collision with root package name */
    public String f88578s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f88579t;

    /* renamed from: u, reason: collision with root package name */
    public m0 f88580u;

    /* renamed from: v, reason: collision with root package name */
    public int f88581v;

    /* renamed from: w, reason: collision with root package name */
    public t0 f88582w;

    /* renamed from: x, reason: collision with root package name */
    public s0 f88583x;

    /* renamed from: y, reason: collision with root package name */
    public int f88584y;

    /* renamed from: z, reason: collision with root package name */
    public int f88585z;

    public EnterpriseBizContactListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f88581v = -1;
        this.f88584y = 0;
        this.f88585z = 0;
        this.A = new p1(new i0(this));
    }

    public static void g(EnterpriseBizContactListView enterpriseBizContactListView, o oVar, int i16) {
        enterpriseBizContactListView.getClass();
        m mVarX0 = x2.Ia().x0(enterpriseBizContactListView.f88578s);
        g0.INSTANCE.c(14507, Long.valueOf(mVarX0 != null ? mVarX0.field_wwCorpId : 0L), Long.valueOf(oVar.F0()), Long.valueOf(mVarX0 != null ? mVarX0.field_wwUserVid : 0L), 2, 2, Integer.valueOf(i16));
    }

    private List<n> getSortEntityList() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorK1 = x2.Ka().K1(this.f88578s, this.f88579t);
        while (cursorK1.moveToNext()) {
            n0 n0Var = new n0();
            d3 d3Var = new d3();
            d3Var.convertFrom(cursorK1);
            o oVar = new o();
            oVar.convertFrom(cursorK1);
            n0Var.f401714d = d3Var.h1();
            n0Var.f401715e = d3Var;
            n0Var.f401716f = oVar;
            n nVar = new n();
            nVar.f387048b = n0Var;
            if (oVar.L0()) {
                nVar.f387047a = "!1";
            } else if (n0Var.f401715e.z2()) {
                nVar.f387047a = "!2";
            } else {
                int iH2 = n0Var.f401715e.h2();
                if (iH2 >= 97 && iH2 <= 122) {
                    iH2 -= 32;
                }
                if (iH2 < 65 || iH2 > 90) {
                    nVar.f387047a = "#";
                } else {
                    nVar.f387047a = ((char) iH2) + "";
                }
            }
            arrayList.add(nVar);
        }
        cursorK1.close();
        if (this.B != null) {
            ArrayList arrayList2 = new ArrayList(this.B.size());
            for (im imVar : this.B) {
                n nVar2 = new n();
                nVar2.f387048b = imVar;
                nVar2.f387047a = "!1";
                arrayList2.add(nVar2);
            }
            arrayList.addAll(0, arrayList2);
        }
        this.f88581v = arrayList.size();
        Collections.sort(arrayList, new v0(this, null));
        return arrayList;
    }

    public static void h(EnterpriseBizContactListView enterpriseBizContactListView, TextView textView, Context context, String str, int i16) {
        enterpriseBizContactListView.getClass();
        if (textView == null || x8.K0(str)) {
            return;
        }
        try {
            textView.setText(new SpannableString(((e) ((x) bv4.n0.c(x.class))).Ia(context, str, i16)));
        } catch (Exception unused) {
            textView.setText("");
        }
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public View b() {
        return View.inflate(getContext(), R.layout.f44842a95, this);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public boolean c(String str, n nVar) {
        im imVar;
        if (x8.K0(str) || nVar == null || (imVar = (im) nVar.f387048b) == null) {
            return false;
        }
        String strL2 = imVar.f401715e.l2();
        String strY0 = imVar.f401715e.Y0();
        String strZ0 = imVar.f401715e.Z0();
        String upperCase = str.toUpperCase();
        if (!x8.K0(strL2) && strL2.toUpperCase().indexOf(upperCase) != -1) {
            return true;
        }
        if (x8.K0(strY0) || strY0.toUpperCase().indexOf(upperCase) == -1) {
            return !x8.K0(strZ0) && strZ0.toUpperCase().startsWith(upperCase);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f88584y = (int) motionEvent.getRawX();
            this.f88585z = (int) motionEvent.getRawY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getContactCount() {
        return this.f88581v;
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public l getItemViewCreator() {
        return new l0(this);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public ListView getListView() {
        return (ListView) findViewById(R.id.i3y);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public View getNoResultView() {
        TextView textView = (TextView) findViewById(R.id.kch);
        textView.setText(R.string.c1g);
        return textView;
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public VerticalScrollBar getScrollBar() {
        return (VerticalScrollBar) findViewById(R.id.mwe);
    }

    public void i() {
        List<n> sortEntityList = getSortEntityList();
        m0 m0Var = this.f88580u;
        if (m0Var != null) {
            int i16 = this.f88581v;
            EnterpriseBizContactListUI enterpriseBizContactListUI = ((e0) m0Var).f24457a;
            if (enterpriseBizContactListUI.f88573h != null) {
                enterpriseBizContactListUI.f88572g.setVisibility(i16 > 0 ? 0 : 8);
                View view = enterpriseBizContactListUI.f88573h;
                int i17 = i16 <= 0 ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListUI$2", "onUpdate", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizContactListUI$2", "onUpdate", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        e(sortEntityList);
        vw4.m mVar = this.f186276g;
        mVar.c(mVar.f387044d);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t0 t0Var = this.f88582w;
        if (t0Var != null) {
            ((EnterpriseBizSearchUI) t0Var).hideVKB();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setEmptyListener(m0 m0Var) {
        this.f88580u = m0Var;
    }

    public void setExcludeBizChat(boolean z16) {
        this.f88579t = z16;
    }

    public void setFatherBizName(String str) {
        this.f88578s = str;
    }

    public void setFixedBrandServiceItem(List<n0> list) {
        this.B = list;
    }

    public void setOnTouchListener(t0 t0Var) {
        this.f88582w = t0Var;
    }
}
