package com.tencent.mm.ui.chatting.view;

import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class h implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ j f190346d;

    public h(j jVar) {
        this.f190346d = jVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        j jVar = this.f190346d;
        ViewTreeObserver viewTreeObserver = jVar.f190371o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                jVar.f190371o = jVar.f190369m.getViewTreeObserver();
            }
            jVar.f190371o.removeGlobalOnLayoutListener(jVar);
            jVar.f190371o = null;
        }
        jVar.getClass();
        jVar.f190364e = null;
    }
}
