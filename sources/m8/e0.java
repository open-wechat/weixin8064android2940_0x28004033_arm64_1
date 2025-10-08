package m8;

import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f303124a;

    /* renamed from: b, reason: collision with root package name */
    public final List f303125b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f303126c;

    public e0(int i16, String str, List list, byte[] bArr) {
        this.f303124a = str;
        this.f303125b = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.f303126c = bArr;
    }
}
