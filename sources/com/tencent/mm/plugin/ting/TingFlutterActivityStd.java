package com.tencent.mm.plugin.ting;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/TingFlutterActivityStd;", "Lcom/tencent/mm/plugin/ting/TingFlutterActivity;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class TingFlutterActivityStd extends TingFlutterActivity {
    public final String C = "MicroMsg.TingFlutterActivityStd#" + hashCode();
    public String D;

    @Override // com.tencent.mm.plugin.ting.TingFlutterActivity
    /* renamed from: R6, reason: from getter */
    public String getC() {
        return this.C;
    }

    @Override // com.tencent.mm.plugin.ting.TingFlutterActivity, com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.D = getIntent().getStringExtra("ROUTER_NAME");
        m2.j(this.C, "onCreate, routerName: " + this.D, null);
    }
}
