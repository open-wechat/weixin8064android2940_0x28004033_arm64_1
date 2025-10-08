package qk0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f337756a;

    /* renamed from: b, reason: collision with root package name */
    public final String f337757b;

    /* renamed from: c, reason: collision with root package name */
    public final int f337758c;

    public d(String path, String query, int i16, int i17, int i18, i iVar) {
        query = (i18 & 2) != 0 ? "" : query;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        o.g(path, "path");
        o.g(query, "query");
        this.f337756a = path;
        this.f337757b = query;
        this.f337758c = i16;
    }

    public final String a() {
        String str = this.f337757b;
        boolean z16 = str.length() == 0;
        String str2 = this.f337756a;
        if (z16) {
            return str2;
        }
        return str2 + '-' + str;
    }
}
