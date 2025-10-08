package com.tencent.mm.plugin.qrcode.model;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import go3.p;
import rd5.t0;

/* loaded from: classes9.dex */
public class OpenCustomerServiceChatResultReceiver extends ResultReceiver {

    /* renamed from: d, reason: collision with root package name */
    public boolean f145731d;

    /* renamed from: e, reason: collision with root package name */
    public m f145732e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f145733f;

    public OpenCustomerServiceChatResultReceiver(Handler handler, m mVar, Runnable runnable) {
        super(handler);
        this.f145731d = false;
        this.f145733f = null;
        this.f145732e = mVar;
        this.f145733f = runnable;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        int i17;
        m mVar;
        m mVar2;
        if (bundle != null && (i17 = bundle.getInt("result_key_action", -1)) >= 0) {
            m2.j("MicroMsg.OpenCustomerServiceChatResultReceiver", "startKfConversation onReceiveResult action: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(bundle.getInt("result_key_err_code", -1)), bundle.getString("result_key_err_msg"));
            if (i17 == 5) {
                this.f145731d = true;
                return;
            }
            if (i17 == 2) {
                m mVar3 = this.f145732e;
                if (mVar3 != null) {
                    ((p) mVar3).z(true);
                    return;
                }
                return;
            }
            if (i17 == 4) {
                if (this.f145731d || (mVar2 = this.f145732e) == null) {
                    return;
                }
                ((p) mVar2).z(true);
                return;
            }
            if (i17 == 3) {
                if (this.f145733f != null) {
                    this.f145732e = null;
                    ((t0) t0.f344539d).E(this.f145733f, 600L);
                    return;
                }
                return;
            }
            if (i17 != 6 || this.f145731d || (mVar = this.f145732e) == null) {
                return;
            }
            ((p) mVar).z(true);
        }
    }
}
