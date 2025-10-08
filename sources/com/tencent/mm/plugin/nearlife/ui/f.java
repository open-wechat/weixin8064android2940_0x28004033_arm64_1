package com.tencent.mm.plugin.nearlife.ui;

import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.j7;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import wq4.rv3;

/* loaded from: classes13.dex */
public class f implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLifeUI f143494d;

    public f(BaseLifeUI baseLifeUI) {
        this.f143494d = baseLifeUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
        BaseLifeUI baseLifeUI = this.f143494d;
        if (baseLifeUI.f143414r != null) {
            n8.e().d(baseLifeUI.f143414r);
            baseLifeUI.f143414r = null;
        }
        baseLifeUI.f143408i.c();
        baseLifeUI.N6(8);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        BaseLifeUI baseLifeUI = this.f143494d;
        baseLifeUI.E = true;
        baseLifeUI.I.q(baseLifeUI.getString(baseLifeUI.N ? R.string.f48430m22 : R.string.h5s));
        baseLifeUI.f143403J = true;
        baseLifeUI.f143408i.c();
        baseLifeUI.f143404e.setAdapter((ListAdapter) baseLifeUI.f143408i);
        baseLifeUI.f143408i.notifyDataSetChanged();
        baseLifeUI.f143404e.b();
        baseLifeUI.f143406g.b(baseLifeUI.f143408i.f143486s);
        View view = baseLifeUI.f143405f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI$5", "onEnterSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI$5", "onEnterSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        baseLifeUI.f143404e.setOnTouchListener(new e(this));
        BaseLifeUI.L6(baseLifeUI, baseLifeUI.f143408i);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        rv3 rv3Var;
        if (x8.K0(str)) {
            J1();
            return;
        }
        int i16 = BaseLifeUI.V;
        BaseLifeUI baseLifeUI = this.f143494d;
        baseLifeUI.N6(8);
        int i17 = baseLifeUI.P;
        if (i17 <= 0) {
            m2.j("MicroMsg.BaseLifeUI", "block by autoQueryInterval: %d", Integer.valueOf(i17));
            return;
        }
        if (baseLifeUI.f143414r != null) {
            n8.e().d(baseLifeUI.f143414r);
            baseLifeUI.f143414r = null;
        }
        if (((ArrayList) baseLifeUI.f143416t).size() > 0) {
            rv3Var = (rv3) ((ArrayList) baseLifeUI.f143416t).get(0);
        } else {
            m2.j("MicroMsg.BaseLifeUI", "empty lbslist", null);
            rv3Var = new rv3();
        }
        baseLifeUI.f143415s = 0;
        a aVar = baseLifeUI.f143408i;
        if (str != null) {
            aVar.f143485r = str;
        } else {
            aVar.getClass();
        }
        baseLifeUI.f143414r = new vb3.k(1, baseLifeUI.M, rv3Var.f409327d, rv3Var.f409328e, rv3Var.f409329f, rv3Var.f409332i, rv3Var.f409330g, rv3Var.f409331h, null, baseLifeUI.f143403J ? baseLifeUI.f143408i.f143485r : "", baseLifeUI.Q, false, true, baseLifeUI.N);
        n8.e().g(baseLifeUI.f143414r);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        View view;
        BaseLifeUI baseLifeUI = this.f143494d;
        baseLifeUI.f143403J = false;
        baseLifeUI.f143404e.setAdapter((ListAdapter) baseLifeUI.f143407h);
        baseLifeUI.f143407h.notifyDataSetChanged();
        baseLifeUI.f143406g.b(baseLifeUI.f143407h.f143486s);
        if (!baseLifeUI.f143407h.d() && (view = baseLifeUI.f143405f) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI$5", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI$5", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        baseLifeUI.f143404e.setOnTouchListener(null);
        baseLifeUI.N6(8);
        BaseLifeUI.L6(baseLifeUI, baseLifeUI.f143407h);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        vb3.k kVar;
        int i16 = BaseLifeUI.V;
        BaseLifeUI baseLifeUI = this.f143494d;
        baseLifeUI.getClass();
        if (!x8.K0(str) && ((kVar = baseLifeUI.f143414r) == null || !str.equals(kVar.f380865g))) {
            baseLifeUI.N6(8);
            if (baseLifeUI.f143414r != null) {
                n8.e().d(baseLifeUI.f143414r);
            }
            if (baseLifeUI.f143417u != null) {
                baseLifeUI.f143408i.c();
                a aVar = baseLifeUI.f143408i;
                if (str != null) {
                    aVar.f143485r = str;
                } else {
                    aVar.getClass();
                }
                baseLifeUI.U6(false);
                baseLifeUI.f143404e.c();
            }
        }
        return false;
    }
}
