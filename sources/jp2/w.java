package jp2;

import gf5.m4;

/* loaded from: classes9.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f281766d;

    public w(y yVar) {
        this.f281766d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.f281766d;
        v vVar = yVar.f281772i;
        int measuredWidth = yVar.getMeasuredWidth();
        m4 m4Var = vVar.f281765b;
        vVar.getClass();
        yVar.setViewStatus(new v(measuredWidth, m4Var));
    }
}
