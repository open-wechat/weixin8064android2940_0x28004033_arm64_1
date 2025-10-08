package com.tencent.mm.sdk.platformtools;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class s3 implements v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w3 f182484a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f182485b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f182486c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f182487d;

    public s3(x3 x3Var, w3 w3Var, String str, Object obj) {
        this.f182487d = x3Var;
        this.f182484a = w3Var;
        this.f182485b = str;
        this.f182486c = obj;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.MMHandlerThread", "syncReset doInBackground tid[%d]", Long.valueOf(Thread.currentThread().getId()));
        w3 w3Var = this.f182484a;
        if (w3Var != null) {
            rd5.u.a(a3.f181960a, new com.tencent.mm.booter.o3());
            rg0.m mVar = ((rg0.m1) w3Var).f345563a.f345517e;
            if (mVar != null) {
                synchronized (mVar.f345545c) {
                    mVar.z();
                }
            }
        }
        m2.j("MicroMsg.MMHandlerThread", "syncReset doInBackground callback done tid[%d]", Long.valueOf(Thread.currentThread().getId()));
        this.f182487d.f182588a.quit();
        m2.j("MicroMsg.MMHandlerThread", "syncReset init start old tid[%d]", Long.valueOf(this.f182487d.f182588a.getId()));
        x3 x3Var = this.f182487d;
        String str = this.f182485b;
        x3Var.f182589b = null;
        if (x8.K0(str)) {
            str = "MMHandlerThread";
        }
        x3Var.f182590c = str;
        x3Var.f182588a = ot4.a.a(str);
        m2.j("MicroMsg.MMHandlerThread", "syncReset init done new tid[%d]", Long.valueOf(this.f182487d.f182588a.getId()));
        synchronized (this.f182486c) {
            m2.j("MicroMsg.MMHandlerThread", "syncReset notify tid[%d]", Long.valueOf(Thread.currentThread().getId()));
            this.f182486c.notifyAll();
        }
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        m2.j("MicroMsg.MMHandlerThread", "syncReset onPostExecute", null);
        return true;
    }
}
