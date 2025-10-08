package r93;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponentActivity;
import rg0.j1;
import wq4.dg4;
import wq4.gx6;
import wq4.r30;
import wq4.yf4;
import xb0.d4;
import yb0.k3;

/* loaded from: classes6.dex */
public final class v0 extends h93.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // h93.h
    public void B3(Object obj) {
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(animateData, "animateData");
        gx6 gx6Var = new gx6();
        try {
            gx6Var.parseFrom(info.field_data);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        s93.d.b(intent, gx6Var);
        int integer = gx6Var.getInteger(19);
        r30 r30Var = new r30();
        r30Var.set(3, com.tencent.mm.app.z.f51272c);
        r30Var.set(0, animateData);
        if (view != null) {
            z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((y80.e) eVar).getClass();
            if ((context instanceof UIComponentActivity ? (vo3.a) d05.z.f207384a.a((AppCompatActivity) context).a(vo3.a.class) : null) != null) {
                z80.e eVar2 = (z80.e) bv4.n0.c(z80.e.class);
                Context context2 = view.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                dg4 dg4Var = (dg4) ((y80.e) eVar2).aa(context2, 5);
                r30Var.set(1, dg4Var != null ? dg4Var.getString(0) : null);
            }
        }
        intent.putExtra("rawUrl", gx6Var.getString(1));
        intent.putExtra("convertActivityFromTranslucent", false);
        intent.putExtra("key_multi_task_common_info", r30Var.toByteArray());
        intent.putExtra("float_ball_key", info.field_id);
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        intent.putExtra("nextAnimIn", R.anim.f34630bc);
        intent.putExtra("currentAnimOut", 0);
        intent.putExtra("minimize_secene", 0);
        intent.putExtra("webpageTitle", gx6Var.getString(4));
        if (integer > -1) {
            boolean z16 = integer == 5;
            int integer2 = gx6Var.getInteger(13);
            int integer3 = gx6Var.getInteger(14);
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            if (p1.e(integer2)) {
                if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).M(getActivity(), gx6Var.getString(1), integer, z16, integer2, integer3, intent)) {
                    m2.j("MicroMsg.WebMultiTaskUIC", "openWebPage, use fast Load", null);
                    return;
                }
            }
        }
        oq4.l.j(getActivity(), "webview", ".ui.tools.WebViewUI", intent, null);
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174149d.remove(info.field_id);
    }

    @Override // h93.h
    public void D3(MultiTaskInfo info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        info.field_showData.getString(1);
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a.f(info);
    }

    @Override // h93.h
    public void F3() {
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 2;
    }

    @Override // h93.h
    public void G3() {
    }

    @Override // h93.h
    public void I3(MultiTaskInfo info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        info.field_showData.getString(1);
        gx6 gx6Var = new gx6();
        try {
            gx6Var.parseFrom(info.field_data);
            int integer = gx6Var.getInteger(19);
            String string = gx6Var.getString(1);
            if (integer > -1 && !x8.K0(string)) {
                int integer2 = gx6Var.getInteger(13);
                info.field_showData.getString(1);
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).d(string, integer, integer2, new Object[0]);
            }
            ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
            com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a.e(info);
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebMultiTaskUIC", "WebMultiTaskData parse fail", th6);
        }
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return super.getLayoutId();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
