package com.tencent.mm.feature.ecs.ui;

import android.content.Intent;
import android.os.Bundle;
import bz.d;
import bz.f;
import bz.h;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Metadata;
import oh5.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/feature/ecs/ui/EcsGiftFlutterUI;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "<init>", "()V", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class EcsGiftFlutterUI extends MMFlutterViewActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        h hVarA = h.f18670b.a(this);
        m2.j("MicroMsg.EcsActivityHelper", "requestCode:" + i16 + " size:" + hVarA.a().size(), null);
        Iterator it = hVarA.a().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.a(i16, i17, intent)) {
                hVarA.a().remove(dVar);
            }
        }
        hVarA.a().size();
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.l_);
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(0);
        m2.j("MicroMsg.EcsGiftFlutterUI", "EcsGiftFlutterUI, " + hashCode() + " on create", null);
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.EcsGiftFlutterUI", "EcsGiftFlutterUI, " + hashCode() + " destroy", null);
        f fVar = h.f18670b;
        ((WeakHashMap) ((n) h.f18671c).getValue()).remove(this);
    }
}
