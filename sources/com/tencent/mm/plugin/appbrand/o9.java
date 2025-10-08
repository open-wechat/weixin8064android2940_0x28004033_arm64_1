package com.tencent.mm.plugin.appbrand;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class o9 implements fk.k3 {

    /* renamed from: a, reason: collision with root package name */
    public long f81202a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f81203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n9 f81204c;

    public o9(n9 n9Var, boolean z16) {
        this.f81204c = n9Var;
        this.f81203b = z16;
    }

    public void a(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWorkerContainer", "js inject cost[%d]", Long.valueOf(j16));
        if (this.f81203b) {
            synchronized (this.f81204c.f81076g) {
                ve1.b bVar = this.f81204c.f81075f;
                bVar.f381226e = j16;
                bVar.f381227f = this.f81202a;
                Iterator it = new LinkedList(this.f81204c.f81076g).iterator();
                while (it.hasNext()) {
                    c cVar = (c) ((q9) it.next());
                    cVar.f72599g = this.f81202a;
                    cVar.f72600h = j16;
                }
            }
        }
    }
}
