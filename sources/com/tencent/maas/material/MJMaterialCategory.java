package com.tencent.maas.material;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MJMaterialCategory {

    /* renamed from: a */
    public final g f29668a;

    /* renamed from: b */
    public final int f29669b;

    /* renamed from: c */
    public final String f29670c;

    /* renamed from: d */
    public final String f29671d;

    /* renamed from: e */
    public final Object[] f29672e;

    public MJMaterialCategory(int i16, int i17, String str, String str2, Object[] objArr) {
        this.f29668a = g.a(i16);
        this.f29669b = i17;
        this.f29670c = str;
        this.f29671d = str2;
        this.f29672e = objArr;
    }

    public List a() {
        ArrayList arrayList = new ArrayList();
        Object[] objArr = this.f29672e;
        if (objArr != null) {
            for (Object obj : objArr) {
                arrayList.add((MJMaterialInfo) obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "MJMaterialCategory{materialScene=" + this.f29668a + ", categoryID=" + this.f29669b + ", categoryName='" + this.f29670c + "', previewImageURL='" + this.f29671d + "', materialInfoObjs=" + this.f29672e + '}';
    }
}
