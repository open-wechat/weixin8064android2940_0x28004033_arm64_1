package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import dl.au;
import kotlin.Metadata;
import nt0.w6;
import nt0.x7;
import r53.i3;
import rg0.j1;
import tw4.e1;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/profile/h0;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class h0 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        ProfileResult profileResult = new ProfileResult();
        if (!(request instanceof ProfileRequest)) {
            m2.s("ProfileTask", "handleRequest, request not instance of ProfileRequest", null);
            profileResult.f77881d = 0;
            finishProcess(profileResult);
            return;
        }
        if (!j1.b().n()) {
            m2.e("ProfileTask", "handleRequest, MMKernel.account().hasLogin() is false", null);
            profileResult.f77881d = 0;
            finishProcess(profileResult);
            return;
        }
        ProfileRequest profileRequest = (ProfileRequest) request;
        int i16 = profileRequest.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String();
        String str = profileRequest.getGl.d4.COL_USERNAME java.lang.String();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().g0(str);
        }
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            m2.j("ProfileTask", "handleRequest, request contact info", null);
            ((w6) x7.a()).a(str, "", new f0(this, profileResult, e1.P(getActivityContext(), getActivityContext().getString(R.string.yv), getActivityContext().getString(R.string.zq), true, true, new g0(str, profileResult, this)), i16));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        profileResult.f77883f = d3VarN.h1();
        if (d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ',' + i16);
            profileResult.f77882e = profileResult.f77882e | 1;
            intent.putExtra("Contact_Scene", i16);
        }
        if (d3VarN.u2()) {
            profileResult.f77882e |= 2;
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = str;
            setLocalQQMobileEvent.e();
        }
        profileResult.f77881d = 1;
        finishProcess(profileResult);
    }
}
