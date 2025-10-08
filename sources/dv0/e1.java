package dv0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes9.dex */
public class e1 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ f1 f216288a;

    /* renamed from: b */
    public final /* synthetic */ boolean f216289b;

    /* renamed from: c */
    public final /* synthetic */ g1 f216290c;

    public e1(g1 g1Var, f1 f1Var, boolean z16) {
        this.f216290c = g1Var;
        this.f216288a = f1Var;
        this.f216289b = z16;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent == null ? "" : intent.getAction();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenState", "ScreenReceiver action [%s] ", action);
        boolean zEquals = "android.intent.action.SCREEN_OFF".equals(action);
        g1 g1Var = this.f216290c;
        if (zEquals) {
            g1Var.f216324a = Boolean.FALSE;
        } else {
            g1Var.f216324a = Boolean.TRUE;
        }
        f1 f1Var = this.f216288a;
        if (f1Var != null) {
            f1Var.a(g1Var.f216324a.booleanValue());
        }
        if (this.f216289b) {
            try {
                context.unregisterReceiver(this);
            } catch (Throwable unused) {
            }
        }
    }
}
