package iu0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final String f272447b;

    /* renamed from: c, reason: collision with root package name */
    public final String f272448c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f272449d;

    public /* synthetic */ c(String str, String str2, byte[] bArr, int i16, i iVar) {
        this(str, str2, (i16 & 4) != 0 ? null : bArr);
    }

    public c(String imageKey, String tempCachePath, byte[] bArr) {
        o.g(imageKey, "imageKey");
        o.g(tempCachePath, "tempCachePath");
        this.f272447b = imageKey;
        this.f272448c = tempCachePath;
        this.f272449d = bArr;
    }
}
