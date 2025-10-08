package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class e extends yp4.b implements ng1.s {

    /* renamed from: m, reason: collision with root package name */
    public int f87097m;

    /* renamed from: n, reason: collision with root package name */
    public int f87098n;

    /* renamed from: o, reason: collision with root package name */
    public View f87099o;

    /* renamed from: p, reason: collision with root package name */
    public final q3 f87100p;

    /* renamed from: q, reason: collision with root package name */
    public IListener f87101q;

    public e(Context context) {
        super(context);
        this.f87097m = -1;
        this.f87098n = 0;
        this.f87099o = null;
        this.f87100p = new q3(Looper.getMainLooper());
        BakChatBanner$1 bakChatBanner$1 = new BakChatBanner$1(this, com.tencent.mm.app.b0.f50648d);
        this.f87101q = bakChatBanner$1;
        bakChatBanner$1.alive();
    }

    @Override // ng1.s
    public void D1(int i16) {
        int i17 = ng1.a.h().k().f311128q;
        this.f87098n = i16;
        this.f87100p.post(new c(this));
    }

    @Override // ng1.s
    public void H() {
    }

    @Override // ng1.s
    public void K2() {
    }

    @Override // yp4.b
    public void a() {
        m2.j("MicroMsg.BakChatBanner", "destroy", null);
        k();
        this.f87101q.dead();
    }

    @Override // ng1.q
    public void b(int i16) {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.f44276jk;
    }

    @Override // yp4.b
    public int d() {
        return 3;
    }

    @Override // yp4.b
    public void i(View view) {
        View viewFindViewById = view.findViewById(R.id.f40051ac5);
        this.f87099o = viewFindViewById;
        viewFindViewById.setOnClickListener(new b(this));
        j();
    }

    @Override // yp4.b
    public boolean j() {
        this.f87098n = ng1.a.h().k().d();
        ng1.a.h().k().j(this);
        return m(true);
    }

    @Override // ng1.s
    public void j0(int i16) {
        int i17 = ng1.a.h().k().f311128q;
    }

    @Override // yp4.b
    public void k() {
        this.f87097m = -1;
        ng1.u uVarK = ng1.a.h().k();
        synchronized (uVarK) {
            uVarK.f311120f = null;
            uVarK.f311122h.f311106m = null;
            uVarK.f311123i.f311070o = null;
        }
    }

    public final boolean m(boolean z16) {
        boolean z17;
        int i16 = ng1.a.h().k().f311128q;
        this.f87097m = i16;
        boolean z18 = i16 >= 2 && i16 <= 6;
        if (z18) {
            g();
        } else if (!this.f438414i) {
            return false;
        }
        if (!z18) {
            View view = this.f87099o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner", "dealwithPCBakBanner", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner", "dealwithPCBakBanner", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return false;
        }
        LinearLayout linearLayout = this.f438413h;
        View view2 = this.f87099o;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner", "dealwithPCBakBanner", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakChatBanner", "dealwithPCBakBanner", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            ng1.u uVarK = ng1.a.h().k();
            synchronized (uVarK) {
                z17 = uVarK.f311130s;
            }
            if (!z17) {
                ng1.a.h().k().j(this);
            }
        }
        int i17 = this.f87097m;
        if (2 == i17) {
            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageResource(R.raw.chatting_backup_computer);
            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.acp, Integer.valueOf(this.f87098n)));
        } else if (3 == i17) {
            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageResource(R.raw.chatting_backup_computer);
            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.acs, Integer.valueOf(this.f87098n)));
        } else if (4 == i17) {
            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.acr));
            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageResource(R.raw.chatting_backup_comfirm);
        } else if (5 == i17) {
            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageResource(R.raw.chatting_backup_computer);
            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.aco, Integer.valueOf(this.f87098n)));
        } else if (6 == i17) {
            ((TextView) linearLayout.findViewById(R.id.ac7)).setText(a3.f181960a.getString(R.string.acq));
            ((ImageView) linearLayout.findViewById(R.id.ac6)).setImageResource(R.raw.chatting_backup_comfirm);
        }
        return true;
    }

    @Override // ng1.s
    public void x4() {
        int i16 = ng1.a.h().k().f311128q;
        ng1.a.h().k().g(17);
        this.f87100p.post(new d(this));
    }
}
