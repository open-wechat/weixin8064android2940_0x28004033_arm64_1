package com.tencent.mm.plugin.repairer.ui.demo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import fl3.l6;
import fl3.m6;
import fl3.n6;
import ia0.f1;
import ja0.k0;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import p64.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/RepairerTextStatusShowConfigUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class RepairerTextStatusShowConfigUI extends BaseMvvmActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cg9;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        ((f1) ((k0) n0.c(k0.class))).getClass();
        JSONObject json = i.a().d().toJSON();
        Object obj = json.get("key");
        ((TextView) findViewById(R.id.onr)).setText("\u5f53\u524d\u72b6\u6001\u914d\u7f6ekey:" + obj);
        ((TextView) findViewById(R.id.olv)).setText(json.toString());
        Button button = (Button) findViewById(R.id.re8);
        if (button != null) {
            button.setOnClickListener(new l6(this));
        }
        Button button2 = (Button) findViewById(R.id.f40187re4);
        if (button2 != null) {
            button2.setOnClickListener(new m6(this));
        }
        Button button3 = (Button) findViewById(R.id.f40188re5);
        if (button3 != null) {
            button3.setOnClickListener(new n6(this));
        }
    }
}
