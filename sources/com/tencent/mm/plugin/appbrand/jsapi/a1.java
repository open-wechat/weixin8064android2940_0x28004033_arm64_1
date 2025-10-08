package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "kotlin.jvm.PlatformType", "appIdHolder", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
final class a1<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a1 f74259a = new a1();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String str = ((IPCString) obj).f64406d;
        com.tencent.mm.pluginsdk.model.app.m mVarG = ((ds.i0) bv4.n0.c(ds.i0.class)) != null ? com.tencent.mm.pluginsdk.model.app.w.g(str) : null;
        String str2 = mVarG != null ? mVarG.field_packageName : null;
        boolean zF = str2 == null ? false : com.tencent.mm.pluginsdk.model.app.k1.f(com.tencent.mm.sdk.platformtools.a3.f181960a, str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CheckIsThirdAppInstalledLogic", "checkByAppId, theAppId: " + str + ", packageName: " + str2 + ", isInstalled: " + zF, null);
        return new IPCBoolean(zF);
    }
}
