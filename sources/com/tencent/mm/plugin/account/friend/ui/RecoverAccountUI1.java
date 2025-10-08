package com.tencent.mm.plugin.account.friend.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import rg0.j1;
import rz0.c1;
import sz0.t0;
import sz0.v0;
import tw4.a;
import tw4.e1;
import wq4.ug;

@a(3)
/* loaded from: classes7.dex */
public class RecoverAccountUI1 extends MMActivity implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public r3 f68939e;

    /* renamed from: f, reason: collision with root package name */
    public String f68940f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdd;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.f35332c));
        setBackBtn(new t0(this), R.raw.icons_filled_close);
        ((Button) findViewById(R.id.kao)).setOnClickListener(new sz0.u0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f68940f = getIntent().getStringExtra("key_qrcode_string");
        initView();
        j1.d().a(870, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(870, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.RecoverAccountUI1", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        r3 r3Var = this.f68939e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            if (x8.K0(str)) {
                str = getString(R.string.f46362to);
            }
            e1.D(this, str, "", getString(R.string.f46425vi), false, new v0(this, i16, i17));
        } else {
            Intent intent = new Intent();
            c1 c1Var = (c1) n1Var;
            intent.putExtra("key_session_id", ((ug) c1Var.f350888d.f66621b.f66604a).f411584d);
            intent.putExtra("key_old_username", ((ug) c1Var.f350888d.f66621b.f66604a).f411585e);
            startActivity(RecoverFriendUI.class, intent);
            finish();
        }
    }
}
