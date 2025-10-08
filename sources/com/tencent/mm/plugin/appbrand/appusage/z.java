package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.List;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class z extends bv4.w implements y5, ht4.j0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f72252d = b0.f71984a;

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int Fc(String str, int i16, boolean z16) {
        return Fc(str, i16, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean Ff(String str, int i16) {
        IPCBoolean iPCBoolean;
        if ((str == null || str.length() == 0) || (iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppIdentity(str, i16), l6.class)) == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean N1(String str, int i16) {
        IPCBoolean iPCBoolean;
        if ((str == null || str.length() == 0) || (iPCBoolean = (IPCBoolean) df0.a.d(new AppIdentity(str, i16), y.f72247a)) == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public List Ng(int i16, x5 x5Var) {
        return Zc(i16, x5Var, Integer.MAX_VALUE);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int P6() {
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, f6.class);
        return iPCInteger != null ? iPCInteger.f64404d : x2.h();
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean Z1(String str, int i16) {
        IPCBoolean iPCBoolean;
        if ((str == null || str.length() == 0) || (iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppIdentity(str, i16), e6.class)) == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public List Zc(int i16, x5 x5Var, int i17) {
        Parcel parcel = (Parcel) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new QueryParams(i16, x5Var, i17), j6.class);
        if (parcel == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, LocalUsageInfo.CREATOR);
        return arrayList;
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var) {
        this.f72252d.add(o0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int getCount() {
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, q3.class);
        if (iPCInteger != null) {
            return iPCInteger.f64404d;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    /* renamed from: if */
    public boolean mo102if(List list, int i16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int mb(String str, int i16) {
        IPCInteger iPCInteger;
        if ((str == null || str.length() == 0) || (iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppIdentity(str, i16), a.class)) == null) {
            return -1;
        }
        return iPCInteger.f64404d;
    }

    @Override // ht4.j0
    public void remove(ht4.o0 o0Var) {
        this.f72252d.remove(o0Var);
    }

    @Override // ht4.j0
    public void add(String str, ht4.o0 o0Var) {
        this.f72252d.add(str, o0Var);
    }
}
