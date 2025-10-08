package com.tencent.maas.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class MJTemplateCategory {

    /* renamed from: a, reason: collision with root package name */
    public final String f29748a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29749b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29750c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29751d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29752e;

    /* renamed from: f, reason: collision with root package name */
    public final Object[] f29753f;

    public MJTemplateCategory(String str, String str2, String str3, int i16, int i17, Object[] objArr) {
        this.f29748a = str;
        this.f29749b = str2;
        this.f29750c = str3;
        this.f29751d = i16;
        this.f29752e = i17;
        this.f29753f = objArr;
    }

    public String getCategoryID() {
        return this.f29748a;
    }

    public int getCategoryType() {
        return this.f29752e;
    }

    public String getDisplayName() {
        return this.f29750c;
    }

    public int getFoldIndex() {
        return this.f29751d;
    }

    public Object[] getTemplateInfoObjs() {
        return this.f29753f;
    }

    public List<MJTemplateInfo> getTemplateInfos() {
        ArrayList arrayList = new ArrayList();
        Object[] objArr = this.f29753f;
        if (objArr != null) {
            for (Object obj : objArr) {
                arrayList.add((MJTemplateInfo) obj);
            }
        }
        return arrayList;
    }

    public String getThumbnailURL() {
        return this.f29749b;
    }
}
