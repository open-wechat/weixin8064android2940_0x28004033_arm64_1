package com.tencent.mm.plugin.appbrand.profile;

import com.luggage.trace.ProfileInfo;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "appId", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class n<InputType, ResultType> implements k0 {

    /* renamed from: a */
    public static final n f82598a = new n();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        ProfileInfo profileInfoH;
        String jsonString;
        jc1.b bVarC = jc1.l.c(((IPCString) obj).f64406d);
        String str = "";
        if (bVarC != null) {
            bVarC.e("");
            profileInfoH = bVarC.h();
        } else {
            profileInfoH = null;
        }
        if (profileInfoH != null && (jsonString = profileInfoH.toJsonString()) != null) {
            str = jsonString;
        }
        return new IPCString(str);
    }
}
