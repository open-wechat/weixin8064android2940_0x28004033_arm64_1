package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetResponse;
import java.io.File;

/* loaded from: classes11.dex */
public final class ea extends dz {

    /* renamed from: a, reason: collision with root package name */
    private String f30665a;

    /* renamed from: b, reason: collision with root package name */
    private String f30666b;

    public static class a extends NetResponse {

        /* renamed from: a, reason: collision with root package name */
        private File f30667a;

        public a(NetResponse netResponse, String str, String str2) {
            clone(netResponse);
            if (netResponse.available()) {
                this.f30667a = new File(str, str2);
                File file = new File(str, str2 + ".tmp");
                ks.b(file);
                if (ks.a(file) && ks.a(file, netResponse.data) && ks.a(file, this.f30667a)) {
                    ks.b(file);
                }
            }
        }

        private File a() {
            return this.f30667a;
        }

        @Override // com.tencent.map.tools.net.NetResponse
        public final boolean available() {
            File file;
            return super.available() && (file = this.f30667a) != null && file.exists();
        }
    }

    public ea(String str) {
        this.f30665a = str;
    }

    private a b(NetResponse netResponse) {
        return new a(netResponse, this.f30666b, this.f30665a);
    }

    @Override // com.tencent.mapsdk.internal.dz, com.tencent.mapsdk.internal.ed
    public final Object[] a(int[] iArr, Object[] objArr) {
        if (objArr != null && iArr != null && iArr.length == 1 && objArr.length > 0) {
            Object obj = objArr[iArr[0]];
            if (obj instanceof String) {
                this.f30666b = String.valueOf(obj);
            }
        }
        return super.a(iArr, objArr);
    }

    @Override // com.tencent.mapsdk.internal.dz, com.tencent.mapsdk.internal.ed
    public final /* synthetic */ NetResponse a(NetResponse netResponse) {
        return new a(netResponse, this.f30666b, this.f30665a);
    }
}
