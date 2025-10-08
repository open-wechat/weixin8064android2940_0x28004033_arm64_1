package com.tencent.mm.plugin.game.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.game.widget.TextProgressBar;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class GameDetailUI2 extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f132314p = 0;

    /* renamed from: h, reason: collision with root package name */
    public View f132318h;

    /* renamed from: i, reason: collision with root package name */
    public View f132319i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f132320m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f132321n;

    /* renamed from: e, reason: collision with root package name */
    public String f132315e = null;

    /* renamed from: f, reason: collision with root package name */
    public final int f132316f = 18;

    /* renamed from: g, reason: collision with root package name */
    public int f132317g = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f132322o = false;

    public final void K6() {
        String stringExtra = getIntent().getStringExtra("jump_game_center");
        if (!x8.K0(stringExtra) && stringExtra.equals("jump_game_center")) {
            Intent intent = new Intent(this, (Class<?>) GameCenterUI.class);
            intent.putExtra("jump_find_more_friends", "jump_find_more_friends");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameDetailUI2", "backToGameCenterUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/game/ui/GameDetailUI2", "backToGameCenterUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bfa;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.flx);
        setBackBtn(new r2(this));
        ((TextProgressBar) findViewById(R.id.go7)).setTextSize(this.f132316f);
        this.f132318h = findViewById(R.id.gjr);
        this.f132319i = findViewById(R.id.gjy);
        TextView textView = (TextView) findViewById(R.id.gjl);
        this.f132320m = textView;
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new s2(this));
        TextView textView2 = (TextView) findViewById(R.id.gjn);
        this.f132321n = textView2;
        textView2.setOnClickListener(new t2(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDetailUI2", "requestCode = %d, resultCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1) {
            if (i16 == 2) {
                if (i17 == -1 && !x8.K0(intent.getStringExtra("Select_Conv_User"))) {
                    throw null;
                }
            } else if (i16 != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameDetailUI2", "error request code", null);
            } else if (i17 == -1) {
                com.tencent.mm.game.report.l.f(getContext(), 12, 1207, 2, 15, this.f132315e, this.f132317g, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameDetailUI2", "account not ready", null);
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("game_app_id");
        this.f132315e = stringExtra;
        if (x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameDetailUI2", "appid is null or nill", null);
            finish();
        } else {
            this.f132317g = getIntent().getIntExtra("game_report_from_scene", 0);
        }
        initView();
        rg0.j1.d().a(1217, this);
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = this.f132315e;
        ((cs.c) i0Var).getClass();
        rg0.j1.d().g(new com.tencent.mm.plugin.game.model.c3(strD, this.f132315e, com.tencent.mm.pluginsdk.model.app.w.q(this, str), true));
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        rg0.j1.d().s(1217, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        K6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            return;
        }
        ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        if (ic.a(this, i16, i17, str, 4)) {
            return;
        }
        co.a.makeText(this, getString(R.string.fna, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
    }
}
