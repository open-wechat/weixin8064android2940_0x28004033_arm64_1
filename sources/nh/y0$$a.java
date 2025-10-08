package nh;

import com.tencent.mm.sdk.platformtools.m2;
import dh.f2;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final /* synthetic */ class y0$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f311440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f311441e;

    public /* synthetic */ y0$$a(y0 y0Var, int i16) {
        this.f311440d = y0Var;
        this.f311441e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y0 y0Var = this.f311440d;
        int i16 = this.f311441e;
        synchronized (y0Var.f311439b.f311422x) {
            m2.j("MicroMsg.battery.MMCompositeMonitors", y0Var.hashCode() + " DeepBg: " + i16, null);
            ((ArrayList) y0Var.f311439b.f311420v).add(0, new f2(String.valueOf(i16)));
        }
    }
}
