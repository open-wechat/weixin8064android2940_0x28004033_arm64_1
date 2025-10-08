package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetResponse;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public final class ec<OUT extends JsonComposer> extends dz {

    /* renamed from: a, reason: collision with root package name */
    private Class<OUT> f30672a;

    public ec(Class<OUT> cls) {
        this.f30672a = cls;
    }

    private a<OUT> b(NetResponse netResponse) {
        return new a<>(netResponse, this.f30672a);
    }

    @Override // com.tencent.mapsdk.internal.dz, com.tencent.mapsdk.internal.ed
    public final /* synthetic */ NetResponse a(NetResponse netResponse) {
        return new a(netResponse, this.f30672a);
    }

    public static class a<OUT extends JsonComposer> extends NetResponse {

        /* renamed from: a, reason: collision with root package name */
        public String f30673a;

        /* renamed from: b, reason: collision with root package name */
        public OUT f30674b;

        public a(NetResponse netResponse) {
            clone(netResponse);
            if (netResponse.available()) {
                try {
                    this.f30673a = new String(netResponse.data, netResponse.charset);
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }

        private String a() {
            return this.f30673a;
        }

        private OUT b() {
            return this.f30674b;
        }

        @Override // com.tencent.map.tools.net.NetResponse
        public final boolean available() {
            String str;
            return (!super.available() || (str = this.f30673a) == null || TextUtils.isEmpty(str)) ? false : true;
        }

        public a(NetResponse netResponse, Class<OUT> cls) {
            clone(netResponse);
            if (netResponse.available()) {
                try {
                    String str = new String(netResponse.data, netResponse.charset);
                    this.f30673a = str;
                    this.f30674b = (OUT) JsonUtils.parseToModel(str, cls, new Object[0]);
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
    }
}
