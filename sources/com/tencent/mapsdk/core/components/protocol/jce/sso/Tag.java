package com.tencent.mapsdk.core.components.protocol.jce.sso;

import com.qq.taf.jce.MapJceStruct;
import com.tencent.mapsdk.internal.k;
import com.tencent.mapsdk.internal.m;
import com.tencent.mapsdk.internal.n;
import com.tencent.mapsdk.internal.q;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public final class Tag extends MapJceStruct implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    static byte[] f30142a = null;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f30143b = true;
    public String strId;
    public byte[] value;

    public Tag() {
        this.strId = "";
        this.value = null;
    }

    @Override // com.tencent.mapsdk.internal.p
    public final String className() {
        return "sosomap.Tag";
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f30143b) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.mapsdk.internal.p
    public final void display(StringBuilder sb6, int i16) {
        k kVar = new k(sb6, i16);
        kVar.a(this.strId, "strId");
        kVar.a(this.value, "value");
    }

    @Override // com.tencent.mapsdk.internal.p
    public final void displaySimple(StringBuilder sb6, int i16) {
        k kVar = new k(sb6, i16);
        kVar.a(this.strId, true);
        kVar.a(this.value, false);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        Tag tag = (Tag) obj;
        return q.a((Object) this.strId, (Object) tag.strId) && q.a((Object) this.value, (Object) tag.value);
    }

    public final byte[] getValue() {
        return this.value;
    }

    public final int hashCode() throws Exception {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.tencent.mapsdk.internal.p
    public final void readFrom(m mVar) {
        this.strId = mVar.b(0, true);
        if (f30142a == null) {
            f30142a = new byte[]{0};
        }
        this.value = mVar.c(1, true);
    }

    @Override // com.tencent.mapsdk.internal.p
    public final void writeTo(n nVar) throws UnsupportedEncodingException {
        nVar.a(this.strId, 0);
        nVar.a(this.value, 1);
    }

    public Tag(String str, byte[] bArr) {
        this.strId = str;
        this.value = bArr;
    }
}
