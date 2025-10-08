package com.tencent.mm.plugin.forcenotify.ui;

import android.os.Bundle;
import android.widget.Button;
import as2.k;
import as2.l;
import as2.n;
import as2.q;
import as2.r;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.Metadata;
import tw4.a;
import tw4.e1;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/forcenotify/ui/ForceNotifyAcceptUIOld;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-force-notify_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ForceNotifyAcceptUIOld extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final String f129136e = "MicroMsg.ForceNotifyAcceptUI";

    /* renamed from: f, reason: collision with root package name */
    public final q3 f129137f = new q3("MicroMsg.ForceNotifyAcceptUI");

    /* renamed from: g, reason: collision with root package name */
    public r3 f129138g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bb8;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().addFlags(6815872);
        super.onCreate(bundle);
        fullScreenNoTitleBar(true);
        setBackBtn(new k(this));
        r3 r3VarP = e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, false, l.f8953d);
        this.f129138g = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString("data") : null;
        if (string == null) {
            finish();
            return;
        }
        this.f129137f.post(new n(string, this));
        ((Button) findViewById(R.id.f39074bn)).setOnClickListener(new q(this, string));
        ((Button) findViewById(R.id.b5d)).setOnClickListener(new r(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r3 r3Var = this.f129138g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
