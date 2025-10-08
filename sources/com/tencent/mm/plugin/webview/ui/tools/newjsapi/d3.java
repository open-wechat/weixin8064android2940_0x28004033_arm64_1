package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.fav.api.DelFavoriteData;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/d3;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/plugin/fav/api/DelFavoriteData;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class d3 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        DelFavoriteData delFavoriteData = (DelFavoriteData) obj;
        if (delFavoriteData == null) {
            return new IPCInteger(2);
        }
        String str = delFavoriteData.f94678d;
        if (str == null) {
            kotlin.jvm.internal.o.o("excerptKeys");
            throw null;
        }
        String str2 = delFavoriteData.f94679e;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("pageKey");
            throw null;
        }
        String str3 = delFavoriteData.f94680f;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("initUrl");
            throw null;
        }
        String str4 = delFavoriteData.f94681g;
        if (str4 == null) {
            kotlin.jvm.internal.o.o("srcDisplayName");
            throw null;
        }
        String str5 = delFavoriteData.f94682h;
        if (str5 == null) {
            kotlin.jvm.internal.o.o("itemShowTypeStr");
            throw null;
        }
        String str6 = delFavoriteData.f94683i;
        if (str6 == null) {
            kotlin.jvm.internal.o.o("srcUserName");
            throw null;
        }
        String str7 = delFavoriteData.f94684m;
        if (str7 != null) {
            return new IPCInteger(n4.f176254d.h(str, str2, str3, str4, str5, str6, str7));
        }
        kotlin.jvm.internal.o.o("jsUserName");
        throw null;
    }
}
