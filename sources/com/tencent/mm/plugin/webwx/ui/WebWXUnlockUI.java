package com.tencent.mm.plugin.webwx.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

@tw4.a(3)
/* loaded from: classes6.dex */
public class WebWXUnlockUI extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a_p;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("deviceName");
            int intExtra = getIntent().getIntExtra("lockDevice", 0);
            String stringExtra2 = getIntent().getStringExtra("uuid");
            String stringExtra3 = getIntent().getStringExtra("unlockTitle");
            WeImageView weImageView = (WeImageView) findViewById(R.id.f40689cx1);
            TextView textView = (TextView) findViewById(R.id.f42926m00);
            TextView textView2 = (TextView) findViewById(R.id.lzq);
            if (stringExtra3 != null) {
                textView.setText(stringExtra3);
            } else if (intExtra == 2 || intExtra == 37) {
                weImageView.setImageResource(R.raw.connect_pc_locked);
                textView.setText(R.string.l87);
            } else if (intExtra == 1 || intExtra == 38) {
                weImageView.setImageResource(R.raw.connect_mac_locked);
                textView.setText(R.string.l86);
            } else {
                weImageView.setImageResource(R.raw.connect_pc_locked);
                textView.setText(R.string.n3m);
            }
            TextView textView3 = (TextView) findViewById(R.id.oso);
            View viewFindViewById = findViewById(R.id.u3b);
            n0 n0Var = new n0(this, textView3, intExtra, stringExtra2);
            textView3.setOnClickListener(n0Var);
            viewFindViewById.setOnClickListener(n0Var);
            oj.p0(textView.getPaint());
            textView2.setText(getString(R.string.f49412l85, stringExtra.trim()));
        }
        setBackBtn(new l0(this), R.raw.actionbar_icon_close_black);
    }
}
