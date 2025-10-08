package com.tencent.mm.plugin.sight.decode.model;

import android.view.View;

/* loaded from: classes4.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f152681d;

    public j(s sVar, b bVar) {
        this.f152681d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f152681d;
        if (sVar.f152704l.get() == null) {
            return;
        }
        ((View) sVar.f152704l.get()).startAnimation(sVar.f152705m);
    }
}
