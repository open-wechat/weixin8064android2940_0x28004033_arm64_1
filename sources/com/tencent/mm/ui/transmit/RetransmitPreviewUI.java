package com.tencent.mm.ui.transmit;

import android.os.Bundle;
import android.widget.TextView;
import b45.p2;
import com.tencent.mm.R;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class RetransmitPreviewUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f197613e = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44632vz;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        this.f197613e = getIntent().getStringExtra("Retr_Msg_content");
        TextView textView = (TextView) findViewById(R.id.ghb);
        w1 w1VarGa = w1.ga();
        getContext();
        textView.setText(w1VarGa.sa(this.f197613e, true));
        setBackBtn(new p2(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
