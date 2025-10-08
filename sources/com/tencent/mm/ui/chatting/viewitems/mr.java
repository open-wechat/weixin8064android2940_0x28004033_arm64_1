package com.tencent.mm.ui.chatting.viewitems;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class mr extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f191814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nr f191816f;

    public mr(nr nrVar, boolean z16, nx4.c cVar) {
        this.f191816f = nrVar;
        this.f191814d = z16;
        this.f191815e = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        boolean z16 = this.f191814d;
        nx4.c cVar = this.f191815e;
        nr nrVar = this.f191816f;
        if (z16) {
            nrVar.B.setText(cVar.g().getString(R.string.n6f));
        } else {
            nrVar.B.setText(cVar.g().getString(R.string.n6g));
        }
    }
}
