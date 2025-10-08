package com.tencent.maas.camstudio;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes6.dex */
public class MJAIGCSubmitRequest {

    /* renamed from: a, reason: collision with root package name */
    public final String f29362a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29363b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29364c;

    /* renamed from: d, reason: collision with root package name */
    public final MJAIGCRequestAsset[] f29365d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f29366e;

    public MJAIGCSubmitRequest(String str, String str2, String str3, Object[] objArr) {
        this(str, str2, str3, objArr, Collections.emptyMap());
    }

    public String toString() {
        return "MJAIGCSubmitRequest{requestID='" + this.f29362a + "', templateID='" + this.f29363b + "', aigcServiceID='" + this.f29364c + "', assets=" + this.f29365d + '}';
    }

    public MJAIGCSubmitRequest(String str, String str2, String str3, Object[] objArr, Map<String, String> map) {
        MJAIGCRequestAsset[] mJAIGCRequestAssetArr;
        this.f29362a = str;
        this.f29363b = str2;
        this.f29364c = str3;
        if (objArr == null) {
            mJAIGCRequestAssetArr = null;
        } else {
            mJAIGCRequestAssetArr = new MJAIGCRequestAsset[objArr.length];
            for (int i16 = 0; i16 < objArr.length; i16++) {
                mJAIGCRequestAssetArr[i16] = (MJAIGCRequestAsset) objArr[i16];
            }
        }
        this.f29365d = mJAIGCRequestAssetArr;
        this.f29366e = map == null ? Collections.emptyMap() : map;
    }
}
