package p11;

import com.google.android.gms.dynamite.ProviderConstants;
import gc1.d;
import gl.k0;
import ht4.e0;

/* loaded from: classes8.dex */
public class c extends k0 implements d {
    public static final e0 A;

    /* renamed from: z, reason: collision with root package name */
    public static final String[] f323667z;

    static {
        String[] strArr = {"appId", ProviderConstants.API_COLNAME_FEATURE_VERSION, "packageType", "packageKey"};
        f323667z = strArr;
        e0 e0VarInitAutoDBInfo = k0.initAutoDBInfo(k0.class);
        A = e0VarInitAutoDBInfo;
        e0VarInitAutoDBInfo.f264829e += gc1.c.a(strArr);
    }

    @Override // gl.k0, ht4.f0
    public e0 getDBInfo() {
        return A;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f323667z;
    }
}
