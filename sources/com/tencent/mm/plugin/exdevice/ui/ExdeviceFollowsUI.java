package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import wq4.ah3;
import wq4.dv2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "com/tencent/mm/plugin/exdevice/ui/r2", "com/tencent/mm/plugin/exdevice/ui/t2", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ExdeviceFollowsUI extends MMSecDataActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: q */
    public static final /* synthetic */ int f93730q = 0;

    /* renamed from: e */
    public WxRecyclerView f93731e;

    /* renamed from: f */
    public tv1.j f93732f;

    /* renamed from: g */
    public tv1.n f93733g;

    /* renamed from: h */
    public tv1.h f93734h;

    /* renamed from: m */
    public com.tencent.mm.ui.widget.dialog.r3 f93736m;

    /* renamed from: i */
    public final ArrayList f93735i = new ArrayList();

    /* renamed from: n */
    public final int f93737n = 4660;

    /* renamed from: o */
    public final int f93738o = 4661;

    /* renamed from: p */
    public final int f93739p = 10;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9s;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return ph5.q1.h(ph5.q1.h(setImportUIComponents, dw1.s.class), cw1.a.class);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != this.f93737n) {
            if (i16 == this.f93738o && i17 == -1 && intent != null && intent.getBooleanExtra("KeyNeedUpdateRank", false)) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                u2 u2Var = new u2(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(u2Var, 500L, false);
                return;
            }
            return;
        }
        if (i17 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        kotlin.jvm.internal.o.d(stringExtra);
        ArrayList arrayListP1 = x8.P1((String[]) wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null).toArray(new String[0]));
        if (arrayListP1 == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f93736m;
        if (r3Var != null) {
            r3Var.show();
        }
        this.f93734h = new tv1.h(arrayListP1, null);
        rg0.j1.n().f345592b.g(this.f93734h);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.c58);
        setBackBtn(new v2(this));
        addIconOptionMenu(0, R.raw.icons_outlined_add, new x2(this));
        rg0.j1.d().a(1043, this);
        rg0.j1.d().a(1777, this);
        rg0.j1.d().a(1758, this);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.lqa);
        this.f93731e = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        WxRecyclerView wxRecyclerView2 = this.f93731e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.exdevice.ui.ExdeviceFollowsUI$buildItemConverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new t2(this.this$0);
                }
            }, this.f93735i, false));
        }
        this.f93732f = new tv1.j(this, nt0.w1.s(), "", null);
        rg0.j1.d().g(this.f93732f);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        tv1.j jVar = this.f93732f;
        if (jVar != null) {
            rg0.j1.d().d(jVar);
        }
        tv1.n nVar = this.f93733g;
        if (nVar != null) {
            rg0.j1.d().d(nVar);
        }
        tv1.h hVar = this.f93734h;
        if (hVar != null) {
            rg0.j1.d().d(hVar);
        }
        rg0.j1.d().s(1043, this);
        rg0.j1.d().s(1777, this);
        rg0.j1.d().s(1758, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        androidx.recyclerview.widget.c2 adapter;
        ArrayList arrayList;
        androidx.recyclerview.widget.c2 adapter2;
        LinkedList linkedList;
        boolean zB = kotlin.jvm.internal.o.b(n1Var, this.f93732f);
        ArrayList arrayList2 = this.f93735i;
        int i18 = 0;
        if (zB) {
            if (i16 == 0 && i17 == 0) {
                arrayList2.clear();
                ah3 ah3Var = ((dw1.s) d05.z.f207384a.a(this).a(dw1.s.class)).f216831f;
                if (ah3Var != null && (linkedList = ah3Var.f394782q) != null) {
                    int i19 = 0;
                    for (Object obj : linkedList) {
                        int i26 = i19 + 1;
                        if (i19 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        dv2 dv2Var = (dv2) obj;
                        kotlin.jvm.internal.o.d(dv2Var);
                        arrayList2.add(new r2(this, i19, dv2Var));
                        i19 = i26;
                    }
                }
                ph5.g0.t(arrayList2, y2.f94182d);
                WxRecyclerView wxRecyclerView = this.f93731e;
                if (wxRecyclerView != null && (adapter2 = wxRecyclerView.getAdapter()) != null) {
                    adapter2.notifyDataSetChanged();
                }
                if (arrayList2.size() == 0) {
                    View viewFindViewById = findViewById(R.id.kci);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View viewFindViewById2 = findViewById(R.id.kci);
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                View viewFindViewById3 = findViewById(R.id.kci);
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f93736m;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            View viewFindViewById4 = findViewById(R.id.ilt);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/exdevice/ui/ExdeviceFollowsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f93732f = null;
            return;
        }
        if (kotlin.jvm.internal.o.b(n1Var, this.f93733g)) {
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f93736m;
                if (r3Var2 != null) {
                    r3Var2.dismiss();
                }
                tv1.n nVar = this.f93733g;
                if (nVar != null) {
                    List recentLikeUser = nVar.f367203h;
                    kotlin.jvm.internal.o.f(recentLikeUser, "recentLikeUser");
                    List mWechatSportFollows = nVar.f367201f;
                    kotlin.jvm.internal.o.f(mWechatSportFollows, "mWechatSportFollows");
                    List mMyFollows = nVar.f367202g;
                    kotlin.jvm.internal.o.f(mMyFollows, "mMyFollows");
                    Intent intent = new Intent();
                    String strC1 = x8.c1(recentLikeUser, ",");
                    intent.putExtra("wechat_sport_contact", x8.c1(mWechatSportFollows, ","));
                    intent.putExtra("wechat_sport_recent_like", strC1);
                    String strC12 = x8.c1(mMyFollows, ",");
                    intent.putExtra("titile", getString(R.string.c24));
                    intent.putExtra("list_type", 12);
                    int i27 = this.f93739p;
                    intent.putExtra("max_limit_num", i27);
                    intent.putExtra("too_many_member_tip_string", getString(R.string.c25, Integer.valueOf(i27)));
                    intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(2, 4, 1, 131072, 128, 64, 16384));
                    intent.putExtra("always_select_contact", strC12);
                    oq4.l.v(this, ".ui.contact.SelectContactUI", intent, this.f93737n);
                }
            }
            this.f93733g = null;
            return;
        }
        if (kotlin.jvm.internal.o.b(n1Var, this.f93734h)) {
            if (i16 == 0 && i17 == 0) {
                int size = arrayList2.size();
                tv1.h hVar = this.f93734h;
                if (hVar != null && (arrayList = hVar.f367163g) != null) {
                    if (!(!arrayList.isEmpty())) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        for (Object obj2 : arrayList) {
                            int i28 = i18 + 1;
                            if (i18 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            dv2 dv2Var2 = (dv2) obj2;
                            kotlin.jvm.internal.o.d(dv2Var2);
                            arrayList2.add(new r2(this, size + i18, dv2Var2));
                            i18 = i28;
                        }
                    }
                }
                ph5.g0.t(arrayList2, z2.f94190d);
                WxRecyclerView wxRecyclerView2 = this.f93731e;
                if (wxRecyclerView2 != null && (adapter = wxRecyclerView2.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f93736m;
            if (r3Var3 != null) {
                r3Var3.dismiss();
            }
            this.f93734h = null;
        }
    }
}
