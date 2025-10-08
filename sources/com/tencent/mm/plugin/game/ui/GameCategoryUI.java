package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class GameCategoryUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public ListView f132256e;

    /* renamed from: f */
    public d4 f132257f;

    /* renamed from: g */
    public View f132258g;

    /* renamed from: h */
    public Dialog f132259h;

    /* renamed from: o */
    public int f132263o;

    /* renamed from: p */
    public int f132264p;

    /* renamed from: q */
    public String f132265q;

    /* renamed from: i */
    public boolean f132260i = false;

    /* renamed from: m */
    public int f132261m = 0;

    /* renamed from: n */
    public boolean f132262n = false;

    /* renamed from: r */
    public int f132266r = 0;

    /* renamed from: s */
    public final b4 f132267s = new b4();

    /* renamed from: t */
    public final w4 f132268t = new d0(this);

    /* renamed from: u */
    public final AbsListView.OnScrollListener f132269u = new e0(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.be4;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.plugin.game.model.b bVar;
        com.tencent.mm.plugin.game.model.c0 c0Var;
        com.tencent.mm.plugin.game.model.c0 c0Var2;
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCategoryUI", "requestCode = %d, resultCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCategoryUI", "error request code", null);
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra("game_app_id") : null;
        if (i17 != 2) {
            if (i17 == 3 && !x8.K0(stringExtra)) {
                d4 d4Var = this.f132257f;
                d4Var.getClass();
                if (x8.K0(stringExtra)) {
                    return;
                }
                ConcurrentHashMap concurrentHashMap = d4Var.f133428q;
                if (concurrentHashMap.containsKey(stringExtra) && (c0Var2 = (com.tencent.mm.plugin.game.model.c0) concurrentHashMap.get(stringExtra)) != null) {
                    c0Var2.b();
                    return;
                }
                return;
            }
            return;
        }
        if (x8.K0(stringExtra)) {
            return;
        }
        d4 d4Var2 = this.f132257f;
        d4Var2.getClass();
        if (!x8.K0(stringExtra)) {
            ConcurrentHashMap concurrentHashMap2 = d4Var2.f133428q;
            if (concurrentHashMap2.containsKey(stringExtra) && (c0Var = (com.tencent.mm.plugin.game.model.c0) concurrentHashMap2.get(stringExtra)) != null) {
                c0Var.f131814c = 1;
            }
        }
        d4 d4Var3 = this.f132257f;
        int i18 = 0;
        while (true) {
            if (i18 >= d4Var3.f132913e.size()) {
                bVar = null;
                break;
            } else {
                if (((com.tencent.mm.plugin.game.model.b) d4Var3.f132913e.get(i18)).field_appId.equals(stringExtra)) {
                    bVar = (com.tencent.mm.plugin.game.model.b) d4Var3.f132913e.get(i18);
                    break;
                }
                i18++;
            }
        }
        if (bVar == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap3 = d4Var3.f133428q;
        if (concurrentHashMap3.containsKey(bVar.field_appId)) {
            d4Var3.f133430s.a(bVar, (com.tencent.mm.plugin.game.model.c0) concurrentHashMap3.get(bVar.field_appId));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameListAdapter", "No DownloadInfo found", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f132263o = getIntent().getIntExtra("extra_type", 0);
        this.f132264p = getIntent().getIntExtra("extra_category_id", 0);
        this.f132265q = getIntent().getStringExtra("extra_category_name");
        this.f132266r = getIntent().getIntExtra("game_report_from_scene", 0);
        rg0.j1.d().a(1220, this);
        setMMTitle(this.f132265q);
        setBackBtn(new b0(this));
        if (!x8.K0("")) {
            addIconOptionMenu(0, R.string.jzr, R.raw.actionbar_icon_dark_search, new c0(this));
        }
        ListView listView = (ListView) findViewById(R.id.gix);
        this.f132256e = listView;
        b4 b4Var = this.f132267s;
        listView.setOnItemClickListener(b4Var);
        b4Var.f132611d = this.f132266r;
        this.f132256e.setOnScrollListener(this.f132269u);
        d4 d4Var = new d4(this);
        this.f132257f = d4Var;
        d4Var.f133427p = this.f132266r;
        d4Var.f133431t = this.f132268t;
        View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.bgs, (ViewGroup) this.f132256e, false);
        this.f132258g = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameCategoryUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/game/ui/GameCategoryUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f132256e.addFooterView(this.f132258g);
        this.f132256e.setAdapter((ListAdapter) this.f132257f);
        Dialog dialogE = aw2.f.e(this);
        this.f132259h = dialogE;
        dialogE.show();
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        rg0.j1.d().g(new com.tencent.mm.plugin.game.model.g3(this.f132261m, 15, this.f132263o, this.f132264p));
        this.f132260i = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(1220, this);
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        this.f132257f.h();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCategoryUI", "errType: %d, errCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            rg0.j1.e().j(new g0(this, ((com.tencent.mm.plugin.game.model.g3) n1Var).f131886e.f66621b.f66604a));
        }
    }
}
