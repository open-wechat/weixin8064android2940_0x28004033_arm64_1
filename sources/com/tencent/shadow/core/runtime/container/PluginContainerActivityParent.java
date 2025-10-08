package com.tencent.shadow.core.runtime.container;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.minigame.b0;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import db1.e;
import kotlin.jvm.internal.o;
import l31.t;
import nb1.m;
import uk.b;

/* loaded from: classes8.dex */
public class PluginContainerActivityParent extends VASActivity {
    private static final String TAG = "WVA.PluginContainerActivityParent";
    private volatile FrameLayout mContentView;
    private final Object mLock = new Object();
    private int mForceOrientation = -1;

    private FrameLayout createContentViewIfNeeded() {
        FrameLayout frameLayout;
        if (this.mContentView != null) {
            return this.mContentView;
        }
        synchronized (this.mLock) {
            if (this.mContentView == null) {
                this.mContentView = new FrameLayout(this);
            }
            frameLayout = this.mContentView;
        }
        return frameLayout;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return this.mForceOrientation;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isSupportNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str = "VAS.onCreate: " + this + "; " + getWindow().getCallback();
        int i16 = b.f373543a;
        m2.j(TAG, str, null);
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View provideCustomActivityContentView() {
        return createContentViewIfNeeded();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        int i16 = b.f373543a;
        m2.j(TAG, "VAS.setContentView: " + this, null);
        this.mContentView.removeAllViews();
        this.mContentView.addView(view, layoutParams);
    }

    public void setForceOrientation(int i16) {
        this.mForceOrientation = i16;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        String str = "VAS.setMMOrientation: " + getForceOrientation();
        int i16 = b.f373543a;
        m2.j(TAG, str, null);
        super.setMMOrientation();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        t tVar;
        int i17 = b.f373543a;
        m2.j(TAG, "VAS.setRequestedOrientation: " + i16, null);
        setForceOrientation(i16);
        k6 k6Var = b0.f64983b;
        if (k6Var == null || k6Var.q0() || k6Var.R) {
            m2.s("WVA.WVAActivityDelegate", "getRenderer but runtime is finishing", null);
            tVar = null;
        } else {
            h7 h7VarG2 = k6Var.g2();
            o.e(h7VarG2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.game.page.WAGamePageView");
            tVar = (t) ((l31.o) h7VarG2).Y0();
        }
        if (tVar == null) {
            m2.s("WVA.WVAActivityDelegate", "requestOrientationByAppBrand getRenderer is null", null);
            return;
        }
        e eVar = (e) tVar.s(e.class);
        m mVarD = m.d(i16);
        if (eVar != null) {
            eVar.f(mVarD.name());
        }
        if (eVar != null) {
            eVar.e(null);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        int i16 = b.f373543a;
        m2.j(TAG, "VAS.setContentView: " + this, null);
        setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }
}
