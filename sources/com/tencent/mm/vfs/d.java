package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f199574a;

    /* renamed from: b, reason: collision with root package name */
    public final q2 f199575b;

    /* renamed from: c, reason: collision with root package name */
    public final String f199576c;

    /* renamed from: d, reason: collision with root package name */
    public final Throwable f199577d;

    public d(int i16, q2 q2Var, String str) {
        if (i16 < 0 || i16 >= AccessControlFileSystem.f199367i) {
            throw new IllegalArgumentException("Illegal access token: " + i16);
        }
        this.f199574a = i16;
        this.f199575b = q2Var;
        this.f199576c = str;
        this.f199577d = new Throwable();
    }
}
