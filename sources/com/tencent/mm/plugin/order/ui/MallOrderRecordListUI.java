package com.tencent.mm.plugin.order.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMLoadMoreListView;
import com.tencent.mm.wallet_core.a;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import j61.n1;
import j61.s0;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import je0.c;
import sd3.e;
import sd3.f;
import ud3.j;
import ud3.k;
import ud3.m;
import ud3.o;
import wd3.q;
import wd3.r;
import wd3.s;
import wd3.t;
import wd3.u;
import wd3.v;
import wq4.du4;

/* loaded from: classes10.dex */
public class MallOrderRecordListUI extends WalletBaseUI {

    /* renamed from: f, reason: collision with root package name */
    public MMLoadMoreListView f144051f;

    /* renamed from: e, reason: collision with root package name */
    public q3 f144050e = null;

    /* renamed from: g, reason: collision with root package name */
    public v f144052g = null;

    /* renamed from: h, reason: collision with root package name */
    public List f144053h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public boolean f144054i = true;

    /* renamed from: m, reason: collision with root package name */
    public int f144055m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f144056n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f144057o = null;

    /* renamed from: p, reason: collision with root package name */
    public boolean f144058p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f144059q = false;

    /* renamed from: r, reason: collision with root package name */
    public final Map f144060r = new HashMap();

    public void L6() {
        addSceneEndListener(s0.CTRL_INDEX);
        addSceneEndListener(n1.CTRL_INDEX);
    }

    public void M6(String str, String str2, int i16) {
        doSceneProgress(new m(str, str2, i16));
    }

    public void N6() {
        doSceneProgress(new k(10, this.f144056n, this.f144057o));
    }

    public String O6(int i16) {
        Pattern pattern = r1.f200865a;
        return r1.q(i16, new SimpleDateFormat("MM-dd HH:mm"), new SimpleDateFormat("yyyy-MM-dd HH:mm"));
    }

    public final String P6(int i16, int i17) {
        return i16 + "-" + i17;
    }

    public void Q6(List list) {
        boolean z16;
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f144053h == null) {
            this.f144053h = new ArrayList();
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            o oVar = (o) list.get(i16);
            String str = oVar.f372438d;
            if (TextUtils.isEmpty(str)) {
                z16 = false;
            } else {
                for (int i17 = 0; i17 < this.f144053h.size(); i17++) {
                    o oVar2 = (o) this.f144053h.get(i17);
                    if (oVar2 != null && str.equals(oVar2.f372438d)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (!z16) {
                this.f144053h.add(oVar);
            }
        }
    }

    public void R6() {
        removeSceneEndListener(s0.CTRL_INDEX);
        removeSceneEndListener(n1.CTRL_INDEX);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bwl;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (a.g(this) instanceof e) {
            this.f144059q = true;
            N6();
        }
        setMMTitle(R.string.gr5);
        this.f144051f = (MMLoadMoreListView) findViewById(R.id.j_f);
        v vVar = new v(this);
        this.f144052g = vVar;
        this.f144051f.setAdapter((ListAdapter) vVar);
        this.f144051f.setOnItemClickListener(new wd3.o(this));
        this.f144051f.setOnItemLongClickListener(new q(this));
        this.f144051f.setOnLoadMoreListener(new r(this));
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "6";
        walletGetBulletinEvent.f181874d = new s(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
        List list = f.aa().f354932g;
        if (list != null) {
            int i16 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i16 >= arrayList.size()) {
                    break;
                }
                WeakReference weakReference = (WeakReference) arrayList.get(i16);
                if (weakReference != null) {
                    s.e.a(weakReference.get());
                }
                i16++;
            }
        }
        this.f144052g.notifyDataSetChanged();
        g0.INSTANCE.c(11036, Integer.valueOf(f.aa().da().b()));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f144050e = new q3();
        L6();
        initView();
        this.f144056n = 0;
        this.f144057o = null;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        R6();
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        v vVar = this.f144052g;
        if (vVar != null) {
            vVar.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof k) {
            k kVar = (k) n1Var;
            this.f144057o = kVar.f372432g;
            Q6(kVar.f372429d);
            List list = kVar.f372430e;
            if (list != null) {
                int i18 = 0;
                while (true) {
                    LinkedList linkedList = (LinkedList) list;
                    if (i18 >= linkedList.size()) {
                        break;
                    }
                    j jVar = (j) linkedList.get(i18);
                    if (jVar != null) {
                        ((HashMap) this.f144060r).put(P6(jVar.f372426d, jVar.f372427e), jVar.f372428f);
                    }
                    i18++;
                }
            }
            int size = ((ArrayList) this.f144053h).size();
            this.f144055m = size;
            this.f144054i = kVar.f372431f > size;
            this.f144052g.notifyDataSetChanged();
            this.f144050e.post(new t(this));
            this.f144059q = false;
        } else if (n1Var instanceof m) {
            com.tencent.mm.protobuf.f fVar = ((m) n1Var).f372436e.f66620a.f66594a;
            if (((du4) fVar).f397641d == 2) {
                List list2 = this.f144053h;
                if (list2 != null) {
                    ((ArrayList) list2).clear();
                }
                this.f144055m = 0;
                this.f144054i = false;
                this.f144051f.b();
            } else {
                String str2 = ((du4) fVar).f397642e;
                if (!x8.K0(str2)) {
                    Iterator it = ((ArrayList) this.f144053h).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        o oVar = (o) it.next();
                        if (str2.equals(oVar.f372438d)) {
                            ((ArrayList) this.f144053h).remove(oVar);
                            this.f144055m = ((ArrayList) this.f144053h).size();
                            break;
                        }
                    }
                }
            }
            this.f144050e.post(new u(this));
        }
        if (this.f144055m > 0 || ((ArrayList) this.f144053h).size() != 0) {
            showOptionMenu(true);
            View viewFindViewById = findViewById(R.id.dfu);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/order/ui/MallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            showOptionMenu(false);
            View viewFindViewById2 = findViewById(R.id.dfu);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/order/ui/MallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/order/ui/MallOrderRecordListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return true;
    }
}
