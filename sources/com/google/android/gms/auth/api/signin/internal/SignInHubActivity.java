package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.y;
import androidx.loader.content.e;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInApi;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.lang.reflect.Modifier;
import t0.o;
import t4.a;
import t4.b;
import t4.c;
import t4.d;
import t4.f;
import t4.g;

/* loaded from: classes11.dex */
public class SignInHubActivity extends FragmentActivity {
    private static boolean zzfg;
    private boolean zzfh = false;
    private SignInConfiguration zzfi;
    private boolean zzfj;
    private int zzfk;
    private Intent zzfl;

    public class zzd implements a {
        private zzd() {
        }

        @Override // t4.a
        public final e onCreateLoader(int i16, Bundle bundle) {
            return new zzf(SignInHubActivity.this, GoogleApiClient.getAllClients());
        }

        @Override // t4.a
        public final /* synthetic */ void onLoadFinished(e eVar, Object obj) {
            SignInHubActivity signInHubActivity = SignInHubActivity.this;
            signInHubActivity.setResult(signInHubActivity.zzfk, SignInHubActivity.this.zzfl);
            SignInHubActivity.this.finish();
        }

        @Override // t4.a
        public final void onLoaderReset(e eVar) {
        }
    }

    private final void zzu() {
        b supportLoaderManager = getSupportLoaderManager();
        zzd zzdVar = new zzd();
        g gVar = (g) supportLoaderManager;
        f fVar = gVar.f360739b;
        if (fVar.f360737e) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        o oVar = fVar.f360736d;
        c cVar = (c) oVar.e(0, null);
        y yVar = gVar.f360738a;
        if (cVar == null) {
            try {
                fVar.f360737e = true;
                e eVarOnCreateLoader = zzdVar.onCreateLoader(0, null);
                if (eVarOnCreateLoader == null) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
                }
                if (eVarOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(eVarOnCreateLoader.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + eVarOnCreateLoader);
                }
                c cVar2 = new c(0, null, eVarOnCreateLoader, null);
                oVar.g(0, cVar2);
                fVar.f360737e = false;
                d dVar = new d(cVar2.f360728f, zzdVar);
                cVar2.observe(yVar, dVar);
                d dVar2 = cVar2.f360730h;
                if (dVar2 != null) {
                    cVar2.removeObserver(dVar2);
                }
                cVar2.f360729g = yVar;
                cVar2.f360730h = dVar;
            } catch (Throwable th6) {
                fVar.f360737e = false;
                throw th6;
            }
        } else {
            d dVar3 = new d(cVar.f360728f, zzdVar);
            cVar.observe(yVar, dVar3);
            d dVar4 = cVar.f360730h;
            if (dVar4 != null) {
                cVar.removeObserver(dVar4);
            }
            cVar.f360729g = yVar;
            cVar.f360730h = dVar3;
        }
        zzfg = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (this.zzfh) {
            return;
        }
        setResult(0);
        if (i16 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
            if (signInAccount != null && signInAccount.getGoogleSignInAccount() != null) {
                GoogleSignInAccount googleSignInAccount = signInAccount.getGoogleSignInAccount();
                zzq.zze(this).zzd(this.zzfi.zzt(), googleSignInAccount);
                intent.removeExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.zzfj = true;
                this.zzfk = i17;
                this.zzfl = intent;
                zzu();
                return;
            }
            if (intent.hasExtra(OpenSDKTool4Assistant.EXTRA_ERROR_CODE)) {
                zzd(intent.getIntExtra(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, 8));
                return;
            }
        }
        zzd(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            zzd(GoogleSignInStatusCodes.SIGN_IN_FAILED);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            String strValueOf = String.valueOf(intent.getAction());
            if (strValueOf.length() != 0) {
                "Unknown action: ".concat(strValueOf);
            }
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) intent.getBundleExtra("config").getParcelable("config");
        this.zzfi = signInConfiguration;
        if (signInConfiguration == null) {
            setResult(0);
            finish();
            return;
        }
        if (!(bundle == null)) {
            boolean z16 = bundle.getBoolean("signingInGoogleApiClients");
            this.zzfj = z16;
            if (z16) {
                this.zzfk = bundle.getInt("signInResultCode");
                this.zzfl = (Intent) bundle.getParcelable("signInResultData");
                zzu();
                return;
            }
            return;
        }
        if (zzfg) {
            setResult(0);
            zzd(GoogleSignInStatusCodes.SIGN_IN_CURRENTLY_IN_PROGRESS);
            return;
        }
        zzfg = true;
        Intent intent2 = new Intent(action);
        intent2.setPackage(action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") ? "com.google.android.gms" : getPackageName());
        intent2.putExtra("config", this.zzfi);
        try {
            startActivityForResult(intent2, 40962);
        } catch (ActivityNotFoundException unused) {
            this.zzfh = true;
            zzd(17);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.zzfj);
        if (this.zzfj) {
            bundle.putInt("signInResultCode", this.zzfk);
            bundle.putParcelable("signInResultData", this.zzfl);
        }
    }

    private final void zzd(int i16) {
        Status status = new Status(i16);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        zzfg = false;
    }
}
