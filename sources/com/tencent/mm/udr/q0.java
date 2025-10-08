package com.tencent.mm.udr;

import android.os.Bundle;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public final class q0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wv4.i f184919d;

    public q0(wv4.i iVar) {
        this.f184919d = iVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        boolean zO = wk5.i0.o(bundle.getString("state"), oa.b.SUCCESS, false, 2, null);
        wv4.i iVar = this.f184919d;
        if (zO) {
            if (iVar != null) {
                String string = bundle.getString("projectId");
                kotlin.jvm.internal.o.d(string);
                String string2 = bundle.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                kotlin.jvm.internal.o.d(string2);
                iVar.c(string, string2, bundle.getInt(ProviderConstants.API_COLNAME_FEATURE_VERSION));
                return;
            }
            return;
        }
        if (iVar != null) {
            int i16 = bundle.getInt("errNo");
            int i17 = bundle.getInt("errCode");
            String string3 = bundle.getString("projectId");
            kotlin.jvm.internal.o.d(string3);
            iVar.a(i16, i17, string3, bundle.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME), bundle.getInt(ProviderConstants.API_COLNAME_FEATURE_VERSION));
        }
    }
}
