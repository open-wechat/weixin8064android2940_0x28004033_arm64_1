package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.protocal.protobuf.AppCommentModule;

/* loaded from: classes6.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f81636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f81637e;

    public i1(n1 n1Var, l1 l1Var) {
        this.f81637e = n1Var;
        this.f81636d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        n1 n1Var = this.f81637e;
        AppCommentModule appCommentModule = n1Var.f81803c;
        l1 l1Var = this.f81636d;
        if (appCommentModule != null) {
            ((o0) l1Var).b(appCommentModule, false, n1Var.f81804d);
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(n1Var.f81802b)) {
            ((o0) l1Var).a(n1Var.f81802b);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(n1Var.f81805e)) {
            return;
        }
        String str = n1Var.f81805e;
        TextView textView = ((o0) l1Var).f81836d;
        textView.setText(str);
        textView.setVisibility(0);
    }
}
