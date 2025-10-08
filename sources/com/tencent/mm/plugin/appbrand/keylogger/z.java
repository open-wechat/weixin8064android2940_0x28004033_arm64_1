package com.tencent.mm.plugin.appbrand.keylogger;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class z implements y81.f {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f79337b = Pattern.compile(String.format("%s(.*)%s", "<kLog>", "</kLog>"));

    /* renamed from: a, reason: collision with root package name */
    public y81.f f79338a = null;

    @Override // y81.f
    public List a(String str, long j16) {
        y81.f fVar = this.f79338a;
        return fVar == null ? new ArrayList() : fVar.a(str, j16);
    }

    @Override // y81.f
    public void b(String str, String str2, Object... objArr) {
        y81.f fVar = this.f79338a;
        if (fVar == null) {
            return;
        }
        fVar.b(str, String.format("%s%s%s", "<kLog>", str2, "</kLog>"), objArr);
    }
}
