package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class y implements gj4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f165276a;

    public y(l lVar) {
        this.f165276a = lVar;
    }

    @Override // gj4.e
    public void c(String str, String str2, Map map) {
        m2.j("MicroMsg.TopStory.TopStoryWebViewJSApi", "doCallBack, callbackId:%s, ret:%s, retValue:%s", str, str2, map);
        HashMap map2 = new HashMap();
        map2.put("err_msg", str2);
        if (map != null) {
            map2.putAll(map);
        }
        this.f165276a.n(str, map2);
    }
}
