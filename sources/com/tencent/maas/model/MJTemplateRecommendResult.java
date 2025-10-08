package com.tencent.maas.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MJTemplateRecommendResult {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29780a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29781b;

    /* renamed from: c, reason: collision with root package name */
    public final List f29782c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f29783d;

    /* renamed from: e, reason: collision with root package name */
    public final List f29784e;

    public MJTemplateRecommendResult(boolean z16, String str, Object[] objArr, boolean z17, Object[] objArr2) {
        this.f29780a = z16;
        this.f29781b = str;
        ArrayList arrayList = new ArrayList();
        if (objArr != null) {
            for (Object obj : objArr) {
                arrayList.add((MJTemplateCategory) obj);
            }
        }
        this.f29782c = arrayList;
        this.f29783d = z17;
        ArrayList arrayList2 = new ArrayList();
        if (objArr2 != null) {
            for (Object obj2 : objArr2) {
                arrayList2.add((MJTemplateInfo) obj2);
            }
        }
        this.f29784e = arrayList2;
    }

    public List<MJTemplateInfo> getAdditionTemplateInfos() {
        return this.f29784e;
    }

    public List<MJTemplateCategory> getCategories() {
        return this.f29782c;
    }

    public String getPagingContext() {
        return this.f29781b;
    }

    public boolean isEnableSingleTemplateMusicRec() {
        return this.f29783d;
    }

    public boolean isHasMoreTemplates() {
        return this.f29780a;
    }
}
