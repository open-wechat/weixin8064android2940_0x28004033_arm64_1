package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.map.tools.net.http.HttpProxyRule;
import java.util.List;

/* loaded from: classes11.dex */
public class cq extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "privacy_protection")
    public boolean f30594a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "http_proxy")
    public List<HttpProxyRule> f30595b;
}
