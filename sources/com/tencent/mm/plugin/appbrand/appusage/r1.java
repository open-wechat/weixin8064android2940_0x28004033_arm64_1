package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.List;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class r1 extends bv4.w implements a6 {

    /* renamed from: d */
    public final ht4.q0 f72141d = new j1(this);

    public final List aa(int i16, int i17, long j16) {
        Bundle bundle = new Bundle();
        bundle.putInt("count", i16);
        bundle.putInt("versionType", i17);
        bundle.putLong("maxUpdateTime", j16);
        Parcel parcel = (Parcel) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, bundle, l1.class);
        if (parcel == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i16);
        parcel.readTypedList(arrayList, LocalUsageInfo.CREATOR);
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public List ad(long j16, int i16) {
        return aa(i16, Integer.MAX_VALUE, j16);
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var) {
        add(o0Var, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public int getCount() {
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, k1.class);
        if (iPCInteger == null) {
            return 0;
        }
        return iPCInteger.f64404d;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public List m0(int i16) {
        return y9(i16, Integer.MAX_VALUE);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public boolean p0(String str, int i16) {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppIdentity(str, i16), q1.class);
        if (iPCBoolean == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    @Override // ht4.j0
    public void remove(ht4.o0 o0Var) {
        this.f72141d.remove(o0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.a6
    public List y9(int i16, int i17) {
        return aa(i16, i17, Database.DictDefaultMatchValue);
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var, Looper looper) {
        this.f72141d.add(o0Var, looper);
    }
}
