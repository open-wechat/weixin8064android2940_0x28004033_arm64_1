package q92;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import b92.k1;
import b92.n0;
import com.tencent.mm.plugin.finder.feed.cf;
import com.tencent.mm.plugin.finder.feed.j10;
import com.tencent.mm.plugin.finder.feed.wf;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class l implements p82.e {

    /* renamed from: a */
    public final Context f333920a;

    /* renamed from: b */
    public final j10 f333921b;

    /* renamed from: c */
    public final m0 f333922c;

    /* renamed from: d */
    public final o0 f333923d;

    /* renamed from: e */
    public final int f333924e;

    /* renamed from: f */
    public final String f333925f;

    /* renamed from: g */
    public final oh5.g f333926g;

    /* renamed from: h */
    public b92.k0 f333927h;

    /* renamed from: i */
    public k1 f333928i;

    /* renamed from: j */
    public q2 f333929j;

    public l(Context context, j10 j10Var, m0 pluginAbility, o0 service, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        this.f333920a = context;
        this.f333921b = j10Var;
        this.f333922c = pluginAbility;
        this.f333923d = service;
        this.f333924e = i16;
        this.f333925f = "KTVFeedContentServiceCore_" + hashCode();
        this.f333926g = oh5.h.a(new k(this));
    }

    @Override // p82.e
    public x0 a() {
        x0 x0VarA = this.f333923d.a();
        return x0VarA == null ? y0.b() : x0VarA;
    }

    @Override // p82.e
    public void b(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f333922c.Y().b(callback);
    }

    @Override // p82.e
    public kotlinx.coroutines.flow.j c() {
        wf wfVar;
        j10 j10Var = this.f333921b;
        if (j10Var == null || (wfVar = ((cf) j10Var).f100608a.f101215q) == null) {
            return null;
        }
        return wfVar.f105118h;
    }

    @Override // p82.e
    public kotlinx.coroutines.flow.j e() {
        wf wfVar;
        j10 j10Var = this.f333921b;
        if (j10Var == null || (wfVar = ((cf) j10Var).f100608a.f101215q) == null) {
            return null;
        }
        return wfVar.f105116f;
    }

    @Override // p82.e
    public n0 f() {
        return (n0) ((oh5.n) this.f333926g).getValue();
    }

    @Override // p82.e
    public void g() {
    }

    @Override // p82.e
    public boolean h() {
        return true;
    }

    @Override // p82.e
    public void i() {
    }

    @Override // p82.e
    public boolean j() {
        return false;
    }

    @Override // p82.e
    public kotlinx.coroutines.flow.j k() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            r9 = this;
            b92.k0 r0 = r9.f333927h
            if (r0 == 0) goto L7
            r0.g()
        L7:
            int r0 = r9.f333924e
            r1 = 3
            if (r0 == r1) goto Ld
            goto L56
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "collectKTVOutPreviewData isActive: "
            r0.<init>(r1)
            kotlinx.coroutines.q2 r1 = r9.f333929j
            r2 = 0
            if (r1 == 0) goto L24
            kotlinx.coroutines.a r1 = (kotlinx.coroutines.a) r1
            boolean r1 = r1.a()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L25
        L24:
            r1 = r2
        L25:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r9.f333925f
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            kotlinx.coroutines.q2 r0 = r9.f333929j
            if (r0 == 0) goto L3f
            kotlinx.coroutines.a r0 = (kotlinx.coroutines.a) r0
            boolean r0 = r0.a()
            r1 = 1
            if (r0 != r1) goto L3f
            goto L40
        L3f:
            r1 = 0
        L40:
            if (r1 == 0) goto L43
            goto L56
        L43:
            kotlinx.coroutines.x0 r3 = r9.a()
            r4 = 0
            r5 = 0
            q92.h r6 = new q92.h
            r6.<init>(r9, r2)
            r7 = 3
            r8 = 0
            kotlinx.coroutines.q2 r0 = kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
            r9.f333929j = r0
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q92.l.l():void");
    }

    public final void m(LiveVoiceRoomLayoutView voiceRoomLayout) {
        ViewParent parent;
        kotlin.jvm.internal.o.g(voiceRoomLayout, "voiceRoomLayout");
        b92.k0 k0Var = this.f333927h;
        View view = null;
        ViewParent parent2 = k0Var != null ? k0Var.getParent() : null;
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.f333927h);
        }
        k1 k1Var = this.f333928i;
        if (k1Var != null) {
            View view2 = k1Var.f13216b;
            kotlin.jvm.internal.o.d(view2);
            parent = view2.getParent();
        } else {
            parent = null;
        }
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            k1 k1Var2 = this.f333928i;
            if (k1Var2 != null) {
                view = k1Var2.f13216b;
                kotlin.jvm.internal.o.d(view);
            }
            viewGroup2.removeView(view);
        }
        int i16 = this.f333924e;
        m0 m0Var = this.f333922c;
        if (i16 != 3) {
            if (this.f333927h == null) {
                this.f333927h = new b92.k0(this.f333920a, this, m0Var);
            }
            voiceRoomLayout.getSingContentLayout().addView(this.f333927h, new ViewGroup.LayoutParams(-1, -1));
        } else if (this.f333928i == null) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f333928i = new k1(context, new j(this), false);
        }
        if (m0Var.K() == wa2.n0.f390171e) {
            voiceRoomLayout.getContentScrollWrapperLayout().setVisibility(8);
        }
    }

    public final void n() {
        ((n0) ((oh5.n) this.f333926g).getValue()).removeAllViews();
        b92.k0 k0Var = this.f333927h;
        if (k0Var != null) {
            m2.j(k0Var.f13304f, "reset", null);
            q2 q2Var = k0Var.f13310o;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            q2 q2Var2 = k0Var.f13311p;
            if (q2Var2 != null) {
                o2.a(q2Var2, null, 1, null);
            }
            q2 q2Var3 = k0Var.f13312q;
            if (q2Var3 != null) {
                o2.a(q2Var3, null, 1, null);
            }
            b92.a aVar = k0Var.f13309n;
            if (aVar != null) {
                View view = aVar.f13216b;
                kotlin.jvm.internal.o.d(view);
                k0Var.removeView(view);
            }
            k0Var.f13309n = null;
        }
        m2.j(this.f333925f, "cancelKTVOutPreviewDataCollect job:" + this.f333929j, null);
        q2 q2Var4 = this.f333929j;
        if (q2Var4 != null) {
            o2.a(q2Var4, null, 1, null);
        }
    }
}
