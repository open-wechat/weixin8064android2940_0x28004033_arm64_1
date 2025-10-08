package com.tencent.mm.ui.halfscreen;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.b;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import j15.f;
import kotlin.Metadata;
import oh5.g;
import oh5.h;
import oh5.n;
import oh5.o;
import p55.d;
import qo4.l1;
import tw4.a;

@a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/HalfScreenTransparentActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public class HalfScreenTransparentActivity extends MMActivity {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f195642h;

    /* renamed from: e, reason: collision with root package name */
    public MMHalfScreenDialogFragment f195643e;

    /* renamed from: f, reason: collision with root package name */
    public final g f195644f = h.a(new f(this));

    /* renamed from: g, reason: collision with root package name */
    public boolean f195645g;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        o oVar = null;
        m2.j("MMHalfScreen.TransparentActivity", "finish() called hasCalledFinished:" + this.f195645g, null);
        f195642h = false;
        MMHalfScreenDialogFragment mMHalfScreenDialogFragment = this.f195643e;
        if (mMHalfScreenDialogFragment != null) {
            Dialog dialog = mMHalfScreenDialogFragment.getDialog();
            m2.j("MMHalfScreen.TransparentActivity", "finish() called isDialogShowing:%s", Boolean.valueOf(dialog != null ? dialog.isShowing() : false));
            Dialog dialog2 = mMHalfScreenDialogFragment.getDialog();
            if (dialog2 != null ? dialog2.isShowing() : false) {
                mMHalfScreenDialogFragment.dismiss();
                return;
            }
        }
        if (this.f195645g) {
            return;
        }
        this.f195645g = true;
        if (t45.a.f361449d) {
            o oVar2 = new o(Integer.valueOf(t45.a.f361446a), t45.a.f361447b, Integer.valueOf(t45.a.f361448c));
            t45.a.f361446a = 0;
            t45.a.f361447b = null;
            t45.a.f361448c = -1;
            t45.a.f361449d = false;
            oVar = oVar2;
        }
        if (oVar != null) {
            setResult(((Number) oVar.f319915d).intValue(), (Intent) oVar.f319916e);
        }
        if (this.f195643e != null) {
            super.finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        try {
            return ((l15.a) ((n) this.f195644f).getValue()).o();
        } catch (Throwable th6) {
            m2.n("MMHalfScreen.TransparentActivity", th6, "getForceOrientation err", new Object[0]);
            return -1;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        g gVar = this.f195644f;
        if (((l15.a) ((n) gVar).getValue()).r()) {
            View decorView = getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            decorView.setSystemUiVisibility(1792);
            getWindow().setNavigationBarColor(0);
        }
        if (((l15.a) ((n) gVar).getValue()).p()) {
            View decorView2 = getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView2, "getDecorView(...)");
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 2 | 4);
        }
        getContentView().post(new j15.g(this));
        f195642h = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        f195642h = false;
        super.onDestroy();
    }
}
