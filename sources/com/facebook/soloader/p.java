package com.facebook.soloader;

import java.util.zip.ZipEntry;

/* loaded from: classes11.dex */
public final class p extends g0 implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    public final ZipEntry f25680f;

    /* renamed from: g, reason: collision with root package name */
    public final int f25681g;

    public p(String str, ZipEntry zipEntry, int i16) {
        super(str, String.format("pseudo-zip-hash-1-%s-%s-%s-%s", zipEntry.getName(), Long.valueOf(zipEntry.getSize()), Long.valueOf(zipEntry.getCompressedSize()), Long.valueOf(zipEntry.getCrc())));
        this.f25680f = zipEntry;
        this.f25681g = i16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f25659d.compareTo(((p) obj).f25659d);
    }
}
