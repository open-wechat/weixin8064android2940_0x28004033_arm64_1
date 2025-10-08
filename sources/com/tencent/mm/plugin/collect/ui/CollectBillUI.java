package com.tencent.mm.plugin.collect.ui;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bp1.f;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import ep1.d0;
import ep1.g;
import ep1.p1;
import ep1.y1;
import hp1.b;
import hp1.m;
import hp1.n;
import hp1.o;
import hp1.p;
import hp1.q;
import hp1.r;
import hp1.s;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;
import nt0.w1;
import rg0.j1;
import tw4.t4;

/* loaded from: classes10.dex */
public class CollectBillUI extends WalletBaseUI {
    public long B;

    /* renamed from: e, reason: collision with root package name */
    public ListView f90941e;

    /* renamed from: f, reason: collision with root package name */
    public b f90942f;

    /* renamed from: g, reason: collision with root package name */
    public View f90943g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f90944h;

    /* renamed from: i, reason: collision with root package name */
    public CollectBillHeaderView f90945i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f90946m;

    /* renamed from: n, reason: collision with root package name */
    public MMSwitchBtn f90947n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f90948o;

    /* renamed from: p, reason: collision with root package name */
    public MMSwitchBtn f90949p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f90950q;

    /* renamed from: r, reason: collision with root package name */
    public m5 f90951r;

    /* renamed from: w, reason: collision with root package name */
    public String f90956w;

    /* renamed from: x, reason: collision with root package name */
    public int f90957x;

    /* renamed from: y, reason: collision with root package name */
    public int f90958y;

    /* renamed from: z, reason: collision with root package name */
    public long f90959z;

    /* renamed from: s, reason: collision with root package name */
    public boolean f90952s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f90953t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f90954u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f90955v = true;
    public final int A = 20;
    public final u0 C = new m(this);
    public final t4 D = new s(this);

    public final void L6() {
        this.f90941e.setVisibility(8);
        this.f90944h.setVisibility(0);
        View viewFindViewById = findViewById(R.id.c1m);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectBillUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/collect/ui/CollectBillUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void M6(int i16, int i17, long j16) {
        if (this.f90955v) {
            CollectBillHeaderView collectBillHeaderView = this.f90945i;
            collectBillHeaderView.f90923d.setText(d0.a(collectBillHeaderView.getContext(), j16, this.f90957x));
            collectBillHeaderView.f90924e.setText(d0.b(i17));
            collectBillHeaderView.f90925f.setText(collectBillHeaderView.getContext().getString(R.string.b9s, Integer.valueOf(i16)));
            this.f90955v = false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44739yy;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f90941e = (ListView) findViewById(R.id.c1z);
        this.f90944h = (LinearLayout) findViewById(R.id.c1l);
        this.f90950q = (TextView) findViewById(R.id.c1i);
        this.f90943g = ad.b(this).inflate(R.layout.f44746z5, (ViewGroup) this.f90941e, false);
        CollectBillHeaderView collectBillHeaderView = new CollectBillHeaderView(this);
        this.f90945i = collectBillHeaderView;
        this.f90941e.addHeaderView(collectBillHeaderView, null, false);
        b bVar = new b(this);
        this.f90942f = bVar;
        this.f90941e.setAdapter((ListAdapter) bVar);
        this.f90941e.setOnScrollListener(new n(this));
        this.f90951r = new m5(this);
        this.f90941e.setOnItemClickListener(new o(this));
        this.f90941e.setOnItemLongClickListener(new p(this));
        if (this.f90958y != 2) {
            addTextOptionMenu(0, getString(R.string.b9n), new q(this));
        }
        if (this.f90958y == 2) {
            View viewFindViewById = this.f90945i.findViewById(R.id.c57);
            View viewFindViewById2 = this.f90944h.findViewById(R.id.c56);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectBillUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/collect/ui/CollectBillUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/CollectBillUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/collect/ui/CollectBillUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f90946m = (ImageView) this.f90945i.findViewById(R.id.f40469c54);
        this.f90947n = (MMSwitchBtn) this.f90945i.findViewById(R.id.f40470c55);
        this.f90948o = (ImageView) this.f90944h.findViewById(R.id.f40469c54);
        this.f90949p = (MMSwitchBtn) this.f90944h.findViewById(R.id.f40470c55);
        if (f.ga().sa()) {
            this.f90947n.setCheck(true);
            this.f90949p.setCheck(true);
            this.f90946m.setImageResource(R.raw.collect_sound_on);
            this.f90948o.setImageResource(R.raw.collect_sound_on);
        } else {
            this.f90947n.setCheck(false);
            this.f90949p.setCheck(false);
            this.f90946m.setImageResource(R.raw.collect_sound_off);
            this.f90948o.setImageResource(R.raw.collect_sound_off);
        }
        r rVar = new r(this);
        this.f90947n.setSwitchListener(rVar);
        this.f90949p.setSwitchListener(rVar);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.B = w1.k();
        this.f90958y = getIntent().getIntExtra("key_from_scene", 0);
        this.f90957x = getIntent().getIntExtra("key_type", 0);
        this.f90959z = getIntent().getLongExtra("key_timestamp", System.currentTimeMillis() / 1000);
        if (!this.f90954u) {
            doSceneForceProgress(new y1(this.f90957x, this.f90959z, this.f90956w, this.A));
            this.f90953t = true;
        }
        initView();
        setMMTitle(R.string.b9r);
        j1.i();
        j1.n().f345592b.a(1256, this.C);
        p1 p1Var = new p1();
        j1.i();
        j1.n().f345592b.g(p1Var);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 0, 0, R.string.b9o);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.i();
        j1.n().f345592b.s(1256, this.C);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof y1)) {
            if (n1Var instanceof ep1.w1) {
                ep1.w1 w1Var = (ep1.w1) n1Var;
                if (i16 == 0 && i17 == 0) {
                    b bVar = this.f90942f;
                    String str2 = w1Var.f222881f;
                    ArrayList arrayList = (ArrayList) bVar.f263868e;
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        g gVar = (g) it.next();
                        if (gVar.f222745a.equals(str2)) {
                            arrayList.remove(gVar);
                            bVar.notifyDataSetChanged();
                            break;
                        }
                    }
                    if (this.f90942f.getCount() <= 0) {
                        m2.j("MicroMsg.CollectBillUI", "delete all records", null);
                        L6();
                    } else {
                        M6(w1Var.f222879d, w1Var.f222880e, this.f90959z);
                    }
                    return false;
                }
                m2.j("MicroMsg.CollectBillUI", "net error, errType: %s, errCode: %s, errMsg: %s, billId: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, w1Var.f222881f);
                co.a.makeText(this, R.string.b9j, 1).show();
            }
            return false;
        }
        y1 y1Var = (y1) n1Var;
        if (this.f90952s) {
            this.f90941e.removeFooterView(this.f90943g);
            this.f90952s = false;
        }
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.CollectBillUI", "net error!", null);
            this.f90953t = false;
            co.a.makeText(this, R.string.b9k, 1).show();
            if (x8.K0(this.f90956w)) {
                m2.j("MicroMsg.CollectBillUI", "first query failed, finish activity!", null);
            }
            return true;
        }
        this.f90954u = y1Var.f222924m;
        this.f90957x = y1Var.f222921g;
        long j16 = y1Var.f222920f;
        this.f90959z = j16;
        M6(y1Var.f222918d, y1Var.f222919e, j16);
        List list = y1Var.f222922h;
        if (((ArrayList) list).isEmpty()) {
            this.f90954u = true;
            if (x8.K0(this.f90956w)) {
                m2.j("MicroMsg.CollectBillUI", "no record, show empty view", null);
                L6();
            }
        } else {
            if (x8.K0(this.f90956w)) {
                this.f90941e.setVisibility(0);
                this.f90944h.setVisibility(8);
            }
            b bVar2 = this.f90942f;
            ((ArrayList) bVar2.f263868e).addAll(list);
            bVar2.notifyDataSetChanged();
            this.f90956w = ((g) ((ArrayList) list).get(((ArrayList) list).size() - 1)).f222745a;
        }
        this.f90953t = false;
        return true;
    }
}
