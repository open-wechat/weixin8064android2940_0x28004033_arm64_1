package com.tencent.mm.ui.chatting;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class dd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ed f188485d;

    public dd(ed edVar) {
        this.f188485d = edVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        r55.t tVar = this.f188485d.f188514d.f186695m;
        if (tVar != null) {
            tVar.m();
        }
    }
}
