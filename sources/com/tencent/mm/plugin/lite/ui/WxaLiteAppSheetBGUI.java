package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/ui/WxaLiteAppSheetBGUI;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class WxaLiteAppSheetBGUI extends AppCompatActivity {

    /* renamed from: e, reason: collision with root package name */
    public final String f135702e = "MicroMsg.WxaLiteAppLiteUI";

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34568k, R.anim.f34569l);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return a3.f181964e;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        setResult(i17, intent);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            android.content.Intent r6 = r5.getIntent()
            java.lang.String r0 = "bundle"
            android.os.Bundle r6 = r6.getBundleExtra(r0)
            java.lang.String r0 = "halfScreenConfig"
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L1b
            boolean r3 = r6.containsKey(r0)
            if (r3 != r1) goto L1b
            r3 = r1
            goto L1c
        L1b:
            r3 = r2
        L1c:
            if (r3 == 0) goto L25
            android.os.Parcelable r6 = r6.getParcelable(r0)
            com.tencent.mm.plugin.lite.api.LiteAppHalfScreenConfig r6 = (com.tencent.mm.plugin.lite.api.LiteAppHalfScreenConfig) r6
            goto L26
        L25:
            r6 = 0
        L26:
            r0 = 2131497439(0x7f0c11df, float:1.8618471E38)
            r5.setContentView(r0)
            if (r6 == 0) goto L34
            boolean r6 = r6.f134921h
            if (r6 != r1) goto L34
            r6 = r1
            goto L35
        L34:
            r6 = r2
        L35:
            if (r6 == 0) goto L9e
            r6 = 2131311107(0x7f093a03, float:1.8240545E38)
            android.view.View r6 = r5.findViewById(r6)
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r5.findViewById(r0)
            android.view.View r0 = r0.getRootView()
            if (r0 == 0) goto L4d
            r3 = r1
            goto L4e
        L4d:
            r3 = r2
        L4e:
            if (r3 == 0) goto L78
            if (r6 == 0) goto L53
            goto L54
        L53:
            r1 = r2
        L54:
            if (r1 == 0) goto L78
            r0.setBackgroundColor(r2)
            r6.setBackgroundColor(r2)
            android.view.Window r6 = r5.getWindow()
            r6.setStatusBarColor(r2)
            android.view.Window r6 = r5.getWindow()
            r6.setNavigationBarColor(r2)
            android.view.Window r6 = r5.getWindow()
            android.view.View r6 = r6.getDecorView()
            r0 = 1280(0x500, float:1.794E-42)
            r6.setSystemUiVisibility(r0)
            goto L9e
        L78:
            java.lang.String r1 = r5.f135702e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "rootView:"
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "contentView:"
            r3.<init>(r4)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r6)
        L9e:
            android.content.Intent r6 = r5.getIntent()
            r6.setFlags(r2)
            android.content.Intent r6 = r5.getIntent()
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.Class<com.tencent.mm.plugin.lite.ui.WxaLiteAppSheetUI> r1 = com.tencent.mm.plugin.lite.ui.WxaLiteAppSheetUI.class
            r6.setClass(r0, r1)
            android.content.Intent r6 = r5.getIntent()
            r5.startActivityForResult(r6, r2)
            android.content.res.Resources r6 = com.tencent.mm.sdk.platformtools.a3.f181964e
            boolean r6 = com.tencent.mm.ui.oj.E(r6)
            com.tencent.mm.plugin.lite.LiteAppCenter.updateDarkMode(r6)
            float r6 = com.tencent.mm.plugin.lite.LiteAppCenter.fontScale
            com.tencent.mm.plugin.lite.LiteAppCenter.updateFontScale(r6)
            r6 = 2130771983(0x7f01000f, float:1.7147072E38)
            r0 = 2130771984(0x7f010010, float:1.7147074E38)
            r5.overridePendingTransition(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.ui.WxaLiteAppSheetBGUI.onCreate(android.os.Bundle):void");
    }
}
