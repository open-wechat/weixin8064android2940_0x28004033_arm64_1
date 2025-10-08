package com.tencent.mm.plugin.audio;

import android.os.Bundle;
import bd0.b1;
import bv4.n0;
import cf1.a0;
import cf1.e0;
import cf1.i;
import cf1.k;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import d05.z;
import java.util.Set;
import jf1.a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import of1.j;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.q1;
import qf1.c0;
import vt.b;
import xh1.m;
import yt.j2;
import yt.k2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/audio/BizAudioFlutterActivity;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "Ljf1/a;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BizAudioFlutterActivity extends MMFlutterViewActivity implements a {

    /* renamed from: y */
    public static int f86947y = -1;

    /* renamed from: v */
    public final String f86948v = "MicroMsg.BizAudioFlutterActivity#" + hashCode();

    /* renamed from: w */
    public final g f86949w = h.a(new k(this));

    /* renamed from: x */
    public final g f86950x = h.a(new i(this));

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity
    public boolean M6() {
        boolean zG = m.g(((j) z.f207384a.a(this).a(j.class)).getActivity().getIntent());
        m2.j(this.f86948v, "interceptEnterActivityStyle needEnterFloatBallAnimation " + zG, null);
        if (!zG) {
            return false;
        }
        overridePendingTransition(-1, nc.f196246b);
        return true;
    }

    public Object Q6(Continuation continuation) {
        ((j) z.f207384a.a(this).a(j.class)).f319279q = true;
        return f0.f319900a;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, bd0.b1
    public void Y3(b1 host) {
        o.g(host, "host");
        super.Y3(host);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return f86947y;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, ph5.z.y0(new Class[]{of1.o.class, j.class, c0.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
        m2.j(this.f86948v, "onBusinessPermissionDenied permission: " + str, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionGranted(String str) {
        m2.j(this.f86948v, "onBusinessPermissionGranted permission: " + str, null);
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a0 a0Var = (a0) ((e0) ((k2) n0.c(k2.class))).fa();
        m2.j("MicroMsg.BizAudioRouter", "cancelDelayTerminal", null);
        ((mt.k) ((n) a0Var.f23303h).getValue()).b();
        z zVar = z.f207384a;
        ((of1.o) zVar.a(this).a(of1.o.class)).m3((cf1.h) ((n) this.f86950x).getValue());
        ((of1.o) zVar.a(this).a(of1.o.class)).D0((cf1.j) ((n) this.f86949w).getValue());
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        String stringExtra = getIntent().getStringExtra("session_id");
        j2 j2VarFa = ((e0) ((k2) n0.c(k2.class))).fa();
        if (stringExtra == null) {
            stringExtra = "";
        }
        a0 a0Var = (a0) j2VarFa;
        m2.j("MicroMsg.BizAudioRouter", "delayTerminal, sessionId: ".concat(stringExtra), null);
        if (o.b(stringExtra, a0Var.f23300e)) {
            if (((b) ((wt.z) n0.c(wt.z.class))).ma() == null) {
                m2.j("MicroMsg.BizAudioRouter", "delayTerminal with empty status", null);
            }
            m2.j("MicroMsg.BizAudioRouter", "clearAppSessionId", null);
            a0Var.f23300e = "";
            ((mt.k) ((n) a0Var.f23303h).getValue()).c();
        } else {
            m2.j("MicroMsg.BizAudioRouter", "delayTerminal, sessionId not match, return", null);
        }
        z zVar = z.f207384a;
        ((of1.o) zVar.a(this).a(of1.o.class)).c1((cf1.h) ((n) this.f86950x).getValue());
        ((of1.o) zVar.a(this).a(of1.o.class)).M1((cf1.j) ((n) this.f86949w).getValue());
        f86947y = -1;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        a aVar = a0.f23297i;
        if (o.b(a0.f23297i, this)) {
            a0.f23297i = null;
        }
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SwipeBackLayout swipeBackLayout;
        super.onResume();
        a aVar = a0.f23297i;
        a0.f23297i = this;
        if (!m.g(getIntent()) || (swipeBackLayout = getSwipeBackLayout()) == null) {
            return;
        }
        swipeBackLayout.setNeedRequestActivityTranslucent(false);
        swipeBackLayout.d(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        o.g(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, bd0.r0
    public void pop() {
        l.d(y0.b(), null, null, new cf1.l(this, null), 3, null);
    }
}
