package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import java.io.IOException;
import wq4.z86;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a */
    public static final c f178957a = new c();

    /* renamed from: b */
    public static final oh5.g f178958b = oh5.h.a(b.f178952d);

    public final String a() {
        int iD;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (!nt4.d.f314665h) {
            iD = w4.d(context);
        } else if (nt4.d.f314662e == -100) {
            iD = w4.d(context);
            nt4.d.f314662e = iD;
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            com.tencent.mm.sdk.platformtools.m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + nt4.d.f314662e, null);
            iD = nt4.d.f314662e;
        }
        return iD != 0 ? iD != 1 ? iD != 2 ? iD != 3 ? iD != 4 ? iD != 5 ? LiteAppCenter.FRAMEWORK_TYPE_NONE : "5g" : "4g" : "3g" : "2g" : "wifi" : Platform.UNKNOWN;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.nl b() throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r4 = this;
            java.lang.String r0 = "brandService"
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.M(r0)
            java.lang.String r1 = "getSingleMMKV(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.String r1 = "k_TimelinePersonalCenterSettingInfo"
            boolean r2 = r0.f(r1)
            if (r2 == 0) goto L3d
            byte[] r0 = r0.j(r1)
            if (r0 == 0) goto L3d
            int r1 = r0.length
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L20
            r1 = r2
            goto L21
        L20:
            r1 = r3
        L21:
            r1 = r1 ^ r2
            if (r1 == 0) goto L3d
            java.lang.Class<wq4.nl> r1 = wq4.nl.class
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Exception -> L33
            r2 = r1
            com.tencent.mm.protobuf.f r2 = (com.tencent.mm.protobuf.f) r2     // Catch: java.lang.Exception -> L33
            r2.parseFrom(r0)     // Catch: java.lang.Exception -> L33
            com.tencent.mm.protobuf.f r1 = (com.tencent.mm.protobuf.f) r1     // Catch: java.lang.Exception -> L33
            goto L3e
        L33:
            r0 = move-exception
            java.lang.String r1 = "decode ProtoBuffer"
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r3 = "MultiProcessMMKV.decodeProtoBuffer"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r1, r2)
        L3d:
            r1 = 0
        L3e:
            wq4.nl r1 = (wq4.nl) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.c.b():wq4.nl");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.z86 c() throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r4 = this;
            java.lang.String r0 = "brandService"
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.M(r0)
            java.lang.String r1 = "getSingleMMKV(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.String r1 = "k_TimelineSettingInfo"
            boolean r2 = r0.f(r1)
            if (r2 == 0) goto L3d
            byte[] r0 = r0.j(r1)
            if (r0 == 0) goto L3d
            int r1 = r0.length
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L20
            r1 = r2
            goto L21
        L20:
            r1 = r3
        L21:
            r1 = r1 ^ r2
            if (r1 == 0) goto L3d
            java.lang.Class<wq4.z86> r1 = wq4.z86.class
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Exception -> L33
            r2 = r1
            com.tencent.mm.protobuf.f r2 = (com.tencent.mm.protobuf.f) r2     // Catch: java.lang.Exception -> L33
            r2.parseFrom(r0)     // Catch: java.lang.Exception -> L33
            com.tencent.mm.protobuf.f r1 = (com.tencent.mm.protobuf.f) r1     // Catch: java.lang.Exception -> L33
            goto L3e
        L33:
            r0 = move-exception
            java.lang.String r1 = "decode ProtoBuffer"
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r3 = "MultiProcessMMKV.decodeProtoBuffer"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r1, r2)
        L3d:
            r1 = 0
        L3e:
            wq4.z86 r1 = (wq4.z86) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.c.c():wq4.z86");
    }

    public final boolean d() {
        mf1.h hVar = (mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa();
        boolean zK = hVar.k();
        boolean zI = hVar.i();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizCommUtil", "isHeadsetOn isHeadsetPlugged:" + zK + " isBluetoothOn:" + zI, null);
        return zK || zI;
    }

    public final boolean e(int i16) {
        for (Integer num : (Integer[]) ((oh5.n) f178958b).getValue()) {
            if ((num.intValue() & i16) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void f(boolean z16) {
        try {
            r4.M("brandService").putBoolean("k_CreationCenterNotifySwitch", z16);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizCommUtil", "setCreationCenterNotifySwitch ex %s", e16.getMessage());
        }
    }

    public final void g(z86 z86Var) {
        if (z86Var == null) {
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizCommUtil", "setTimelineSettingInfo bitSet = " + z86Var.f415848d, null);
            r4.M("brandService").D("k_TimelineSettingInfo", z86Var.toByteArray());
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizCommUtil", "encode TimelineSettingInfo ex %s", e16.getMessage());
        }
    }
}
