package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.mmdata.rpt.AppMsgImageLaunchStruct;
import com.tencent.mm.autogen.mmdata.rpt.AppMsgImageShareStruct;
import com.tencent.mm.plugin.appbrand.service.g4;
import java.io.UnsupportedEncodingException;

@cv4.b
/* loaded from: classes14.dex */
public final class h0 extends bv4.w implements g4 {
    public void aa(String userName, int i16, int i17, String chatName, int i18, String sessionId, long j16, int i19, String launchAppId, String launchPath, String imageKey) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(chatName, "chatName");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(launchAppId, "launchAppId");
        kotlin.jvm.internal.o.g(launchPath, "launchPath");
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        AppMsgImageLaunchStruct appMsgImageLaunchStruct = new AppMsgImageLaunchStruct();
        appMsgImageLaunchStruct.f52584d = appMsgImageLaunchStruct.b("UserName", userName, true);
        appMsgImageLaunchStruct.f52585e = new rj.v(i16).longValue();
        appMsgImageLaunchStruct.f52586f = i17;
        appMsgImageLaunchStruct.f52587g = appMsgImageLaunchStruct.b("ChatName", fa(chatName), true);
        appMsgImageLaunchStruct.f52588h = i18;
        appMsgImageLaunchStruct.f52589i = appMsgImageLaunchStruct.b("SessionId", sessionId, true);
        appMsgImageLaunchStruct.f52590j = j16;
        appMsgImageLaunchStruct.f52591k = i19;
        appMsgImageLaunchStruct.f52595o = appMsgImageLaunchStruct.b("ImageKey", imageKey, true);
        appMsgImageLaunchStruct.f52593m = appMsgImageLaunchStruct.b("LaunchAppId", launchAppId, true);
        appMsgImageLaunchStruct.f52594n = appMsgImageLaunchStruct.b("LaunchPath", launchPath, true);
        appMsgImageLaunchStruct.k();
    }

    public void da(String userName, int i16, String chatName, int i17, String sessionId, long j16, String currentAppId, String currentPath, String imageSrc, String shareAppId, String sharePath, String imageKey) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(chatName, "chatName");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(currentAppId, "currentAppId");
        kotlin.jvm.internal.o.g(currentPath, "currentPath");
        kotlin.jvm.internal.o.g(imageSrc, "imageSrc");
        kotlin.jvm.internal.o.g(shareAppId, "shareAppId");
        kotlin.jvm.internal.o.g(sharePath, "sharePath");
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        AppMsgImageShareStruct appMsgImageShareStruct = new AppMsgImageShareStruct();
        appMsgImageShareStruct.f52603d = appMsgImageShareStruct.b("Username", userName, true);
        appMsgImageShareStruct.f52604e = 1;
        appMsgImageShareStruct.f52605f = i16;
        appMsgImageShareStruct.f52606g = appMsgImageShareStruct.b("ChatName", fa(chatName), true);
        appMsgImageShareStruct.f52607h = i17;
        appMsgImageShareStruct.f52608i = appMsgImageShareStruct.b("SessionId", sessionId, true);
        appMsgImageShareStruct.f52609j = j16;
        appMsgImageShareStruct.f52610k = appMsgImageShareStruct.b("CurrentAppId", currentAppId, true);
        appMsgImageShareStruct.f52611l = appMsgImageShareStruct.b("CurrentPath", currentPath, true);
        appMsgImageShareStruct.f52612m = appMsgImageShareStruct.b("ImageSrc", imageSrc, true);
        appMsgImageShareStruct.f52613n = appMsgImageShareStruct.b("ShareAppId", shareAppId, true);
        appMsgImageShareStruct.f52614o = appMsgImageShareStruct.b("SharePath", sharePath, true);
        appMsgImageShareStruct.f52615p = appMsgImageShareStruct.b("ImageKey", imageKey, true);
        appMsgImageShareStruct.k();
    }

    public final String fa(String str) throws UnsupportedEncodingException {
        if (str.length() > 1024) {
            str = str.substring(0, 1024);
            kotlin.jvm.internal.o.f(str, "substring(...)");
        }
        if (!wk5.n0.y(str, ",", false)) {
            return str;
        }
        String strB = eo.r0.b(str, rv.f32703b);
        return strB == null ? "" : strB;
    }
}
