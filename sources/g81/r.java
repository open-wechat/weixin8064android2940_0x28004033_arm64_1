package g81;

import android.app.Activity;
import android.content.BroadcastReceiver;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes11.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f236741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f236742e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f236743f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f236744g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Activity f236745h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f236746i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(h0 h0Var, h0 h0Var2, h0 h0Var3, h0 h0Var4, Activity activity, String str) {
        super(0);
        this.f236741d = h0Var;
        this.f236742e = h0Var2;
        this.f236743f = h0Var3;
        this.f236744g = h0Var4;
        this.f236745h = activity;
        this.f236746i = str;
    }

    @Override // di5.a
    public Object invoke() {
        de5.c cVar = (de5.c) this.f236741d.f292782d;
        if (cVar != null) {
            cVar.cancel(true);
        }
        f81.c cVar2 = (f81.c) this.f236742e.f292782d;
        if (cVar2 != null) {
            f81.d.c(cVar2);
        }
        BroadcastReceiver broadcastReceiver = (BroadcastReceiver) this.f236743f.f292782d;
        if (broadcastReceiver != null) {
            this.f236745h.unregisterReceiver(broadcastReceiver);
        }
        v0 v0Var = (v0) this.f236744g.f292782d;
        if (v0Var == null) {
            return null;
        }
        x0.e(this.f236746i, v0Var);
        return f0.f319900a;
    }
}
