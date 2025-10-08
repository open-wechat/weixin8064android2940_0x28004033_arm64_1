package com.tencent.maas.instamovie;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class MJSegment {

    /* renamed from: a */
    public final String f29615a;

    /* renamed from: b */
    public final WeakReference f29616b;

    public MJSegment(String str, int i16, MJMovieSession mJMovieSession) {
        this.f29615a = str;
        this.f29616b = new WeakReference(mJMovieSession);
    }

    public MJSegment(String str, int i16) {
        this.f29615a = str;
    }
}
