package com.tencent.mm.plugin.finder.member.preview;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import wq4.n94;

/* loaded from: classes2.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f114247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n94 f114248e;

    public a0(b0 b0Var, n94 n94Var) {
        this.f114247d = b0Var;
        this.f114248e = n94Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC$updatePreviewCollection$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f114247d;
        Activity context = b0Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0 n0Var = (n0) zVar.a((AppCompatActivity) context).a(n0.class);
        n94 n94Var = this.f114248e;
        int i16 = n94Var != null ? n94Var.f405524e : 0;
        String authorFinderUsername = b0Var.U;
        n0Var.getClass();
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        m0 m0Var = n0Var.f114343f;
        if (m0Var != null) {
            m0Var.b(i16, authorFinderUsername, "", null, 0L, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC$updatePreviewCollection$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
