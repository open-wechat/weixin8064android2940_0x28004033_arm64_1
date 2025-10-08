package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.plugin.appbrand.xweb_ext.video.AppBrandWeishiVideoOperation;

/* loaded from: classes7.dex */
final class tg implements com.tencent.mm.ipcinvoker.j {
    private tg() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandWeishiVideoOperation appBrandWeishiVideoOperation = (AppBrandWeishiVideoOperation) obj;
        if (appBrandWeishiVideoOperation != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgWeishiVideo", "[weishi] invoke, cache video", null);
            p71.a aVar = p71.a.f325564e;
            ((p71.h) aVar.f325565d).n(appBrandWeishiVideoOperation.f86891d, appBrandWeishiVideoOperation.f86892e, appBrandWeishiVideoOperation.f86893f);
        }
    }
}
