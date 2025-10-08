package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.storage.h30;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r1 f98609d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98610e;

    /* renamed from: f */
    public final /* synthetic */ e30 f98611f;

    public q1(r1 r1Var, c75.s0 s0Var, e30 e30Var) {
        this.f98609d = r1Var;
        this.f98610e = s0Var;
        this.f98611f = e30Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderDraftInfoConvert$updateProgress$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e30 e30Var = this.f98611f;
        e30Var.getClass();
        this.f98609d.getClass();
        long j16 = e30Var.field_localId;
        h30.f119748a.a(j16);
        String strT = ah0.v.t(j16);
        Context context = this.f98610e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.profile.uic.g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.profile.uic.g4.P3((com.tencent.mm.plugin.finder.profile.uic.g4) c1VarA, "draftdelete", 1, strT, 0, null, 24, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderDraftInfoConvert$updateProgress$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
