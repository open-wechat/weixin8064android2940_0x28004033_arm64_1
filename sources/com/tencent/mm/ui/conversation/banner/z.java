package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.r1;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import nt0.d9;
import nt0.n8;
import q90.t4;
import r90.o4;
import r90.p4;

/* loaded from: classes9.dex */
public class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194690f;

    public z(a0 a0Var, int i16, int i17) {
        this.f194690f = a0Var;
        this.f194688d = i16;
        this.f194689e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194688d, this.f194689e);
        a0 a0Var = this.f194690f;
        Context context = (Context) a0Var.f438412g.get();
        a0Var.getClass();
        String str = (String) n8.b().q().l(68377, null);
        n8.b().q().w(68377, "");
        boolean zK0 = x8.K0(str);
        if (cw3.q0.a() != null && ((r1) cw3.q0.a()).r1() > 0) {
            zK0 = false;
        }
        o4 o4Var = new o4();
        o4Var.f343512g = zK0;
        ((t4) ((p4) bv4.n0.c(p4.class))).ya(context, null, 6, o4Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 8, 1);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
