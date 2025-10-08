package com.tencent.mm.matrix;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f64841d;

    public w(o oVar) {
        this.f64841d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        sh.d dVar = this.f64841d.f64831n;
        if (dVar != null) {
            dVar.getClass();
            vh.h hVar = vh.h.f381634e;
            synchronized (hVar.f381636b) {
                ((LinkedList) hVar.f381636b).clear();
            }
        }
    }
}
