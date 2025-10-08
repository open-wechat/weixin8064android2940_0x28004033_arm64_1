package com.tencent.xweb.sys;

import android.util.Log;
import com.tencent.xweb.o2;
import gg5.w3;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;
import org.chromium.support_lib_boundary.util.Features;
import s5.e0;
import s5.g0;

/* loaded from: classes6.dex */
public class c implements zf5.d {

    /* renamed from: a, reason: collision with root package name */
    public final r5.b f204539a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f204540b = new ConcurrentHashMap();

    public c() {
        if (!o2.c() || !r5.n.a(Features.MULTI_PROFILE)) {
            w3.f("SysProfileStoreWrapper", "SysProfileStoreWrapper not used, isSupportMultiProfile:" + o2.c() + ", isFeatureSupported:" + r5.n.a(Features.MULTI_PROFILE));
            return;
        }
        try {
            if (!e0.f351883g.b()) {
                throw e0.a();
            }
            if (s5.u.f351893b == null) {
                s5.u.f351893b = new s5.u(g0.f351885a.getProfileStore());
            }
            this.f204539a = s5.u.f351893b;
        } catch (Exception e16) {
            String stackTraceString = Log.getStackTraceString(e16);
            w3.g("SysProfileStoreWrapper", "Create sys profile store failed." + stackTraceString);
            dg5.g.a(4, stackTraceString, 3, gg5.f.b());
        }
    }

    @Override // zf5.d
    public zf5.c getOrCreateProfile(String str) {
        if (this.f204539a == null) {
            w3.c("SysProfileStoreWrapper", "getOrCreateProfile failed, mProfileStore is null");
            return null;
        }
        b bVar = (b) ((ConcurrentHashMap) this.f204540b).get(str);
        if (bVar == null) {
            synchronized (this.f204540b) {
                s5.u uVar = (s5.u) this.f204539a;
                uVar.getClass();
                if (!e0.f351883g.b()) {
                    throw e0.a();
                }
                bVar = new b(new s5.t((ProfileBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(ProfileBoundaryInterface.class, uVar.f351894a.getOrCreateProfile(str))));
                ((ConcurrentHashMap) this.f204540b).put(str, bVar);
            }
        }
        w3.f("SysProfileStoreWrapper", "getOrCreateProfile, name:" + str + ", profile:" + bVar);
        return bVar;
    }
}
