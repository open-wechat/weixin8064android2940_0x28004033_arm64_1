package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public final class rc implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ id f84765d;

    /* renamed from: e */
    public final /* synthetic */ sc f84766e;

    /* renamed from: f */
    public final /* synthetic */ rd1.l f84767f;

    public rc(id idVar, sc scVar, rd1.l lVar) {
        this.f84765d = idVar;
        this.f84766e = scVar;
        this.f84767f = lVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        sc scVar = this.f84766e;
        qc qcVar = new qc(scVar);
        id idVar = this.f84765d;
        idVar.setCloseButtonClickListener(qcVar);
        idVar.setMainTitle(scVar.getContext().getString(R.string.p8));
        idVar.setForegroundStyle(oj.C() ? "white" : "black");
        Context context = scVar.getContext();
        Object obj = u3.j.f369215a;
        idVar.setBackgroundColor(u3.f.a(context, R.color.a07));
        idVar.setLoadingIconVisibility(true);
        this.f84767f.E(idVar.getF344425d(), true ^ oj.C());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }
}
