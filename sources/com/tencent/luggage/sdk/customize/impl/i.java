package com.tencent.luggage.sdk.customize.impl;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "kotlin.jvm.PlatformType", "<anonymous parameter 0>", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
final class i<InputType, ResultType> implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i f28852a = new i();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int iG8 = n.f28858e.G8();
        m2.j("MicroMsg.AppBrand.LuggageBLEScanStats", "invoke, recordScanStart, id: " + iG8, null);
        return new IPCInteger(iG8);
    }
}
