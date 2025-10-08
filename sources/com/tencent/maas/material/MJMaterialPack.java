package com.tencent.maas.material;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MJMaterialPack {

    /* renamed from: a, reason: collision with root package name */
    public final g f29682a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f29683b;

    public MJMaterialPack(int i16, Object[] objArr) {
        this.f29682a = g.a(i16);
        this.f29683b = objArr;
    }

    public List a() {
        ArrayList arrayList = new ArrayList();
        Object[] objArr = this.f29683b;
        if (objArr != null) {
            for (Object obj : objArr) {
                arrayList.add((MJMaterialCategory) obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "MJMaterialPack{materialScene=" + this.f29682a + ", categorieObjs=" + this.f29683b + '}';
    }
}
