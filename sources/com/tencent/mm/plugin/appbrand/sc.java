package com.tencent.mm.plugin.appbrand;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class sc {

    /* renamed from: a, reason: collision with root package name */
    public final String f83366a;

    /* renamed from: b, reason: collision with root package name */
    public int f83367b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f83368c;

    public sc(String appId, int i16, ArrayList files) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(files, "files");
        this.f83366a = appId;
        this.f83367b = i16;
        this.f83368c = files;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc)) {
            return false;
        }
        sc scVar = (sc) obj;
        return kotlin.jvm.internal.o.b(this.f83366a, scVar.f83366a) && this.f83367b == scVar.f83367b && kotlin.jvm.internal.o.b(this.f83368c, scVar.f83368c);
    }

    public int hashCode() {
        return (((this.f83366a.hashCode() * 31) + Integer.hashCode(this.f83367b)) * 31) + this.f83368c.hashCode();
    }

    public String toString() {
        return "PkgStorageInfo(appId=" + this.f83366a + ", storageUsage=" + this.f83367b + ", files=" + this.f83368c + ')';
    }
}
