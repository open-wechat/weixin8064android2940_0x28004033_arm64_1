package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/SnsSpringUploadUI;", "Lcom/tencent/mm/plugin/sns/ui/SnsUploadUI;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsSpringUploadUI extends SnsUploadUI {

    /* renamed from: s1, reason: collision with root package name */
    public final String f157633s1 = "MicroMsg.SnsSpringUploadUI";

    public SnsSpringUploadUI() {
        oh5.h.a(new eo(this));
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsUploadUI
    public void Y6(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        super.Y6(bundle);
        getIntent().putExtra("is_spring", true);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.otq);
        if (relativeLayout != null) {
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        Intent resultData = getResultData();
        if (resultData == null) {
            resultData = new Intent();
        }
        resultData.putExtra("is_spring", this.H);
        setResult(getResultCode(), resultData);
        super.finish();
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsUploadUI
    public void i7() {
        SnsMethodCalculate.markStartTimeMs("updateNavState", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        enableOptionMenu(l7());
        SnsMethodCalculate.markEndTimeMs("updateNavState", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
    }

    public final boolean l7() {
        SnsMethodCalculate.markStartTimeMs("checkCurrentEnableSend", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        z4 z4Var = this.f157811v;
        boolean z16 = true;
        boolean z17 = z4Var != null && z4Var.f();
        String string = this.f157795g.getText().toString();
        boolean zO = y6.o(string);
        string.length();
        if (!z17 && !zO) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("checkCurrentEnableSend", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    @Override // com.tencent.mm.plugin.sns.ui.SnsUploadUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r6, int r7, android.content.Intent r8) {
        /*
            r5 = this;
            java.lang.String r0 = "onActivityResult"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            super.onActivityResult(r6, r7, r8)
            com.tencent.mm.plugin.sns.ui.z4 r6 = r5.f157811v
            boolean r7 = r6 instanceof com.tencent.mm.plugin.sns.ui.o7
            r8 = 0
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.SnsUploadConfigView"
            if (r7 != 0) goto L44
            boolean r7 = r6 instanceof com.tencent.mm.plugin.sns.ui.i6
            if (r7 == 0) goto L27
            java.lang.String r7 = "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.NewSightWidget"
            kotlin.jvm.internal.o.e(r6, r7)
            com.tencent.mm.plugin.sns.ui.i6 r6 = (com.tencent.mm.plugin.sns.ui.i6) r6
            boolean r6 = r6.f()
            if (r6 != 0) goto L27
            goto L44
        L27:
            com.tencent.mm.plugin.sns.ui.SnsUploadConfigView r6 = r5.f157805q
            r6.getClass()
            java.lang.String r7 = "setSyncGone"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r2)
            android.widget.ImageView r3 = r6.f157781d
            r4 = 8
            r3.setVisibility(r4)
            android.widget.ImageView r3 = r6.f157782e
            r3.setVisibility(r4)
            r6.f157786i = r8
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r2)
            goto L5f
        L44:
            com.tencent.mm.plugin.sns.ui.SnsUploadConfigView r6 = r5.f157805q
            r6.getClass()
            java.lang.String r7 = "showQzone"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r2)
            boolean r3 = r6.f157783f
            if (r3 == 0) goto L5c
            boolean r3 = r6.f157784g
            if (r3 == 0) goto L5c
            android.widget.ImageView r6 = r6.f157781d
            r6.setVisibility(r8)
        L5c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r2)
        L5f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsUploadUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        super.onCreate(bundle);
        this.f157795g.addTextChangedListener(new fo(this));
        Intent intent = getIntent();
        kx3.h[] hVarArr = kx3.h.f294509d;
        com.tencent.mm.sdk.platformtools.m2.j(this.f157633s1, "onCreate: springFeedType=" + intent.getIntExtra("spring_feed_type", 0), null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsUploadUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("setMMTitle", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        kx3.g gVar = kx3.g.f294502d;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super.setMMTitle(gVar.m(context));
        SnsMethodCalculate.markEndTimeMs("setMMTitle", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(String str) {
        SnsMethodCalculate.markStartTimeMs("setMMTitle", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
        kx3.g gVar = kx3.g.f294502d;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super.setMMTitle(gVar.m(context));
        SnsMethodCalculate.markEndTimeMs("setMMTitle", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI");
    }
}
