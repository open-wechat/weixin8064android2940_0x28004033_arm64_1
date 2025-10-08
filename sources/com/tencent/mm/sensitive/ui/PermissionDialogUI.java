package com.tencent.mm.sensitive.ui;

import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import eo.h;
import eu4.g;
import fu4.t;
import kotlin.Metadata;
import oh5.f0;
import tw4.a;
import wk5.i0;
import yt4.g0;
import yt4.h0;

@a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sensitive/ui/PermissionDialogUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "sensitive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PermissionDialogUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public static l f182708e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        h0 h0Var;
        g0 g0Var;
        f0 f0Var;
        super.onCreate(bundle);
        setRequestedOrientation(1);
        if (h.c(21)) {
            getWindow().setStatusBarColor(0);
        }
        String stringExtra = getIntent().getStringExtra("KEY_PERMISSION");
        if (stringExtra != null) {
            try {
                h0[] h0VarArrValues = h0.values();
                int length = h0VarArrValues.length;
                for (int i16 = 0; i16 < length; i16++) {
                    h0Var = h0VarArrValues[i16];
                    if (i0.n(h0Var.f439632d, stringExtra, true)) {
                        break;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            h0Var = null;
        } else {
            h0Var = null;
        }
        String stringExtra2 = getIntent().getStringExtra("KEY_BUSINESS");
        if (stringExtra2 != null) {
            try {
                g0[] g0VarArrValues = g0.values();
                int length2 = g0VarArrValues.length;
                for (int i17 = 0; i17 < length2; i17++) {
                    g0Var = g0VarArrValues[i17];
                    if (i0.n(g0Var.f439616d, stringExtra2, true)) {
                        break;
                    }
                }
            } catch (IllegalArgumentException unused2) {
            }
            g0Var = null;
        } else {
            g0Var = null;
        }
        if (h0Var == null || g0Var == null) {
            f0Var = null;
        } else {
            g.f224072a.c(h0Var, g0Var, null);
            t.f233727a.i(this, h0Var, g0Var, new fu4.a(this));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            f182708e = null;
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        l lVar = f182708e;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        f182708e = null;
    }
}
