package com.tencent.mm.plugin.voip.ui;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.widget.BaseSmallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public VoipViewFragment f166945a;

    /* renamed from: b, reason: collision with root package name */
    public e f166946b;

    /* renamed from: c, reason: collision with root package name */
    public e4 f166947c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f166948d = false;

    public void a(boolean z16) {
        m2.j("MicroMsg.VoipVoiceMiniManager", "dismiss now.. isFinish: %b, smallView: %s", Boolean.valueOf(z16), this.f166945a);
        VoipViewFragment voipViewFragment = this.f166945a;
        if (voipViewFragment == null) {
            if (z16) {
                ad4.b.f2556a.a0();
                return;
            }
            return;
        }
        if (z16) {
            ad4.b.f2556a.i2(voipViewFragment);
        }
        VoipViewFragment voipViewFragment2 = this.f166945a;
        if (voipViewFragment2 != null) {
            voipViewFragment2.getClass();
            try {
                BaseSmallView baseSmallView = voipViewFragment2.f166891e;
                if (baseSmallView != null) {
                    baseSmallView.j();
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.VoipViewFragment", "recycle bitmap failed", null);
            }
            this.f166945a.setOnClickListener(null);
            this.f166945a = null;
        }
    }

    public final void b(final Intent intent, boolean z16, final boolean z17) {
        m2.j("MicroMsg.VoipVoiceMiniManager", "mini now..", null);
        VoipViewFragment voipViewFragment = this.f166945a;
        if (voipViewFragment != null) {
            this.f166946b.c(intent, voipViewFragment.a(z16, false));
            return;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.g(context, "context");
        this.f166945a = new VoipViewFragment(context, null);
        this.f166948d = false;
        e4 e4Var = this.f166947c;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f166945a.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.voip.ui.t0$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t0 t0Var = this.f166949d;
                t0Var.getClass();
                ArrayList arrayList = new ArrayList();
                boolean z18 = z17;
                arrayList.add(Boolean.valueOf(z18));
                Intent intent2 = intent;
                arrayList.add(intent2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/voip/ui/VoipMiniViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", t0Var, array);
                ad4.c cVar = ad4.b.f2556a;
                cVar.f87720d.M.f87677m = 3;
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().b0(cVar.f87720d);
                if (z18) {
                    intent2.addFlags(268435456);
                    Context context2 = a3.f181960a;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/voip/ui/VoipMiniViewManager", "lambda$mini$1", "(ZLandroid/content/Intent;Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context2, "com/tencent/mm/plugin/voip/ui/VoipMiniViewManager", "lambda$mini$1", "(ZLandroid/content/Intent;Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    String str = yc4.v.fa().f166574a.f166414u;
                    boolean z19 = yc4.v.fa().f166574a.f166415v;
                    if (TextUtils.isEmpty(str)) {
                        m2.s("MicroMsg.VoipVoiceMiniManager", "null talkName", null);
                    } else {
                        ((or2.e) bv4.n0.c(or2.e.class)).b4(a3.f181960a, str, z19, new t0$$b());
                    }
                }
                e4 e4Var2 = new e4(new v0(t0Var), false);
                t0Var.f166947c = e4Var2;
                e4Var2.c(2000L, 2000L);
                x3.i(new w0(t0Var), 200L);
                ie0.a.h(t0Var, "com/tencent/mm/plugin/voip/ui/VoipMiniViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (z16) {
            ad4.b.f2556a.g2(4, false, this.f166945a, 1L);
        } else {
            ad4.b.f2556a.g2(8, false, this.f166945a, 1L);
        }
        ad4.b.f2556a.F1();
        this.f166946b.c(intent, this.f166945a.a(z16, false));
        e(yc4.v.fa().w());
    }

    public void c(boolean z16) {
        if (this.f166945a == null || this.f166948d) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).A("showIcon");
        ((rd5.t0) rd5.t0.f344539d).h(new e1(this, z16), "showIcon");
    }

    public void d(Intent intent, boolean z16, boolean z17, e eVar) {
        if (intent == null) {
            m2.e("MicroMsg.VoipVoiceMiniManager", "showMini, intent cannot be null!", null);
            return;
        }
        if (eVar == null) {
            m2.e("MicroMsg.VoipVoiceMiniManager", "showMini, VoipMiniCallBack cannot be null!", null);
            return;
        }
        this.f166946b = eVar;
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a)) {
            eVar.d();
            b(intent, z16, z17);
            return;
        }
        m2.e("MicroMsg.VoipVoiceMiniManager", "mini, permission denied", null);
        Context context = a3.f181960a;
        ((g70.f) ((h70.i) bv4.n0.c(h70.i.class))).Fa(context, 9, context.getString(R.string.kbt), new u0(this, eVar, intent, z16, z17), po4.a.a());
    }

    public void e(boolean z16) {
        VoipViewFragment voipViewFragment = this.f166945a;
        if (voipViewFragment != null) {
            voipViewFragment.getClass();
            m2.j("MicroMsg.VoipViewFragment", "showRemoteCaptureState pause is " + z16, null);
            BaseSmallView baseSmallView = voipViewFragment.f166891e;
            if (baseSmallView != null) {
                baseSmallView.i(z16);
            }
        }
    }
}
