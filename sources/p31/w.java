package p31;

import android.content.Context;
import com.hilive.mediasdk.LoadDelegate;
import com.hilive.mediasdk.LogDelegate;
import com.tencent.mm.plugin.appbrand.app.m7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f324072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f324073e;

    public w(q0 q0Var, Context context) {
        this.f324073e = q0Var;
        this.f324072d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        m7.a();
        q0 q0Var = this.f324073e;
        q0Var.getClass();
        LoadDelegate.setInstance(new b0(q0Var));
        LogDelegate.setImp(new c0(q0Var));
        m2.j("MicroMsg.GameRecorderMgr", "init mediasdk", null);
        q0Var.f324048c.init(this.f324072d);
    }
}
