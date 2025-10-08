package h21;

import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;

/* loaded from: classes8.dex */
public abstract class f0 {
    public static final LaunchParcel a(AppBrandInitConfigWC appBrandInitConfigWC) {
        kotlin.jvm.internal.o.g(appBrandInitConfigWC, "<this>");
        LaunchParcel launchParcel = new LaunchParcel();
        launchParcel.f80015d = appBrandInitConfigWC.f28810x;
        launchParcel.f80016e = appBrandInitConfigWC.f72848d;
        int i16 = appBrandInitConfigWC.f72884w2;
        int i17 = appBrandInitConfigWC.L;
        if (i16 > i17) {
            launchParcel.f80017f = i16;
        } else {
            launchParcel.f80017f = i17;
        }
        launchParcel.f80018g = appBrandInitConfigWC.f72851g;
        launchParcel.f80020i = appBrandInitConfigWC.f72853i;
        launchParcel.f80024o = appBrandInitConfigWC.R1;
        launchParcel.f80025p = appBrandInitConfigWC.D;
        LaunchParamsOptional launchParamsOptional = new LaunchParamsOptional();
        launchParamsOptional.f66310e = appBrandInitConfigWC.C;
        launchParamsOptional.f66309d = appBrandInitConfigWC.B;
        launchParamsOptional.f66312g = appBrandInitConfigWC.E;
        launchParcel.f80028q = launchParamsOptional;
        launchParcel.f80035u = appBrandInitConfigWC.S;
        launchParcel.f80036v = appBrandInitConfigWC.T;
        launchParcel.f80037w = appBrandInitConfigWC.V;
        launchParcel.G = appBrandInitConfigWC.f72867f2;
        launchParcel.f80031r1 = appBrandInitConfigWC.f28802s1;
        return launchParcel;
    }
}
