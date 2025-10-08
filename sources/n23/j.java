package n23;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.magicbrush.c4;
import com.tencent.mm.plugin.magicbrush.d4;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import p23.l0;
import p23.r0;
import r23.h0;

/* loaded from: classes8.dex */
public final class j implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ k f308344d;

    public j(k kVar) {
        this.f308344d = kVar;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName name) {
        kotlin.jvm.internal.o.g(name, "name");
        m2.j("MagicBrushClientMgr", "onBindingDied " + name, null);
        y33.i.Lb(y33.j.f429387e, "magicbrush", "onBindingDied", "", null, 0.0f, 24, null);
        k.d(this.f308344d, true);
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName name) {
        kotlin.jvm.internal.o.g(name, "name");
        m2.j("MagicBrushClientMgr", "onNullBinding " + name, null);
        y33.i.Lb(y33.j.f429387e, "magicbrush", "onNullBinding", "", null, 0.0f, 24, null);
        k.d(this.f308344d, true);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder binder) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(binder, "binder");
        m2.j("MagicBrushClientMgr", "onServiceConnected " + name, null);
        int i16 = d4.f139192d;
        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
        e4 c4Var = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof e4)) ? new c4(binder) : (e4) iInterfaceQueryLocalInterface;
        k kVar = this.f308344d;
        kVar.getClass();
        m2.j("MagicBrushClientMgr", "onServerMgrReady", null);
        y33.j.f429387e.N5("", "magicbrush", IMagicBrushMonitor$TimeCostScene.BIND_SERVICE, System.currentTimeMillis() - kVar.f308347f, kotlin.jvm.internal.o.b(kVar.f308349h, Boolean.TRUE) ? "1" : kotlin.jvm.internal.o.b(kVar.f308349h, Boolean.FALSE) ? "2" : "0", 1.0E-5f);
        kVar.f308347f = 0L;
        p4.f139359c = true;
        h0 h0Var = new h0(c4Var, h.f308342d);
        String str = z.f51272c;
        kotlin.jvm.internal.o.f(str, "getProcessName(...)");
        h0Var.Oe(str, kVar);
        Collection<r0> collectionValues = kVar.f308346e.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (r0 r0Var : collectionValues) {
            r0Var.getClass();
            r0Var.z(new l0(r0Var, h0Var));
        }
        kVar.f308348g = h0Var;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.o.g(name, "name");
        m2.j("MagicBrushClientMgr", "onServiceDisconnected " + name, null);
        y33.i.Lb(y33.j.f429387e, "magicbrush", "onServiceDisconnected", "", null, 0.001f, 8, null);
        k.d(this.f308344d, true);
    }
}
