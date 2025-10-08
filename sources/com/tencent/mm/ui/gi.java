package com.tencent.mm.ui;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class gi implements mx0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f195547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SingleChatInfoUI f195548b;

    public gi(SingleChatInfoUI singleChatInfoUI, Context context) {
        this.f195548b = singleChatInfoUI;
        this.f195547a = context;
    }

    @Override // mx0.x
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "doCloseConversation success", null);
        Context context = this.f195547a;
        tw4.u7.i(context, context.getResources().getString(R.string.hep), R.raw.icons_filled_done);
        rd5.u0 u0Var = rd5.t0.f344539d;
        fi fiVar = new fi(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(fiVar, 2000L, false);
    }

    @Override // mx0.x
    public void b(int i16, int i17, int i18, String str, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SingleChatInfoUI", "doCloseConversation failed errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        Context context = this.f195547a;
        tw4.u7.i(context, context.getResources().getString(R.string.hen), R.raw.ic_filled_loading_fail);
    }
}
