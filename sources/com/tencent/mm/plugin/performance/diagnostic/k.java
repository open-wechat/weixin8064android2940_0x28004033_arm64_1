package com.tencent.mm.plugin.performance.diagnostic;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import iw1.d0;
import iw1.e0;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final r4 f144139a = r4.H("diagnostic_storage");

    /* renamed from: b, reason: collision with root package name */
    public static final String f144140b;

    /* renamed from: c, reason: collision with root package name */
    public static final IListener f144141c;

    static {
        ke3.a.INSTANCE.getClass();
        f144140b = ".cmd.diagnostic.$token";
        final b0 b0Var = b0.f50648d;
        f144141c = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.performance.diagnostic.DiagnosticPush$1
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.DiagnosticPush", "expt changed", null);
                String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_diagnostic_expt_push_cmd, "", true);
                if (TextUtils.isEmpty(strFa)) {
                    m2.e("MicroMsg.DiagnosticPush", "empty push command", null);
                    return false;
                }
                Map mapC = da.c(strFa, "cmd", null);
                if (mapC == null) {
                    m2.e("MicroMsg.DiagnosticPush", "invalid push command: %s", strFa);
                    return false;
                }
                String str = k.f144140b;
                String str2 = (String) mapC.get(str);
                r4 r4Var = k.f144139a;
                String strT = r4Var.t(str, "");
                if (TextUtils.isEmpty(str2) || strT.equalsIgnoreCase(str2)) {
                    m2.j("MicroMsg.DiagnosticPush", "ignore command, seq = %s, lastSeq = %s", str2, strT);
                    return false;
                }
                m2.j("MicroMsg.DiagnosticPush", "valid push cmd: %s", strFa);
                r4Var.A(str, str2);
                ke3.a.INSTANCE.b(mapC);
                return false;
            }
        };
    }
}
