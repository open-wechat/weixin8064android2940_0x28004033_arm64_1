package com.tencent.mm.plugin.rtos.ui;

import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import um3.a;
import um3.b;
import um3.c;
import um3.d;
import um3.e;
import um3.f;
import um3.g;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RepairerRtosWatchUI extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.che;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", "onCreate", null);
        Button button = (Button) findViewById(R.id.bxm);
        if (button != null) {
            button.setOnClickListener(a.f374336d);
        }
        Button button2 = (Button) findViewById(R.id.f40420by1);
        if (button2 != null) {
            button2.setOnClickListener(b.f374338d);
        }
        Button button3 = (Button) findViewById(R.id.o2v);
        if (button3 != null) {
            button3.setOnClickListener(c.f374340d);
        }
        Button button4 = (Button) findViewById(R.id.m9r);
        if (button4 != null) {
            button4.setOnClickListener(d.f374342d);
        }
        Button button5 = (Button) findViewById(R.id.f41639gr3);
        if (button5 != null) {
            button5.setOnClickListener(e.f374344d);
        }
        Button button6 = (Button) findViewById(R.id.bxx);
        if (button6 != null) {
            button6.setOnClickListener(f.f374346d);
        }
        Button button7 = (Button) findViewById(R.id.bxu);
        if (button7 != null) {
            button7.setOnClickListener(g.f374348d);
        }
    }
}
