package com.tencent.mm.plugin.finder.ui.promotion;

import android.app.Activity;
import androidx.lifecycle.j0;
import com.tencent.mm.R;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import pp2.f5;
import pp2.xa;
import rg0.j1;
import wq4.ba2;
import wq4.be2;
import wq4.ns0;
import wq4.t51;
import y42.i0;

/* loaded from: classes9.dex */
public final class i implements xa {

    /* renamed from: d */
    public final /* synthetic */ t f121941d;

    public i(t tVar) {
        this.f121941d = tVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        Object next;
        ba2 req = (ba2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        t tVar = this.f121941d;
        tVar.f121967n.b();
        if (ret.getInteger(1) != 0) {
            MMSwitchBtn mMSwitchBtn = tVar.f121966m;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
            mMSwitchBtn.setCheck(!j1.u().d().o(y2.USERINFO_FINDER_PROMOTION_HIDE_BOOLEAN_SYNC, false));
            Activity context = tVar.getContext();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = tVar.getContext().getString(R.string.eo9);
            b4Var.b(R.raw.toast_ok);
            b4Var.c();
            return;
        }
        boolean z16 = req.getInteger(0) == 2;
        j1.u().d().x(y2.USERINFO_FINDER_PROMOTION_HIDE_BOOLEAN_SYNC, Boolean.valueOf(z16));
        if (tVar.f121977x) {
            tVar.F3();
            tVar.f121977x = false;
        } else {
            ArrayList arrayList = tVar.f121969p;
            Iterator it = arrayList.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                } else if (((e) it.next()).f121934d.getBoolean(3)) {
                    break;
                } else {
                    i17++;
                }
            }
            if (i17 != -1) {
                ((e) arrayList.get(i17)).f121934d.set(2, Boolean.valueOf(z16));
                WxRecyclerAdapter wxRecyclerAdapter = tVar.f121968o;
                if (wxRecyclerAdapter == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                wxRecyclerAdapter.notifyItemChanged(i17);
            }
        }
        if (req.getInteger(0) == 1) {
            Activity context2 = tVar.getContext();
            int i18 = c4.f198366n;
            b4 b4Var2 = new b4(context2);
            b4Var2.f198353c = tVar.getContext().getString(R.string.nei);
            b4Var2.b(R.raw.toast_ok);
            b4Var2.c();
        } else {
            Activity context3 = tVar.getContext();
            int i19 = c4.f198366n;
            b4 b4Var3 = new b4(context3);
            b4Var3.f198353c = tVar.getContext().getString(R.string.nej);
            b4Var3.b(R.raw.toast_ok);
            b4Var3.c();
        }
        Iterator it5 = ((i0) d05.u.f207372a.e(f5.class).a(i0.class)).f429570q.entrySet().iterator();
        while (it5.hasNext()) {
            j0 j0Var = (j0) ((Map.Entry) it5.next()).getValue();
            be2 be2Var = (be2) j0Var.getValue();
            if (be2Var != null) {
                LinkedList list = be2Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getHelp_promotion_infos(...)");
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it6.next();
                        if (((t51) next).getBoolean(3)) {
                            break;
                        }
                    }
                }
                t51 t51Var = (t51) next;
                if (t51Var != null) {
                    t51Var.set(2, Boolean.valueOf(z16));
                    j0Var.postValue(be2Var);
                }
            }
        }
    }
}
