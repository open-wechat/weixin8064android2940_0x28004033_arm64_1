package com.tencent.mm.plugin.textstatus.ui;

import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/FlutterTextStatusTransparentActivity;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FlutterTextStatusTransparentActivity extends MMFlutterViewActivity {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f163498v = 0;

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        setTheme(R.style.f49893la);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().setFlags(TPMediaCodecProfileLevel.HEVCMainTierLevel62, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        getWindow().setFlags(512, 512);
        getWindow().setFormat(-3);
        getWindow().getDecorView().setBackgroundColor(is4.a.d(this, R.color.a9e));
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
    }
}
