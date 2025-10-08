package te1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.launching.sc;
import com.tencent.mm.plugin.appbrand.launching.uc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import h21.q0;
import j11.w0;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f363815d;

    /* renamed from: e */
    public final /* synthetic */ String f363816e;

    /* renamed from: f */
    public final /* synthetic */ String f363817f;

    /* renamed from: g */
    public final /* synthetic */ int f363818g;

    /* renamed from: h */
    public final /* synthetic */ sc f363819h;

    /* renamed from: i */
    public final /* synthetic */ Context f363820i;

    public h(long j16, String str, String str2, int i16, sc scVar, Context context) {
        this.f363815d = j16;
        this.f363816e = str;
        this.f363817f = str2;
        this.f363818g = i16;
        this.f363819h = scVar;
        this.f363820i = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = t.f363835c;
        long j16 = this.f363815d;
        boolean z16 = false;
        if (fVar != null && fVar.f363807f == j16) {
            z16 = true;
        }
        if (!z16) {
            m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "[enterWxaVoipCallingPage] callingInstanceId is not match", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("[enterWxaVoipCallingPage] appId=");
        String str = this.f363816e;
        sb6.append(str);
        sb6.append("  enterPath=");
        String str2 = this.f363817f;
        sb6.append(str2);
        sb6.append(" versionType=");
        int i16 = this.f363818g;
        sb6.append(i16);
        sb6.append(" callingInstanceId=");
        sb6.append(j16);
        m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", sb6.toString(), null);
        w0 w0Var = new w0();
        w0Var.f275952b = str;
        w0Var.f275954c = i16;
        w0Var.f275960f = str2;
        w0Var.W = q0.f258335f;
        w0Var.f275967k = 1225;
        sc scVar = this.f363819h;
        if (scVar != null) {
            w0Var.K = new uc(scVar);
        }
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f363820i, w0Var);
        t.f363833a.d();
    }
}
