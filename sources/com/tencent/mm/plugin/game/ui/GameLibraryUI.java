package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.appbrand.jsapi.ic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class GameLibraryUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int K = 0;

    /* renamed from: e */
    public ListView f132469e;

    /* renamed from: f */
    public d4 f132470f;

    /* renamed from: g */
    public GameBannerView f132471g;

    /* renamed from: h */
    public GameLibraryCategoriesView f132472h;

    /* renamed from: i */
    public View f132473i;

    /* renamed from: m */
    public TextView f132474m;

    /* renamed from: n */
    public View f132475n;

    /* renamed from: o */
    public GameDropdownView f132476o;

    /* renamed from: p */
    public HashMap f132477p;

    /* renamed from: v */
    public View f132483v;

    /* renamed from: w */
    public View f132484w;

    /* renamed from: x */
    public Button f132485x;

    /* renamed from: z */
    public Dialog f132487z;

    /* renamed from: q */
    public int f132478q = 0;

    /* renamed from: r */
    public boolean f132479r = false;

    /* renamed from: s */
    public boolean f132480s = false;

    /* renamed from: t */
    public int f132481t = 0;

    /* renamed from: u */
    public boolean f132482u = true;

    /* renamed from: y */
    public boolean f132486y = false;
    public boolean A = true;
    public int B = 0;
    public final int C = ic.CTRL_INDEX;
    public int D = 0;
    public final b4 E = new b4();
    public final w4 F = new g4(this);
    public final View.OnClickListener G = new j4(this);
    public final View.OnClickListener H = new k4(this);
    public final j3 I = new l4(this);

    /* renamed from: J */
    public final AbsListView.OnScrollListener f132468J = new m4(this);

    public static void K6(GameLibraryUI gameLibraryUI, com.tencent.mm.plugin.game.model.y1 y1Var, boolean z16) {
        LinkedList<u> linkedList;
        LinkedList<c4> linkedList2;
        vv2.d4 d4Var;
        vv2.i4 i4Var;
        LinkedList linkedList3;
        gameLibraryUI.getClass();
        vv2.k2 k2Var = y1Var.f132101a;
        gameLibraryUI.f132482u = k2Var.f386552f;
        LinkedList linkedList4 = y1Var.f132103c;
        if (z16) {
            d4 d4Var2 = gameLibraryUI.f132470f;
            d4Var2.getClass();
            if (linkedList4 != null) {
                rg0.j1.e().j(new q4(d4Var2, linkedList4));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLibraryUI", "Appending list size: %d", Integer.valueOf(linkedList4.size()));
        } else {
            GameBannerView gameBannerView = gameLibraryUI.f132471g;
            vv2.u3 u3Var = k2Var.f386550d;
            Pair pair = null;
            if (u3Var == null || u3Var.f386812d == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBDataLibrary", "Has no banner", null);
                linkedList = null;
            } else {
                linkedList = new LinkedList<>();
                for (int i16 = 0; i16 < k2Var.f386550d.f386812d.size(); i16++) {
                    u uVar = new u();
                    vv2.d dVar = (vv2.d) k2Var.f386550d.f386812d.get(i16);
                    com.tencent.mm.plugin.game.model.b bVarA = com.tencent.mm.plugin.game.model.t1.a(dVar.f386322d);
                    if (bVarA != null) {
                        aw2.n.b(bVarA);
                        uVar.f133322a = bVarA;
                        uVar.f133323b = dVar.f386323e;
                        uVar.f133324c = dVar.f386324f;
                        linkedList.add(uVar);
                    }
                }
            }
            gameBannerView.setBannerList(linkedList);
            GameLibraryCategoriesView gameLibraryCategoriesView = gameLibraryUI.f132472h;
            vv2.k2 k2Var2 = y1Var.f132101a;
            vv2.u3 u3Var2 = k2Var2.f386550d;
            if (u3Var2 == null || u3Var2.f386814f == null) {
                linkedList2 = null;
            } else {
                linkedList2 = new LinkedList<>();
                Iterator it = k2Var2.f386550d.f386814f.iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    vv2.u uVar2 = (vv2.u) it.next();
                    c4 c4Var = new c4();
                    c4Var.f132639a = uVar2.f386792d;
                    c4Var.f132641c = uVar2.f386793e;
                    c4Var.f132642d = uVar2.f386795g;
                    c4Var.f132640b = uVar2.f386794f;
                    i17++;
                    c4Var.f132643e = i17;
                    linkedList2.add(c4Var);
                }
            }
            gameLibraryCategoriesView.setData(linkedList2);
            gameLibraryUI.f132472h.setSourceScene(gameLibraryUI.B);
            LinkedList linkedList5 = new LinkedList();
            LinkedList linkedList6 = y1Var.f132102b;
            linkedList5.addAll(linkedList6);
            linkedList5.addAll(linkedList4);
            d4 d4Var3 = gameLibraryUI.f132470f;
            d4Var3.getClass();
            ot4.d.b(new s4(d4Var3, linkedList5), "game_get_download_info");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLibraryUI", "Initial new game list size: %d, initial all game list size: %d", Integer.valueOf(linkedList6.size()), Integer.valueOf(linkedList4.size()));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            vv2.u3 u3Var3 = k2Var2.f386550d;
            if (u3Var3 != null && (linkedList3 = u3Var3.f386816h) != null) {
                Iterator it5 = linkedList3.iterator();
                while (it5.hasNext()) {
                    vv2.g5 g5Var = (vv2.g5) it5.next();
                    linkedHashMap.put(Integer.valueOf(g5Var.f386425d), g5Var.f386426e);
                }
            }
            gameLibraryUI.f132477p = linkedHashMap;
            LinkedList linkedList7 = new LinkedList();
            linkedList7.addAll(gameLibraryUI.f132477p.values());
            GameDropdownView gameDropdownView = gameLibraryUI.f132476o;
            LinkedList linkedList8 = new LinkedList();
            linkedList8.addAll(gameLibraryUI.f132477p.keySet());
            int iIndexOf = linkedList8.indexOf(Integer.valueOf(gameLibraryUI.f132478q));
            gameDropdownView.getClass();
            if (linkedList7.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDropdownView", "No menu item", null);
            } else {
                gameDropdownView.f132339f = linkedList7;
                int size = linkedList7.size() - 1;
                gameDropdownView.f132341h = size;
                if (iIndexOf < 0 || iIndexOf > size) {
                    gameDropdownView.f132340g = 0;
                } else {
                    gameDropdownView.f132340g = iIndexOf;
                }
                Context context = gameDropdownView.f132337d;
                LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
                ViewGroup viewGroup = (LinearLayout) layoutInflater.inflate(R.layout.bgm, (ViewGroup) null);
                for (int i18 = 0; i18 < linkedList7.size(); i18++) {
                    String str = (String) linkedList7.get(i18);
                    TextView textView = (TextView) layoutInflater.inflate(R.layout.bgn, viewGroup, false);
                    textView.setText(str);
                    textView.setOnClickListener(gameDropdownView.f132344n);
                    if (i18 == gameDropdownView.f132340g) {
                        textView.setTextColor(context.getResources().getColor(R.color.a0c));
                        gameDropdownView.setText(str);
                    }
                    viewGroup.addView(textView);
                }
                gameDropdownView.f132338e.setContentView(viewGroup);
                gameDropdownView.setVisibility(0);
            }
            vv2.u3 u3Var4 = k2Var2.f386550d;
            Pair pair2 = (u3Var4 == null || (i4Var = u3Var4.f386813e) == null) ? null : new Pair(i4Var.f386507f, i4Var.f386506e);
            if (pair2 == null || x8.K0((String) pair2.first) || x8.K0((String) pair2.second)) {
                gameLibraryUI.f132473i.setTag(null);
                gameLibraryUI.f132474m.setVisibility(8);
            } else {
                gameLibraryUI.f132473i.setTag(pair2.second);
                gameLibraryUI.f132474m.setVisibility(0);
                gameLibraryUI.f132474m.setText((CharSequence) pair2.first);
            }
            SparseArray sparseArray = new SparseArray();
            if (linkedList6.size() != 0) {
                sparseArray.put(0, gameLibraryUI.f132473i);
            }
            sparseArray.put(linkedList6.size(), gameLibraryUI.f132475n);
            d4 d4Var4 = gameLibraryUI.f132470f;
            d4Var4.f133429r = sparseArray;
            d4Var4.notifyDataSetChanged();
            vv2.u3 u3Var5 = k2Var2.f386550d;
            if (u3Var5 != null && (d4Var = u3Var5.f386815g) != null) {
                pair = new Pair(d4Var.f386340d, d4Var.f386341e);
            }
            if (pair != null) {
                gameLibraryUI.f132485x.setText((CharSequence) pair.first);
                gameLibraryUI.f132485x.setTag(pair.second);
                gameLibraryUI.f132486y = true;
            }
        }
        if (gameLibraryUI.f132482u || !gameLibraryUI.f132486y) {
            return;
        }
        View view = gameLibraryUI.f132484w;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryUI", "setData", "(Lcom/tencent/mm/plugin/game/model/GamePBDataLibrary;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/ui/GameLibraryUI", "setData", "(Lcom/tencent/mm/plugin/game/model/GamePBDataLibrary;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void L6() {
        LinkedList linkedListE = com.tencent.mm.plugin.game.model.f.e(this);
        int i16 = this.f132481t;
        rg0.j1.d().g(new com.tencent.mm.plugin.game.model.f3(i16, 15, linkedListE, this.f132478q, i16 == 0));
        this.f132480s = true;
    }

    public final void M6() {
        String stringExtra = getIntent().getStringExtra("jump_game_center");
        if (!x8.K0(stringExtra) && stringExtra.equals("jump_game_center")) {
            Intent intent = new Intent(this, (Class<?>) GameCenterUI.class);
            intent.putExtra("jump_find_more_friends", "jump_find_more_friends");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryUI", "backToGameCenterUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/game/ui/GameLibraryUI", "backToGameCenterUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bgj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.fms);
        setBackBtn(new e4(this));
        if (!x8.K0("")) {
            addIconOptionMenu(0, R.string.jzr, R.raw.actionbar_icon_dark_search, new f4(this));
        }
        ListView listView = (ListView) findViewById(R.id.gmt);
        this.f132469e = listView;
        b4 b4Var = this.E;
        listView.setOnItemClickListener(b4Var);
        b4Var.f132611d = this.B;
        this.f132469e.setOnScrollListener(this.f132468J);
        d4 d4Var = new d4(this);
        this.f132470f = d4Var;
        d4Var.f133427p = this.B;
        d4Var.f133431t = this.F;
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        View viewInflate = layoutInflater.inflate(R.layout.bgq, (ViewGroup) this.f132469e, false);
        GameBannerView gameBannerView = (GameBannerView) viewInflate.findViewById(R.id.gmx);
        this.f132471g = gameBannerView;
        gameBannerView.setSourceScene(this.B);
        this.f132469e.addHeaderView(viewInflate);
        this.D++;
        this.f132472h = (GameLibraryCategoriesView) layoutInflater.inflate(R.layout.bgl, (ViewGroup) this.f132469e, false);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.addView(this.f132472h);
        this.f132469e.addHeaderView(linearLayout);
        this.D++;
        View viewInflate2 = layoutInflater.inflate(R.layout.bgp, (ViewGroup) this.f132469e, false);
        this.f132473i = viewInflate2;
        viewInflate2.setOnClickListener(this.G);
        this.f132474m = (TextView) this.f132473i.findViewById(R.id.gmv);
        View viewInflate3 = layoutInflater.inflate(R.layout.bgk, (ViewGroup) this.f132469e, false);
        this.f132475n = viewInflate3;
        viewInflate3.setOnClickListener(null);
        GameDropdownView gameDropdownView = (GameDropdownView) this.f132475n.findViewById(R.id.gmp);
        this.f132476o = gameDropdownView;
        gameDropdownView.setAnchorView(this.f132475n);
        this.f132476o.setOnSelectionChangedListener(this.I);
        View viewInflate4 = layoutInflater.inflate(R.layout.bgs, (ViewGroup) this.f132469e, false);
        this.f132483v = viewInflate4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate4, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate4, "com/tencent/mm/plugin/game/ui/GameLibraryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.addView(this.f132483v);
        this.f132469e.addFooterView(linearLayout2);
        View viewInflate5 = layoutInflater.inflate(R.layout.bgo, (ViewGroup) this.f132469e, false);
        this.f132484w = viewInflate5;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewInflate5, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate5.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewInflate5, "com/tencent/mm/plugin/game/ui/GameLibraryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Button button = (Button) this.f132484w.findViewById(R.id.gmu);
        this.f132485x = button;
        button.setOnClickListener(this.H);
        this.f132469e.addFooterView(this.f132484w);
        this.f132469e.setAdapter((ListAdapter) this.f132470f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLibraryUI", "requestCode = %d, resultCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLibraryUI", "error request code", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLibraryUI", "account not ready", null);
            finish();
            return;
        }
        boolean z16 = false;
        this.B = getIntent().getIntExtra("game_report_from_scene", 0);
        rg0.j1.d().a(1218, this);
        initView();
        byte[] bArrO0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().O0("pb_library");
        if (bArrO0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLibraryUI", "No cache found", null);
        } else {
            rg0.j1.e().j(new i4(this, bArrO0));
            z16 = true;
        }
        if (!z16) {
            Dialog dialogE = aw2.f.e(this);
            this.f132487z = dialogE;
            dialogE.show();
        }
        L6();
        com.tencent.mm.game.report.l.c(this, 11, 1100, 0, 1, this.B, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLibraryUI", "onDestroy", null);
        super.onDestroy();
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        rg0.j1.d().s(1218, this);
        this.f132470f.h();
        GameBannerView gameBannerView = this.f132471g;
        if (gameBannerView != null) {
            gameBannerView.f132232m.d();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        M6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.sdk.platformtools.e4 e4Var;
        super.onPause();
        GameBannerView gameBannerView = this.f132471g;
        if (gameBannerView == null || (e4Var = gameBannerView.f132232m) == null) {
            return;
        }
        e4Var.d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBannerView", "Auto scroll stopped", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        GameBannerView gameBannerView;
        com.tencent.mm.sdk.platformtools.e4 e4Var;
        super.onResume();
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLibraryUI", "account not ready", null);
            return;
        }
        this.f132470f.notifyDataSetChanged();
        if (!this.A && (gameBannerView = this.f132471g) != null && (e4Var = gameBannerView.f132232m) != null && e4Var.e() && gameBannerView.f132231i.size() > 1) {
            e4Var.c(5000L, 5000L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBannerView", "Auto scroll restarted", null);
        }
        if (this.A) {
            this.A = false;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() != 1218) {
                return;
            }
            rg0.j1.e().j(new o4(this, ((com.tencent.mm.plugin.game.model.f3) n1Var).f131878e.f66621b.f66604a));
            return;
        }
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        if (!com.tencent.mm.ui.ic.a(this, i16, i17, str, 4)) {
            co.a.makeText(this, getString(R.string.fna, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        }
        Dialog dialog = this.f132487z;
        if (dialog != null) {
            dialog.cancel();
        }
    }
}
