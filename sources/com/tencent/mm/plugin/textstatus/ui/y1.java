package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Stack;

/* loaded from: classes10.dex */
public final class y1 extends e0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public final Context f164450e;

    /* renamed from: f */
    public final String f164451f;

    /* renamed from: g */
    public final u1 f164452g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(Context mContext, String username) {
        super(mContext);
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(username, "username");
        this.f164450e = mContext;
        this.f164451f = username;
        this.f164452g = new u1(this);
    }

    public final s44.n0 b() {
        Context context = this.f164450e;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) context).a(TextStatusCardFeedUIC.class)).C3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View view;
        StringBuilder sb6 = new StringBuilder("dismiss: ");
        s44.n0 n0VarB = b();
        sb6.append(n0VarB != null ? Integer.valueOf(n0VarB.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.MultipleTextStatusCardDialog", sb6.toString(), null);
        Context context = this.f164450e;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) context).a(TextStatusCardFeedUIC.class)).I3();
        LinearLayout linearLayout = this.f163888d;
        if (linearLayout != null) {
            kw4.j jVar = new kw4.j(4);
            kw4.k kVar = new kw4.k(0.0f, 0.0f, null, kw4.n.f294429a, 4, null);
            kw4.h hVar = jVar.f294417a;
            if (hVar == null) {
                hVar = null;
            }
            jVar.f294417a = hVar;
            kw4.k kVar2 = jVar.f294418b;
            if (kVar2 != null) {
                kVar = kVar2;
            }
            jVar.f294418b = kVar;
            kw4.q qVar = jVar.f294419c;
            if (qVar == null) {
                qVar = null;
            }
            jVar.f294419c = qVar;
            jVar.f294420d = linearLayout;
            if (!jVar.f() && (view = jVar.f294420d) != null) {
                view.post(new kw4.f(jVar, 200L, null));
            }
        }
        super.dismiss();
        ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).fa();
        Stack stack = ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).f226136f;
        if (!stack.empty()) {
            stack.pop();
        }
        MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
        if (mMFragmentActivity != null) {
            this.f164452g.y4(mMFragmentActivity);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e0, android.app.Dialog
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e0, android.app.Dialog
    public void show() {
        super.show();
        LinearLayout linearLayout = this.f163888d;
        if (linearLayout != null) {
            kw4.i iVar = new kw4.i(0.0f, 1, null);
            kw4.p pVar = kw4.n.f294429a;
            if ((3 & 4) != 0) {
                pVar = kw4.m.f294428a;
            }
            kw4.k kVar = new kw4.k(0.0f, 0.0f, null, pVar, 4, null);
            kw4.h hVar = iVar.f294417a;
            if (hVar == null) {
                hVar = null;
            }
            iVar.f294417a = hVar;
            kw4.k kVar2 = iVar.f294418b;
            if (kVar2 != null) {
                kVar = kVar2;
            }
            iVar.f294418b = kVar;
            kw4.q qVar = iVar.f294419c;
            iVar.f294419c = qVar != null ? qVar : null;
            kw4.a.a(linearLayout, iVar, 200L, x1.f164430d);
        }
    }
}
