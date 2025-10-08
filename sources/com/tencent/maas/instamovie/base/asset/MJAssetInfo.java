package com.tencent.maas.instamovie.base.asset;

import xf.a;
import xf.b;
import xf.c;

/* loaded from: classes6.dex */
public class MJAssetInfo {

    /* renamed from: a, reason: collision with root package name */
    public final a f29626a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29627b;

    /* renamed from: c, reason: collision with root package name */
    public final c f29628c;

    /* renamed from: d, reason: collision with root package name */
    public final b f29629d;

    public MJAssetInfo(a aVar, String str, c cVar) {
        this.f29626a = aVar;
        this.f29627b = str;
        this.f29628c = cVar;
        this.f29629d = b.Image;
    }

    public String getIdentifier() {
        return this.f29627b;
    }

    public a getIdentifierType() {
        return this.f29626a;
    }

    public b getLivePhotoUsage() {
        return this.f29629d;
    }

    public int getMJAssetIdentifierType() {
        return this.f29626a.f422956d;
    }

    public int getMJAssetLivePhotoUsage() {
        return this.f29629d.f422960d;
    }

    public int getMJAssetMediaType() {
        return this.f29628c.f422965d;
    }

    public c getMediaType() {
        return this.f29628c;
    }

    public String toString() {
        return "MJAssetInfo{identifierType=" + this.f29626a + ", Identifier='" + this.f29627b + "', mediaType=" + this.f29628c + ", livePhotoUsage=" + this.f29629d + '}';
    }

    public MJAssetInfo(a aVar, String str, c cVar, b bVar) {
        this.f29626a = aVar;
        this.f29627b = str;
        this.f29628c = cVar;
        this.f29629d = bVar;
    }

    public MJAssetInfo(int i16, String str, int i17) {
        a aVar;
        a[] aVarArrValues = a.values();
        int length = aVarArrValues.length;
        int i18 = 0;
        while (true) {
            if (i18 < length) {
                aVar = aVarArrValues[i18];
                if (aVar.f422956d == i16) {
                    break;
                } else {
                    i18++;
                }
            } else {
                aVar = a.Unknown;
                break;
            }
        }
        this.f29626a = aVar;
        this.f29627b = str;
        this.f29628c = c.a(i17);
        this.f29629d = b.Image;
    }

    public MJAssetInfo(int i16, String str, int i17, int i18) {
        a aVar;
        b bVar;
        a[] aVarArrValues = a.values();
        int length = aVarArrValues.length;
        int i19 = 0;
        int i26 = 0;
        while (true) {
            if (i26 < length) {
                aVar = aVarArrValues[i26];
                if (aVar.f422956d == i16) {
                    break;
                } else {
                    i26++;
                }
            } else {
                aVar = a.Unknown;
                break;
            }
        }
        this.f29626a = aVar;
        this.f29627b = str;
        this.f29628c = c.a(i17);
        b[] bVarArrValues = b.values();
        int length2 = bVarArrValues.length;
        while (true) {
            if (i19 < length2) {
                bVar = bVarArrValues[i19];
                if (bVar.f422960d == i18) {
                    break;
                } else {
                    i19++;
                }
            } else {
                bVar = b.Image;
                break;
            }
        }
        this.f29629d = bVar;
    }
}
