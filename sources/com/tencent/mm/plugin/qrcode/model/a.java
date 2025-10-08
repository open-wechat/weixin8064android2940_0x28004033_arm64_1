package com.tencent.mm.plugin.qrcode.model;

import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import dl.df;
import go3.p;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final GetA8KeyRedirectEvent f145734d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f145735e;

    public a(GetA8KeyRedirectEvent getA8KeyRedirectEvent, m mVar) {
        this.f145734d = getA8KeyRedirectEvent;
        this.f145735e = new WeakReference(mVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        GetA8KeyRedirectEvent getA8KeyRedirectEvent;
        df dfVar;
        WeakReference weakReference = this.f145735e;
        if (weakReference == null || weakReference.get() == null || (getA8KeyRedirectEvent = this.f145734d) == null || (dfVar = getA8KeyRedirectEvent.f51722h) == null) {
            return;
        }
        int i16 = dfVar.f212600a;
        if (i16 == 1) {
            ((p) ((m) weakReference.get())).z(true);
        } else if (i16 == 2) {
            ((p) ((m) weakReference.get())).z(false);
        }
    }
}
