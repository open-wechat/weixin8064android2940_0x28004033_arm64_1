package com.tencent.matrix.lifecycle.supervisor;

import android.app.Application;
import android.os.Process;
import java.util.Map;

/* loaded from: classes11.dex */
public final class a implements com.tencent.matrix.lifecycle.k, com.tencent.matrix.lifecycle.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f34229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Application f34230e;

    public a(Map.Entry entry, Application application) {
        this.f34229d = entry;
        this.f34230e = application;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        d0 d0Var = d0.f34247k;
        vi.j.a(d0Var.b(), "attached " + ((String) this.f34229d.getKey()) + " turned OFF", new Object[0]);
        String str = d0Var.b() + '.' + ((String) this.f34229d.getKey());
        try {
            d0Var.getClass();
            j jVar = d0.f34242f;
            if (jVar != null) {
                Application context = this.f34230e;
                String statefulName = (String) this.f34229d.getKey();
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(statefulName, "statefulName");
                int iMyPid = Process.myPid();
                String strB = vi.m.b(context);
                kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(context)");
                jVar.Je(new ProcessToken(iMyPid, strB, statefulName, false));
            }
        } catch (Throwable th6) {
            vi.j.d(str, th6, "", new Object[0]);
        }
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        d0 d0Var = d0.f34247k;
        vi.j.a(d0Var.b(), "attached " + ((String) this.f34229d.getKey()) + " turned ON", new Object[0]);
        String str = d0Var.b() + '.' + ((String) this.f34229d.getKey());
        try {
            d0Var.getClass();
            j jVar = d0.f34242f;
            if (jVar != null) {
                Application context = this.f34230e;
                String statefulName = (String) this.f34229d.getKey();
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(statefulName, "statefulName");
                int iMyPid = Process.myPid();
                String strB = vi.m.b(context);
                kotlin.jvm.internal.o.f(strB, "MatrixUtil.getProcessName(context)");
                jVar.Je(new ProcessToken(iMyPid, strB, statefulName, true));
            }
        } catch (Throwable th6) {
            vi.j.d(str, th6, "", new Object[0]);
        }
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}
