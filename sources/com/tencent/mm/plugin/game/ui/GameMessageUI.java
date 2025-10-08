package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ic;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class GameMessageUI extends GameCenterActivity implements AdapterView.OnItemClickListener, com.tencent.mm.modelbase.u0 {

    /* renamed from: x */
    public static final /* synthetic */ int f132499x = 0;

    /* renamed from: i */
    public ListView f132500i;

    /* renamed from: m */
    public b5 f132501m;

    /* renamed from: n */
    public TextView f132502n;

    /* renamed from: o */
    public View f132503o;

    /* renamed from: p */
    public int f132504p;

    /* renamed from: t */
    public long f132508t;

    /* renamed from: u */
    public DialogInterface.OnClickListener f132509u;

    /* renamed from: v */
    public DialogInterface.OnClickListener f132510v;

    /* renamed from: q */
    public boolean f132505q = false;

    /* renamed from: r */
    public int f132506r = 0;

    /* renamed from: s */
    public String f132507s = "";

    /* renamed from: w */
    public final AbsListView.OnScrollListener f132511w = new k5(this);

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public String K6() {
        return null;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public String L6() {
        return null;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int M6() {
        return 13;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int N6() {
        return this.f132504p;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int O6() {
        return 1300;
    }

    public final void Q6(int i16) {
        if (this.f132502n == null) {
            this.f132502n = (TextView) findViewById(R.id.gnn);
        }
        this.f132502n.setVisibility(i16);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bh6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.fnq);
        setBackBtn(new f5(this));
        addTextOptionMenu(0, getString(R.string.sl), new i5(this));
        this.f132504p = getIntent().getIntExtra("game_report_from_scene", 0);
        ListView listView = (ListView) findViewById(R.id.gno);
        this.f132500i = listView;
        listView.setOnItemClickListener(this);
        if (this.f132506r > 20) {
            if (getSharedPreferences("game_center_pref", 0).getBoolean("show_message_tips", true)) {
                View viewInflate = View.inflate(this, R.layout.bhc, null);
                this.f132503o = viewInflate;
                viewInflate.setOnClickListener(new l5(this));
                this.f132500i.addHeaderView(this.f132503o);
                View view = this.f132503o;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameMessageUI", "enableTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/game/ui/GameMessageUI", "enableTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                getSharedPreferences("game_center_pref", 0).edit().putBoolean("show_message_tips", false).apply();
            } else {
                View view2 = this.f132503o;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameMessageUI", "enableTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/game/ui/GameMessageUI", "enableTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        com.tencent.mm.plugin.game.model.e1 e1Var = new com.tencent.mm.plugin.game.model.e1();
        e1Var.U2 = true;
        b5 b5Var = new b5(this, e1Var, this.f132504p, this.f132508t);
        this.f132501m = b5Var;
        b5Var.r(true);
        Q6(8);
        this.f132501m.f196428h = new j5(this);
        this.f132500i.setOnScrollListener(this.f132511w);
        this.f132500i.setAdapter((ListAdapter) this.f132501m);
        ListView listView2 = this.f132500i;
        b5 b5Var2 = this.f132501m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageAdapter", "init position:%d", Integer.valueOf(b5Var2.f132622y));
        if (b5Var2.f132622y > b5Var2.getCount() - 1) {
            b5Var2.f132622y = b5Var2.getCount() - 1;
        }
        listView2.setSelection(b5Var2.f132622y);
        com.tencent.mm.game.report.l.d(getContext(), 13, 1300, 0, 1, 0, null, this.f132504p, 0, null, null, null);
    }

    @Override // com.tencent.mm.plugin.game.ui.GameCenterActivity, com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(573, this);
        this.f132506r = getIntent().getIntExtra("game_unread_msg_count", 0);
        this.f132507s = getIntent().getStringExtra("game_manage_url");
        long longExtra = getIntent().getLongExtra("game_msg_ui_from_msgid", 0L);
        this.f132508t = longExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageUI", "init msgId:%d", Long.valueOf(longExtra));
        initView();
        ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().e();
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        b5 b5Var = this.f132501m;
        if (b5Var != null) {
            b5Var.c();
        }
        rg0.j1.d().s(573, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageStorage", "clearMessageStorage: [%b], [%s]", Boolean.valueOf(((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().execSQL("GameRawMessage", "delete from GameRawMessage where createTime < (select createTime from GameRawMessage order by createTime desc limit 100000,1)")), "delete from GameRawMessage where createTime < (select createTime from GameRawMessage order by createTime desc limit 100000,1)");
        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().H2();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameMessageUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        com.tencent.mm.plugin.game.model.e1 e1Var = (com.tencent.mm.plugin.game.model.e1) adapterView.getAdapter().getItem(i16);
        if (e1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageUI", "get message null: position:[%d]", Integer.valueOf(i16));
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        e1Var.y0();
        String strA = com.tencent.mm.game.report.l.a(null, null, e1Var.N2, null);
        int i17 = e1Var.field_msgType;
        if (i17 == 100) {
            if (!x8.K0(e1Var.f131858q2)) {
                com.tencent.mm.plugin.game.model.r0 r0Var = (com.tencent.mm.plugin.game.model.r0) e1Var.Z1.get(e1Var.f131858q2);
                if (r0Var == null) {
                    ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                    return;
                } else {
                    int iA = com.tencent.mm.plugin.game.model.g1.a(this, e1Var, r0Var, e1Var.field_appId, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
                    if (iA != 0) {
                        com.tencent.mm.game.report.l.d(getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 4, iA, 0, e1Var.field_appId, this.f132504p, e1Var.L2, e1Var.field_gameMsgId, e1Var.M2, strA);
                    }
                }
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        int i18 = e1Var.S2;
        int iO = 3;
        if (i18 == 0) {
            if (i17 == 2 || i17 == 5) {
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                String str = e1Var.field_appId;
                ((cs.c) i0Var).getClass();
                if (com.tencent.mm.pluginsdk.model.app.w.q(this, str)) {
                    com.tencent.mm.plugin.game.model.f.j(this, e1Var.field_appId);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putCharSequence("game_app_id", e1Var.field_appId);
                    bundle.putInt("game_report_from_scene", com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
                    iO = aw2.f.o(this, e1Var.field_appId, null, bundle, 0);
                }
                com.tencent.mm.game.report.l.d(getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 4, iO, 0, e1Var.field_appId, this.f132504p, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, strA);
            } else if (i17 != 6) {
                if ((i17 == 10 || i17 == 11) && !x8.K0(e1Var.O1)) {
                    com.tencent.mm.game.report.l.d(getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 4, aw2.f.v(this, e1Var.O1, null, null), 0, e1Var.field_appId, this.f132504p, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, strA);
                }
            } else if (!x8.K0(e1Var.f131853l2)) {
                com.tencent.mm.game.report.l.d(getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 4, aw2.f.v(this, e1Var.f131853l2, null, null), 0, e1Var.field_appId, this.f132504p, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, strA);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i18 != 1) {
            if (i18 == 2) {
                ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                String str2 = e1Var.field_appId;
                ((cs.c) i0Var2).getClass();
                if (com.tencent.mm.pluginsdk.model.app.w.q(this, str2)) {
                    com.tencent.mm.plugin.game.model.f.j(this, e1Var.field_appId);
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putCharSequence("game_app_id", e1Var.field_appId);
                    bundle2.putInt("game_report_from_scene", com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
                    iO = aw2.f.o(this, e1Var.field_appId, null, bundle2, 0);
                }
                com.tencent.mm.game.report.l.d(getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 4, iO, 0, e1Var.field_appId, this.f132504p, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, strA);
            } else if (i18 != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageUI", "unknowed jumptype : " + e1Var.S2, null);
            } else if (x8.K0(e1Var.T2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageUI", "jumpurl is null", null);
            } else {
                com.tencent.mm.game.report.l.d(getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 4, aw2.f.v(this, e1Var.T2, null, null), 0, e1Var.field_appId, this.f132504p, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, strA);
            }
        } else if (x8.K0(e1Var.field_appId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageUI", "appid is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putCharSequence("game_app_id", e1Var.field_appId);
            bundle3.putInt("game_report_from_scene", com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX);
            com.tencent.mm.game.report.l.d(getContext(), 13, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, 4, aw2.f.o(this, e1Var.field_appId, null, bundle3, 0), 0, e1Var.field_appId, this.f132504p, e1Var.field_msgType, e1Var.field_gameMsgId, e1Var.M2, strA);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameMessageUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().H2();
        finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        View view;
        super.onResume();
        this.f132501m.notifyDataSetChanged();
        if (!this.f132505q || (view = this.f132503o) == null) {
            return;
        }
        this.f132500i.removeHeaderView(view);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageUI", "onSceneEnd: errType:[%d], errCode:[%d], type:[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(n1Var.getType()));
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() == 573) {
                Q6(8);
                this.f132501m.onNotifyChange(null, null);
                return;
            }
            return;
        }
        if (this.f132501m.getCount() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageUI", "has local message, do not show error tips", null);
            return;
        }
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        if (ic.a(this, i16, i17, str, 4)) {
            return;
        }
        co.a.makeText(this, getString(R.string.fma, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
    }
}
