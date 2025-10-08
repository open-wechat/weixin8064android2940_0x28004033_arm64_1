package com.tencent.mapsdk.internal;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class su extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = ProviderConstants.API_COLNAME_FEATURE_VERSION)
    public int f32965a = 0;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = ConstantsKinda.INTENT_LITEAPP_PATH)
    public String f32966b;

    private String a() {
        return this.f32966b;
    }

    private int b() {
        return this.f32965a;
    }

    private void a(String str) {
        this.f32966b = str;
    }

    private void a(int i16) {
        this.f32965a = i16;
    }
}
