package com.tencent.mm.plugin.palm.ui;

import ae3.g;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import be3.c0;
import be3.d0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.a;
import tw4.e1;
import us4.m;
import wk5.h0;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/palm/ui/PalmPrintFrontUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-face_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class PalmPrintFrontUI extends VASActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f144064i = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f144065e;

    /* renamed from: f, reason: collision with root package name */
    public String f144066f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f144067g;

    /* renamed from: h, reason: collision with root package name */
    public String f144068h = "";

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object L6(com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof be3.z
            if (r0 == 0) goto L16
            r0 = r6
            be3.z r0 = (be3.z) r0
            int r1 = r0.f14824f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f14824f = r1
            goto L1b
        L16:
            be3.z r0 = new be3.z
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r5 = r0.f14822d
            uh5.a r6 = uh5.a.f373049d
            int r1 = r0.f14824f
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)
            goto L81
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            ae3.r r5 = ae3.s.f2735b
            r0.f14824f = r3
            java.lang.String r5 = r5.b()
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.c0 r3 = iw1.c0.clicfg_android_palm_print_ignore_local_res
            r4 = 0
            oy1.e r1 = (oy1.e) r1
            boolean r1 = r1.Na(r3, r4)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "[checkResource] ignoreLocalRes\uff1a "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r4 = "\uff0c targetPath: "
            r3.append(r4)
            r3.append(r5)
            r4 = 32
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "MicroMsg.PalmPrintSdkManager"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r2)
            com.tencent.mm.plugin.facedetect.e.aa()
            kotlinx.coroutines.o0 r3 = kotlinx.coroutines.p1.f293216c
            ae3.q r4 = new ae3.q
            r4.<init>(r1, r5, r2)
            java.lang.Object r5 = kotlinx.coroutines.l.g(r3, r4, r0)
            if (r5 != r6) goto L81
            goto Lae
        L81:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L8c
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            goto Lae
        L8c:
            ae3.r r5 = ae3.s.f2735b     // Catch: java.lang.Exception -> L94
            r5.e()     // Catch: java.lang.Exception -> L94
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto Lae
        L94:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "[doCheckSdkResource] load so crash "
            r6.<init>(r0)
            java.lang.String r5 = r5.getMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = "MicroMsg.PalmPrintCameraSettingUIC"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r5, r2)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI.L6(com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6(java.lang.String r11, java.lang.Integer r12) {
        /*
            r10 = this;
            ae3.t r0 = ae3.t.f2739a
            java.lang.String r1 = "checkonlineopenpalmserviceauth"
            r0.d(r1)
            zd3.b r0 = new zd3.b
            ae3.r r1 = ae3.s.f2735b
            java.lang.String r1 = r1.c()
            java.lang.String r2 = "config.ini"
            java.lang.String r5 = com.tencent.youtu.YTBizPalmRegister.getFullVersion(r1, r2)
            int r1 = tq4.lf.f366626g
            java.lang.String r6 = com.tencent.mm.sdk.platformtools.a0.a(r10, r1)
            java.lang.String r1 = r10.f144068h
            java.lang.String r2 = "1"
            boolean r2 = kotlin.jvm.internal.o.b(r1, r2)
            r3 = 2
            r4 = 1
            r7 = 3
            if (r2 == 0) goto L2a
            r1 = r7
            goto L35
        L2a:
            java.lang.String r2 = "2"
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)
            if (r1 == 0) goto L34
            r1 = r3
            goto L35
        L34:
            r1 = r4
        L35:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.k2.f(r10)
            if (r2 == 0) goto L75
            int r8 = r2.hashCode()
            r9 = 115861276(0x6e7e71c, float:8.7232127E-35)
            if (r8 == r9) goto L69
            r4 = 115861428(0x6e7e7b4, float:8.7233E-35)
            if (r8 == r4) goto L5f
            r3 = 115861812(0x6e7e934, float:8.7235204E-35)
            if (r8 == r3) goto L53
            goto L75
        L53:
            java.lang.String r3 = "zh_TW"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5d
            goto L75
        L5d:
            r3 = r7
            goto L76
        L5f:
            java.lang.String r4 = "zh_HK"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L76
            goto L75
        L69:
            java.lang.String r3 = "zh_CN"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L73
            goto L75
        L73:
            r3 = r4
            goto L76
        L75:
            r3 = 4
        L76:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            r2 = r0
            r3 = r11
            r4 = r12
            r7 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            ma5.g r12 = r0.j()
            r12.m(r10)
            be3.a0 r0 = new be3.a0
            r0.<init>(r11, r10)
            r12.K(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI.M6(java.lang.String, java.lang.Integer):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        f0 f0Var;
        m2.j("MicroMsg.palmPrintFrontUI", "[onActivityResult] :" + i17 + " , (-1 is ok)", null);
        if (i16 == this.f144065e) {
            if (intent != null) {
                m2.j("MicroMsg.palmPrintFrontUI", "[onActivityResult] has result data", null);
                setResult(-1, intent);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.palmPrintFrontUI", "[onActivityResult] no result data, default cancel", null);
                Intent intent2 = new Intent();
                intent2.putExtra("palm_error_code", 1);
                intent2.putExtra("palm_error_msg", "cancel");
                setResult(-1, intent2);
            }
        } else {
            m2.j("MicroMsg.palmPrintFrontUI", "[onActivityResult] wrong result code", null);
            Intent intent3 = new Intent();
            intent3.putExtra("palm_error_code", 1);
            intent3.putExtra("palm_error_msg", "cancel");
            setResult(-1, intent3);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.palmPrintFrontUI", "[onBackPressed]", null);
        Intent intent = new Intent();
        intent.putExtra("palm_error_code", 1);
        intent.putExtra("palm_error_msg", "cancel");
        setResult(-1, intent);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        b supportActionBar;
        super.onCreate(bundle);
        setTheme(R.style.f49921m2);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (getSupportActionBar() != null && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.o();
        }
        setRequestedOrientation(1);
        this.f144065e = getIntent().getIntExtra("requese_code", 0);
        String stringExtra = getIntent().getStringExtra("sessionid");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f144066f = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("palmSideLimit");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f144068h = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("palmCaptureMode");
        String str = stringExtra3 != null ? stringExtra3 : "";
        int iG = h0.g(str);
        if (iG == null) {
            m2.j("MicroMsg.palmPrintFrontUI", "[onCreate] paras palmCaptureModeStr: " + str + " to int failed, defVal: 1", null);
            iG = 1;
        }
        this.f144067g = iG;
        x0 x0VarB = m.b(this);
        o0 o0Var = p1.f293214a;
        l.d(x0VarB, b0.f293133a, null, new be3.b0(this, null), 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) throws NoSuchAlgorithmException {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (grantResults.length == 0) {
            m2.e("MicroMsg.palmPrintFrontUI", "[onRequestPermissionsResult] grantResults length 0. requestCode\uff1a " + i16 + ", tid: " + Thread.currentThread().getId(), null);
            g gVar = g.f2712a;
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            gVar.i(context, CodecError.RESET_CODECEXCEPTION, "ERR_PALM_CAMERA_PERSSION_CHECK", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            return;
        }
        m2.j("MicroMsg.palmPrintFrontUI", "[onRequestPermissionsResult] requestCode : " + i16 + ", grantResults: " + grantResults[0] + " tid : " + Thread.currentThread().getId(), null);
        if (i16 == 16) {
            if (grantResults[0] != 0) {
                e1.k(getContext(), R.string.hh8, R.string.hht, R.string.g6z, R.string.f46319sg, false, new c0(this), new d0(this));
            } else {
                m2.j("MicroMsg.palmPrintFrontUI", "[onRequestPermissionsResult] camera permission check success", null);
                M6(this.f144066f, this.f144067g);
            }
        }
    }
}
