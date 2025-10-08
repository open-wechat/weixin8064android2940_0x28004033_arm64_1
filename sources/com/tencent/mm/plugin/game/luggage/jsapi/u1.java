package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.Map;

/* loaded from: classes.dex */
public class u1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ Map f131340d;

    /* renamed from: e */
    public final /* synthetic */ zc.b f131341e;

    public u1(x1 x1Var, Map map, zc.b bVar) {
        this.f131340d = map;
        this.f131341e = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        JsApiOpenBusinessView$OpenWxAppData jsApiOpenBusinessView$OpenWxAppData = (JsApiOpenBusinessView$OpenWxAppData) obj;
        int i16 = jsApiOpenBusinessView$OpenWxAppData.f131165d.getInt("errCode");
        zc.b bVar = this.f131341e;
        Map map = this.f131340d;
        if (i16 == -4) {
            bVar.b("openBusinessView:fail invalid businessType", map);
            return;
        }
        if (i16 == -3) {
            bVar.b("openBusinessView:fail cancel", map);
            return;
        }
        if (i16 == -2) {
            bVar.b("openBusinessView:fail request CGI error", map);
        } else if (i16 != 0) {
            bVar.b("openBusinessView:fail system error", map);
        } else {
            map.put(WxaLiteAppInfo.KEY_EXTRA_DATA, jsApiOpenBusinessView$OpenWxAppData.f131165d.get(WxaLiteAppInfo.KEY_EXTRA_DATA));
            bVar.b("openBusinessView:ok", map);
        }
    }
}
