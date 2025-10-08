package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.ExtSimpleRecordEvent;

/* loaded from: classes9.dex */
public class j6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExtSimpleRecordEvent f175092d;

    /* renamed from: e */
    public final /* synthetic */ k6 f175093e;

    public j6(k6 k6Var, ExtSimpleRecordEvent extSimpleRecordEvent) {
        this.f175093e = k6Var;
        this.f175092d = extSimpleRecordEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        k6 k6Var = this.f175093e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onVoiceRecordEnd, localId(%s).", k6Var.f175110d.f172704e);
        try {
            k6Var.f175112f.Y = null;
            Bundle bundle = new Bundle();
            bundle.putString(gl.d4.COL_LOCALID, k6Var.f175110d.f172704e);
            this.f175092d.f51557h.getClass();
            bundle.putString("recordResult", "onVoiceRecordEnd:".concat("ok"));
            com.tencent.mm.plugin.webview.stub.z0 z0Var = k6Var.f175112f.f175455x;
            if (z0Var != null) {
                z0Var.callback(2008, bundle);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "callbacker is null", null);
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "callback stop record failed", null);
        }
    }
}
