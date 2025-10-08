package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.Vector;

/* loaded from: classes10.dex */
public class o implements aw1.d {

    /* renamed from: f, reason: collision with root package name */
    public static o f93460f;

    /* renamed from: a, reason: collision with root package name */
    public yv1.n0 f93461a;

    /* renamed from: b, reason: collision with root package name */
    public n f93462b;

    /* renamed from: c, reason: collision with root package name */
    public final Vector f93463c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f93464d;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f93465e;

    public o() {
        new HashMap();
        this.f93464d = new byte[0];
        this.f93463c = new Vector();
        this.f93465e = new q3("ExdeviceHandlerThread");
    }

    @Override // aw1.d
    public void a(long j16, int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceTaskService", "onTaskSceneEnd, taskid =%d, errType =%d, errCode = %d, errMsg =%s, wattingtask size : %d", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(this.f93463c.size()));
        synchronized (this.f93464d) {
            c();
        }
    }

    public boolean b(o3 o3Var) {
        this.f93465e.postToWorker(new m(this, o3Var));
        return true;
    }

    public final void c() {
        Vector vector = this.f93463c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceTaskService", "now watting task size is %d", Integer.valueOf(vector.size()));
        if (vector.isEmpty()) {
            return;
        }
        b((o3) vector.remove(0));
    }
}
