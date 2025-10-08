package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class GameDetailRankLikedUI extends MMActivity {

    /* renamed from: h */
    public static final /* synthetic */ int f132310h = 0;

    /* renamed from: e */
    public ListView f132311e;

    /* renamed from: f */
    public q2 f132312f;

    /* renamed from: g */
    public Dialog f132313g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bfj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.flv);
        setBackBtn(new n2(this));
        this.f132311e = (ListView) findViewById(R.id.gkn);
        q2 q2Var = new q2(this);
        this.f132312f = q2Var;
        this.f132311e.setAdapter((ListAdapter) q2Var);
        Dialog dialogE = aw2.f.e(getContext());
        this.f132313g = dialogE;
        dialogE.show();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        String stringExtra = getIntent().getStringExtra("extra_appdi");
        if (x8.K0(stringExtra)) {
            finish();
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vv2.q2();
        lVar.f66575b = new vv2.r2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getuplist";
        lVar.f66577d = 1331;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((vv2.q2) oVarA.f66620a.f66594a).f386698d = stringExtra;
        com.tencent.mm.modelbase.c3.d(oVarA, new o2(this), false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
    }
}
