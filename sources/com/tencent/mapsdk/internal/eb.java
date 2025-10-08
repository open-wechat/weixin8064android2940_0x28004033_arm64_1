package com.tencent.mapsdk.internal;

import com.qq.taf.jce.MapJceStruct;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public final class eb<IN extends MapJceStruct, OUT extends MapJceStruct> extends dz {

    /* renamed from: a */
    private Class<IN> f30668a;

    /* renamed from: b */
    private Class<OUT> f30669b;

    /* renamed from: c */
    private MapJceStruct f30670c;

    public static class a<OUT extends MapJceStruct> extends NetResponse {

        /* renamed from: a */
        public OUT f30671a;

        public a(NetResponse netResponse, Class<OUT> cls) {
            clone(netResponse);
            byte[] bArr = netResponse.data;
            if (bArr != null) {
                m mVar = new m(bArr);
                OUT out = (OUT) hp.a(cls, new Object[0]);
                this.f30671a = out;
                if (out != null) {
                    out.readFrom(mVar);
                }
            }
            LogUtil.c(kx.f31645h, "[JCE-RESP]:" + this.f30671a);
        }

        private OUT a() {
            return this.f30671a;
        }

        @Override // com.tencent.map.tools.net.NetResponse
        public final boolean available() {
            return super.available() && this.f30671a != null;
        }
    }

    public eb(Class<IN> cls, Class<OUT> cls2) {
        this.f30668a = cls;
        this.f30669b = cls2;
    }

    private a<OUT> b(NetResponse netResponse) {
        return new a<>(netResponse, this.f30669b);
    }

    @Override // com.tencent.mapsdk.internal.dz, com.tencent.mapsdk.internal.ed
    public final Object[] a(int[] iArr, Object[] objArr) {
        if (objArr != null && iArr != null && iArr.length > 0 && objArr.length > 0) {
            List listAsList = Arrays.asList(objArr);
            int i16 = iArr[0];
            int i17 = iArr.length == 1 ? i16 : iArr[1];
            if (objArr.length - 1 >= i17 && i16 >= 0) {
                MapJceStruct mapJceStruct = (MapJceStruct) hp.a(this.f30668a, Arrays.copyOfRange(objArr, i16, i17 + 1));
                this.f30670c = mapJceStruct;
                byte[] byteArray = new byte[0];
                if (mapJceStruct != null) {
                    byteArray = mapJceStruct.toByteArray();
                }
                ArrayList arrayList = new ArrayList();
                for (int i18 = 0; i18 < listAsList.size(); i18++) {
                    if (i18 < i16 || i18 > i17) {
                        arrayList.add(listAsList.get(i18));
                    } else if (i18 == i17) {
                        arrayList.add(byteArray);
                    }
                }
                return arrayList.toArray();
            }
        }
        return super.a(iArr, objArr);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("JceResolver{inJce=");
        stringBuffer.append(this.f30670c);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    @Override // com.tencent.mapsdk.internal.dz, com.tencent.mapsdk.internal.ed
    public final /* synthetic */ NetResponse a(NetResponse netResponse) {
        return new a(netResponse, this.f30669b);
    }
}
