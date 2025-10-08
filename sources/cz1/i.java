package cz1;

import android.graphics.Rect;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f207005a;

    /* renamed from: b, reason: collision with root package name */
    public final int f207006b;

    /* renamed from: c, reason: collision with root package name */
    public final int f207007c;

    /* renamed from: d, reason: collision with root package name */
    public final int f207008d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f207009e;

    /* renamed from: f, reason: collision with root package name */
    public final String f207010f;

    public i(byte[] bArr, int i16, int i17, int i18, Rect rect, String str) {
        this.f207005a = bArr;
        this.f207006b = i16;
        this.f207007c = i17;
        this.f207008d = i18;
        this.f207009e = rect;
        this.f207010f = str;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("RetrieveResult{yuvDataLength=");
        byte[] bArr = this.f207005a;
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : "null");
        sb6.append(", previewWidth=");
        sb6.append(this.f207006b);
        sb6.append(", previewHeight=");
        sb6.append(this.f207007c);
        sb6.append(", rotate=");
        sb6.append(this.f207008d);
        sb6.append(", scanRect=");
        sb6.append(this.f207009e);
        sb6.append(", md5=");
        sb6.append(this.f207010f);
        sb6.append('}');
        return sb6.toString();
    }
}
