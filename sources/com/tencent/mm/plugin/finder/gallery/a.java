package com.tencent.mm.plugin.finder.gallery;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f105508a;

    /* renamed from: b, reason: collision with root package name */
    public final int f105509b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f105510c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderObject f105511d;

    /* renamed from: e, reason: collision with root package name */
    public long f105512e;

    /* renamed from: f, reason: collision with root package name */
    public long f105513f;

    public a(ArrayList tabList, int i16, byte[] bArr, FinderObject finderObject) {
        kotlin.jvm.internal.o.g(tabList, "tabList");
        this.f105508a = tabList;
        this.f105509b = i16;
        this.f105510c = bArr;
        this.f105511d = finderObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f105508a, aVar.f105508a) && this.f105509b == aVar.f105509b && kotlin.jvm.internal.o.b(this.f105510c, aVar.f105510c) && kotlin.jvm.internal.o.b(this.f105511d, aVar.f105511d);
    }

    public int hashCode() {
        int iHashCode = ((this.f105508a.hashCode() * 31) + Integer.hashCode(this.f105509b)) * 31;
        byte[] bArr = this.f105510c;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        FinderObject finderObject = this.f105511d;
        return iHashCode2 + (finderObject != null ? finderObject.hashCode() : 0);
    }

    public String toString() {
        return "ConfigData(tabList=" + this.f105508a + ", bizScene=" + this.f105509b + ", extBuff=" + Arrays.toString(this.f105510c) + ", lastSelectedObject=" + this.f105511d + ')';
    }
}
