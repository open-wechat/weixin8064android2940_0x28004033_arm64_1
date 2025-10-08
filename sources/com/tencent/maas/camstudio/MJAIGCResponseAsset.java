package com.tencent.maas.camstudio;

import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class MJAIGCResponseAsset {

    /* renamed from: a, reason: collision with root package name */
    public final List f29355a;

    /* renamed from: b, reason: collision with root package name */
    public final h f29356b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f29357c;

    public MJAIGCResponseAsset(List list, h hVar, Map map) {
        this.f29355a = list;
        this.f29356b = hVar;
        this.f29357c = map;
    }

    public Map<String, String> getExtraParams() {
        return this.f29357c;
    }

    public List<MJAIGCResponseMediaFile> getMediaFiles() {
        return this.f29355a;
    }

    public int getSpliceTypeValue() {
        return this.f29356b.f29465d;
    }
}
