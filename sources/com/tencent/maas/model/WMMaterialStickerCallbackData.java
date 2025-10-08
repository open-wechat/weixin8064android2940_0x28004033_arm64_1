package com.tencent.maas.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class WMMaterialStickerCallbackData {

    /* renamed from: a, reason: collision with root package name */
    public final long f29808a;

    /* renamed from: b, reason: collision with root package name */
    public final List f29809b = new ArrayList();

    public WMMaterialStickerCallbackData(long j16, Object[] objArr) {
        this.f29808a = j16;
        for (Object obj : objArr) {
            this.f29809b.add((WMMaterialInfo) obj);
        }
    }

    public long getCategoryID() {
        return this.f29808a;
    }

    public List<WMMaterialInfo> getMaterialInfos() {
        return this.f29809b;
    }
}
