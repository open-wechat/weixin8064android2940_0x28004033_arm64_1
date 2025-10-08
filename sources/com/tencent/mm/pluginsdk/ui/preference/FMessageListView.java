package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.u6;
import com.tencent.mm.ui.widget.dialog.r3;
import dq4.d;
import dq4.j;
import dq4.k;
import dq4.l;
import dq4.m;
import dq4.n;
import dq4.q;
import ht4.o0;
import nt0.n8;
import r53.i3;
import rg0.j1;
import yv0.w;

/* loaded from: classes7.dex */
public class FMessageListView extends LinearLayout {

    /* renamed from: d */
    public final o0 f180626d;

    /* renamed from: e */
    public final o0 f180627e;

    /* renamed from: f */
    public final o0 f180628f;

    /* renamed from: g */
    public final Context f180629g;

    /* renamed from: h */
    public j f180630h;

    /* renamed from: i */
    public q f180631i;

    /* renamed from: m */
    public d f180632m;

    /* renamed from: n */
    public TextView f180633n;

    /* renamed from: o */
    public boolean f180634o;

    /* renamed from: p */
    public k f180635p;

    /* renamed from: q */
    public boolean f180636q;

    public FMessageListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(dq4.r r26) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.preference.FMessageListView.a(dq4.r):void");
    }

    public void b() {
        u6 u6VarDa = w.da();
        o0 o0Var = this.f180627e;
        u6VarDa.remove(o0Var);
        w.fa().remove(o0Var);
        ((u1) ((i3) j1.s(i3.class))).Ca().remove(this.f180626d);
        w.ga().remove(this.f180628f);
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt instanceof d) {
                d dVar = (d) childAt;
                dVar.getClass();
                n8.e().s(30, dVar);
                r3 r3Var = dVar.f215567h;
                if (r3Var != null && r3Var.isShowing()) {
                    dVar.f215567h.dismiss();
                }
            }
        }
        this.f180631i = null;
        this.f180632m = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u6 u6VarDa = w.da();
        o0 o0Var = this.f180627e;
        u6VarDa.add(o0Var);
        ((u1) ((i3) j1.s(i3.class))).Ca().add(this.f180626d);
        w.fa().add(o0Var);
        w.ga().add(this.f180628f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    public void setFMessageArgs(j jVar) {
        this.f180630h = jVar;
        d.setFMessageArgs(jVar);
    }

    public void setForceHideReply(boolean z16) {
        this.f180636q = z16;
        Boolean boolValueOf = Boolean.valueOf(z16);
        boolean z17 = x8.f182599a;
        m2.j("MicroMsg.FMessageListView", "setForceHideReply = %s, stack = ", boolValueOf, new c4());
    }

    public void setGotoSayHiCallBack(k kVar) {
        this.f180635p = kVar;
    }

    public void setHide(boolean z16) {
        this.f180634o = z16;
    }

    public void setReplyBtnVisible(boolean z16) {
        int childCount = getChildCount();
        if (childCount <= 2) {
            m2.e("MicroMsg.FMessageListView", "setReplyBtnVisible fail, childCount invalid = " + childCount, null);
            return;
        }
        q qVar = this.f180631i;
        if (qVar != null) {
            qVar.setVisibility(z16 ? 0 : 8);
        }
        d dVar = this.f180632m;
        if (dVar != null) {
            dVar.setVisibility(z16 ? 0 : 8);
        }
    }

    public FMessageListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f180626d = new l(this);
        this.f180627e = new m(this);
        this.f180628f = new n(this);
        this.f180634o = false;
        this.f180636q = false;
        this.f180629g = context;
    }
}
