package com.tencent.mm.plugin.downloader.model;

import java.util.Iterator;

/* loaded from: classes9.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f91831d;

    public x0(y0 y0Var) {
        this.f91831d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f91831d;
        try {
            Iterator it = y0Var.f91840e.iterator();
            while (it.hasNext()) {
                y0.g(y0Var, Long.valueOf(((Long) it.next()).longValue()));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImpl23", e16.getMessage(), null);
        }
    }
}
