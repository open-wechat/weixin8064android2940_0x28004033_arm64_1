package com.tencent.mm.ipcinvoker.wx_extension.abtest;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.model.newabtest.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.c;
import rg0.j1;

/* loaded from: classes8.dex */
class a implements k0 {
    private a() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        if (!j1.i().f345513a.f345603d || !j1.b().f345558p) {
            m2.e("MicroMsg.IPCInvokeTask_GetABTestItem", "kernel or account not ready.", null);
            return null;
        }
        c cVarG0 = a0.da().G0(iPCString.f64406d);
        Bundle bundle = new Bundle();
        bundle.putString("layerId", cVarG0.field_layerId);
        bundle.putString("business", cVarG0.field_business);
        bundle.putString("expId", cVarG0.field_expId);
        bundle.putString("rawXML", cVarG0.field_rawXML);
        bundle.putLong("startTime", cVarG0.field_startTime);
        bundle.putLong("endTime", cVarG0.field_endTime);
        bundle.putLong("sequence", cVarG0.field_sequence);
        bundle.putInt("prioritylevel", cVarG0.field_prioritylevel);
        bundle.putBoolean("needReport", cVarG0.field_needReport);
        return bundle;
    }
}
