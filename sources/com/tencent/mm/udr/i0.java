package com.tencent.mm.udr;

import android.os.Bundle;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes.dex */
public final class i0 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f184910a;

    public i0(com.tencent.mm.ipcinvoker.r rVar) {
        this.f184910a = rVar;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        Bundle bundle = new Bundle();
        bundle.putString("state", "fail");
        bundle.putString("projectId", projectId);
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        bundle.putInt("errNo", i16);
        bundle.putInt("errCode", i17);
        bundle.putInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, i18);
        this.f184910a.a(bundle);
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        Bundle bundle = new Bundle();
        bundle.putString("state", oa.b.SUCCESS);
        bundle.putString("projectId", projectId);
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name);
        bundle.putInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, i16);
        this.f184910a.a(bundle);
    }
}
