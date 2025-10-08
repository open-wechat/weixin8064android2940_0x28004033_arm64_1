package com.tencent.mm.plugin.topstory.ui.home;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.w6;
import pp2.ka;
import wq4.u24;
import wq4.v24;

/* loaded from: classes9.dex */
public final class d1 extends ob3.a {

    /* renamed from: d */
    public final String f164974d;

    /* renamed from: e */
    public int f164975e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164974d = "TopStoryLongVideoUIC";
    }

    public final void I3(FrameLayout curLayout) {
        kotlin.jvm.internal.o.g(curLayout, "curLayout");
        xe2.f fVar = (xe2.f) ((ka) bv4.n0.c(ka.class));
        fVar.getClass();
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0 i0Var = fVar.f422872f;
        if (i0Var != null) {
            curLayout.setBackgroundColor(curLayout.getContext().getResources().getColor(R.color.BW_93, null));
            View view = i0Var.f114012f;
            if (view == null) {
                we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "handleAddLongVideoView curLayout:" + curLayout.hashCode() + " longVideoView is null!");
                return;
            }
            ViewParent parent = view.getParent();
            if (kotlin.jvm.internal.o.b(parent, curLayout)) {
                we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "handleAddLongVideoView parent is ok, do nothing");
                return;
            }
            if (parent != null) {
                View view2 = i0Var.f114012f;
                ViewParent parent2 = view2 != null ? view2.getParent() : null;
                ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup != null) {
                    viewGroup.removeView(i0Var.f114012f);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "handleAddLongVideoView remove longvideo from oldParent", null);
            }
            curLayout.addView(i0Var.f114012f, new FrameLayout.LayoutParams(-1, -1));
            we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "handleAddLongVideoView add longvideo view");
        }
    }

    public final void J3(int i16) {
        if (i16 != this.f164975e) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f164974d, "initPageEnterType from " + this.f164975e + " to " + i16 + '!', null);
        }
        this.f164975e = i16;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        ((ka) bv4.n0.c(ka.class)).getClass();
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onBeforeFinishAfterTransition() {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        ((ka) bv4.n0.c(ka.class)).getClass();
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).ma(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        boolean z16;
        boolean z17;
        ka kaVar = (ka) bv4.n0.c(ka.class);
        AppCompatActivity context = getActivity();
        xe2.f fVar = (xe2.f) kaVar;
        fVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        boolean z18 = true;
        we2.u0.f391427b = !we2.u0.f391426a.k();
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.R5;
        we2.u0.f391428c = ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue();
        ((o32.g) ((oh5.n) a20.N5).getValue()).j();
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        we2.u0.f391429d = ((Number) ((o32.g) ((oh5.n) a20.S5).getValue()).p()).intValue() == 1;
        we2.u0.f391430e = ((Number) ((o32.g) ((oh5.n) a20.X5).getValue()).p()).intValue() == 1;
        fVar.ya(fVar.ga());
        u24 u24Var = ((to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class)).f366396g;
        if (((Boolean) a20Var.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            StringBuilder sb6 = new StringBuilder("get longVideoInfoInPorcess=");
            v24 v24Var = (v24) u24Var.getCustom(0);
            sb6.append(v24Var != null ? v24Var.getString(0) : null);
            sb6.append(", longVideoInfoInTabLifecycle=");
            v24 v24Var2 = (v24) fVar.f422871e.getCustom(0);
            sb6.append(v24Var2 != null ? v24Var2.getString(0) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MegaVideo.TopStoryMegaVideoService", sb6.toString(), null);
        }
        kotlin.jvm.internal.o.g(u24Var, "<this>");
        u24 u24Var2 = new u24();
        v24 v24Var3 = new v24();
        v24 v24Var4 = (v24) u24Var.getCustom(0);
        v24Var3.set(0, v24Var4 != null ? v24Var4.getString(0) : null);
        v24 v24Var5 = (v24) u24Var.getCustom(0);
        v24Var3.set(1, v24Var5 != null ? v24Var5.getString(1) : null);
        v24 v24Var6 = (v24) u24Var.getCustom(0);
        v24Var3.set(2, v24Var6 != null ? v24Var6.getString(2) : null);
        u24Var2.set(0, v24Var3);
        fVar.sa(u24Var2);
        int i16 = fVar.f422870d;
        if (i16 != 1 && i16 != 2) {
            z18 = false;
        }
        if (z18) {
            fVar.f422872f = new com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0(context, i16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MegaVideo.TopStoryMegaVideoService", "init but switch disable!", null);
        }
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onInterceptFinish() {
        ((ka) bv4.n0.c(ka.class)).getClass();
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).getClass();
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).getClass();
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPostDestroyed() {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        jz jzVar;
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.i0 i0Var = ((xe2.f) ((ka) bv4.n0.c(ka.class))).f422872f;
        if (i0Var != null) {
            Activity context = i0Var.f114010d;
            kotlin.jvm.internal.o.g(context, "context");
            if (context instanceof MMFragmentActivity) {
                jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
            } else {
                jzVar = null;
            }
            if (jzVar != null) {
                jzVar.onPreDestroyed();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).onResume();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).onStart();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).onStop();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        ((ka) bv4.n0.c(ka.class)).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        ((xe2.f) ((ka) bv4.n0.c(ka.class))).getClass();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        ((ka) bv4.n0.c(ka.class)).getClass();
    }
}
