package com.tencent.mm.ui.transmit;

import android.view.View;
import android.widget.AdapterView;
import b45.s0;
import b45.t0;
import b45.u0;
import b45.w0;
import b45.x0;
import b45.y0;
import b45.z0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.ui.m2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.roomsdk.model.factory.a;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.item.d;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import com.tencent.mm.ui.xa;
import es2.z;
import fs2.c;
import fs2.t;
import fs2.u;
import fs2.w;
import hs2.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import nt0.n8;
import nt0.w1;
import rg0.j1;

/* loaded from: classes7.dex */
public class MMCreateChatroomUI extends MMBaseSelectContactUI {
    public static final /* synthetic */ int K = 0;
    public List D;
    public boolean E;
    public int F;
    public u0 G;
    public w0 H;
    public boolean I;

    /* renamed from: J */
    public boolean f197578J;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            u0 u0Var = this.G;
            u0Var.f12369q.remove(str);
            Iterator it = ((ArrayList) u0Var.f12368p).iterator();
            while (it.hasNext()) {
                t0 t0Var = (t0) it.next();
                if (str.equals(t0Var.f12345g)) {
                    t0Var.f12345g = null;
                }
            }
            u0Var.notifyDataSetChanged();
            o7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        if (this.G == null) {
            this.G = new u0(this, null, true, true, this.D, this.B);
        }
        return this.G;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        if (this.H == null) {
            this.H = new w0(this, this.B);
        }
        return this.H;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return getString(R.string.iga);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        u0 u0Var = this.G;
        w0 w0Var = this.H;
        u uVar = w0Var.f12424q;
        String str = w0Var.f12423p;
        u0Var.getClass();
        if (uVar.f233130e.size() != 1 || !((w) uVar.f233130e.get(0)).f233145e.equals("no_result\u200b")) {
            t0 t0Var = new t0(u0Var, null);
            t0Var.f12344f = uVar.f233130e;
            t0Var.f12340b = uVar.f233129d;
            t0Var.f12339a = str;
            ((ArrayList) u0Var.f12368p).add(t0Var);
            k4 k4Var = u0Var.f194112d;
            int headerViewsCount = i16 - k4Var.M3().getHeaderViewsCount();
            if (headerViewsCount >= 3) {
                uVar.f233130e.add(0, (w) uVar.f233130e.remove(headerViewsCount));
                i16 = k4Var.M3().getHeaderViewsCount();
            }
            u0Var.v();
            k4Var.M3().post(new s0(u0Var, t0Var.f12341c + i16 + 1));
        }
        P6();
        O6();
        hideVKB();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.D = getIntent().getStringArrayListExtra("query_phrase_list");
        this.E = getIntent().getBooleanExtra("go_to_chatroom_direct", false);
        this.F = getIntent().getIntExtra("scene_from", 0);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean b7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        u0 u0Var = this.G;
        for (String str : u0Var.f12366n) {
            t tVar = new t();
            tVar.f233122n = u0Var.f12370r;
            tVar.f233121m = u0Var.f12371s;
            tVar.f233111c = str;
            tVar.f233120l = b.f264699d;
            tVar.f233115g = new int[]{131072};
            tVar.f233118j.add("filehelper");
            tVar.f233118j.add(w1.s());
            c cVarOb = ((d0) ((z) n0.c(z.class))).ob(2, tVar);
            ArrayList arrayList = new ArrayList();
            u0Var.f12367o = arrayList;
            arrayList.add(cVarOb);
        }
        addTextOptionMenu(1, getString(R.string.x1), new x0(this), null, xa.GREEN);
        o7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean m5(d dVar) {
        t0 t0Var;
        if (!(dVar instanceof com.tencent.mm.ui.contact.item.u)) {
            return false;
        }
        u0 u0Var = this.G;
        String str = ((com.tencent.mm.ui.contact.item.u) dVar).B.f233145e;
        int i16 = dVar.f193911b;
        if (!u0Var.f12369q.contains(str)) {
            return false;
        }
        ArrayList arrayList = (ArrayList) u0Var.f12368p;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                t0Var = null;
                break;
            }
            t0Var = (t0) arrayList.get(size);
            if (i16 >= t0Var.f12341c) {
                break;
            }
        }
        return (t0Var == null || str.equals(t0Var.f12345g)) ? false : true;
    }

    public final void n7(a aVar) {
        aVar.f181771d = new y0(this, aVar);
        aVar.c(this, getString(R.string.yv), getString(R.string.gb2), true, true, new z0(this, aVar));
    }

    public void o7() {
        ArrayList arrayList = (ArrayList) this.G.t();
        if (arrayList.size() <= 0) {
            updateOptionMenuText(1, getString(R.string.x1));
            enableOptionMenu(1, false);
            return;
        }
        updateOptionMenuText(1, getString(R.string.x1) + "(" + arrayList.size() + ")");
        if (arrayList.size() > 1) {
            enableOptionMenu(1, true);
        } else {
            enableOptionMenu(1, false);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.G.k();
        if (!this.I && this.F == 3) {
            Set set = m2.f129808a;
            g0.INSTANCE.c(13970, 0);
        }
        super.onDestroy();
    }

    public final List p7(List list) {
        LinkedList linkedList = new LinkedList();
        if (!j1.a() || list == null) {
            return linkedList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strL2 = (String) it.next();
            d3 d3VarN = ((o3) n8.b().r()).n(strL2, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                strL2 = d3VarN.l2();
            }
            linkedList.add(strL2);
        }
        return linkedList;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(d dVar) {
        if (!(dVar instanceof com.tencent.mm.ui.contact.item.u)) {
            return false;
        }
        u0 u0Var = this.G;
        return u0Var.f12369q.contains(((com.tencent.mm.ui.contact.item.u) dVar).B.f233145e);
    }
}
