package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ll5;
import wq4.ml5;
import wq4.ur;

/* loaded from: classes13.dex */
public class CardIndexUI extends CardBaseUI {
    public TextView A;
    public ImageView B;
    public LinearLayout C;
    public long D = 0;
    public int E = -1;

    /* renamed from: x, reason: collision with root package name */
    public View f89492x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f89493y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f89494z;

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public BaseAdapter K6() {
        return 3 == this.E ? new j4(this, L6()) : new k(this, L6());
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public gm1.r L6() {
        int i16 = this.E;
        return 1 == i16 ? gm1.r.MEMBER_CARD_TYPE : 3 == i16 ? ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_HOME_PAGE_HAS_LOAD_NEW_ENTRANCE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue() ? gm1.r.GENERAL_WITHOUT_INVOICE_TYPE : gm1.r.GENERAL_TYPE : gm1.r.NORMAL_TYPE;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void M6() {
        int i16 = this.E;
        if (1 == i16) {
            setMMTitle(R.string.f46780au2);
        } else if (3 == i16) {
            setMMTitle(R.string.f46791aw3);
        } else {
            setMMTitle(R.string.aub);
        }
        this.f89494z = (TextView) findViewById(R.id.kby);
        this.A = (TextView) findViewById(R.id.kbz);
        this.B = (ImageView) findViewById(R.id.kbw);
        this.f89492x = findViewById(R.id.b9v);
        this.f89493y = (TextView) findViewById(R.id.b9w);
        this.C = (LinearLayout) findViewById(R.id.kbx);
        View view = this.f89492x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardIndexUI", "initBaseUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardIndexUI", "initBaseUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.A.setVisibility(0);
        this.f89494z.setVisibility(0);
        this.B.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams.topMargin = com.tencent.mm.sdk.platformtools.j.d(this, 100.0f);
        this.C.setLayoutParams(layoutParams);
        int i17 = this.E;
        if (1 == i17) {
            this.A.setText(getString(R.string.atp));
            this.f89494z.setText(getString(R.string.ato));
        } else if (3 == i17) {
            this.A.setText(getString(R.string.atw));
            this.f89494z.setText(getString(R.string.atv));
        } else {
            this.A.setText(getString(R.string.auq));
            this.f89494z.setText(getString(R.string.f46785av2));
        }
        if (this.E == 3) {
            this.f89261e.setEmptyView(null);
            this.f89263g.setVisibility(8);
        }
        this.f89493y.setOnClickListener(new o2(this));
        if (this.E == 3 && ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_HOME_PAGE_HAS_LOAD_NEW_ENTRANCE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardIndexUI", "has load new entrance", null);
            String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_HOME_PAGE_SECOND_ENTRANCE_STRING_SYNC, null);
            if (x8.K0(str)) {
                return;
            }
            try {
                ml5 ml5Var = new ml5();
                ml5Var.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                c7(ml5Var.f405008d);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CardIndexUI", e16, "", new Object[0]);
            }
        }
    }

    public final void c7(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ll5 ll5Var = (ll5) it.next();
                if (ll5Var.f404205d == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardIndexUI", "should update new invoice", null);
                    LinkedList<ur> linkedList = ll5Var.f404206e;
                    this.f89265i.removeAllViews();
                    this.f89265i.setPadding(0, 0, 0, 0);
                    if (linkedList != null && !linkedList.isEmpty()) {
                        int i16 = 0;
                        for (ur urVar : linkedList) {
                            View viewInflate = View.inflate(getContext(), R.layout.f44433qe, null);
                            CdnImageView cdnImageView = (CdnImageView) viewInflate.findViewById(R.id.byp);
                            TextView textView = (TextView) viewInflate.findViewById(R.id.byr);
                            TextView textView2 = (TextView) viewInflate.findViewById(R.id.byo);
                            cdnImageView.setUrl(urVar.f411890e);
                            textView.setText(urVar.f411889d);
                            textView2.setText(urVar.f411891f);
                            if (urVar.f411892g > 0) {
                                viewInflate.setOnClickListener(new p2(this, urVar));
                            }
                            this.f89265i.addView(viewInflate);
                            if (i16 == 0) {
                                this.f89265i.setPadding(0, is4.a.b(this, 13), 0, 0);
                            } else {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewInflate.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.topMargin = is4.a.b(this, 6);
                                    viewInflate.setLayoutParams(layoutParams);
                                }
                            }
                            i16++;
                        }
                    }
                }
            }
        }
        if (this.f89265i.getChildCount() == 0 && this.f89262f.getCount() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardIndexUI", "show empty view", null);
            this.f89263g.setVisibility(0);
            this.f89261e.setVisibility(8);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardIndexUI", "hide empty view", null);
            this.f89263g.setVisibility(8);
            this.f89261e.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        if (getIntent() != null) {
            this.E = getIntent().getIntExtra("key_card_type", -1);
        }
        super.initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardIndexUI", "oncreate", null);
        this.D = System.currentTimeMillis();
        initView();
        rg0.j1.n().f345592b.a(1054, this);
        gm1.t0.aa().a(1);
        int i16 = gm1.t0.ya().f231664c;
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().e(262152, 266256) || i16 > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardPackageListView", 0, "", "", 1, 0, "", 0, "");
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardPackageListView", 0, "", "", 0, 0, "", 0, "");
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.n().f345592b.s(1054, this);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13219, "CardPackageListView", 0, "", "", Long.valueOf(System.currentTimeMillis() - this.D));
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ml5 ml5Var;
        super.onSceneEnd(i16, i17, str, n1Var);
        if (i16 == 0 && i17 == 0 && (n1Var instanceof gm1.k0)) {
            gm1.k0 k0Var = (gm1.k0) n1Var;
            if (k0Var.f254457f) {
                BaseAdapter baseAdapter = this.f89262f;
                if (baseAdapter instanceof k) {
                    ((k) baseAdapter).r(false);
                    ((k) this.f89262f).r(true);
                    ((k) this.f89262f).q();
                }
            }
            if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_HOME_PAGE_HAS_LOAD_NEW_ENTRANCE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue() || (ml5Var = k0Var.f254459h) == null) {
                return;
            }
            c7(ml5Var.f405008d);
            BaseAdapter baseAdapter2 = this.f89262f;
            if (baseAdapter2 instanceof k) {
                ((k) baseAdapter2).r(false);
                ((k) this.f89262f).r(true);
                ((k) this.f89262f).q();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
