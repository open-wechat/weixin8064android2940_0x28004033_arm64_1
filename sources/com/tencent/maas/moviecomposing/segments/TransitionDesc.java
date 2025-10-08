package com.tencent.maas.moviecomposing.segments;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public class TransitionDesc {

    /* renamed from: a, reason: collision with root package name */
    public final String f29974a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29975b;

    /* renamed from: c, reason: collision with root package name */
    public final MJTime f29976c;

    /* renamed from: d, reason: collision with root package name */
    public final MJTime f29977d;

    /* renamed from: e, reason: collision with root package name */
    public final MJTime f29978e;

    private TransitionDesc(String str, boolean z16, boolean z17, MJTime mJTime, MJTime mJTime2, MJTime mJTime3) {
        this.f29974a = str;
        this.f29975b = z16;
        this.f29976c = mJTime;
        this.f29977d = mJTime2;
        this.f29978e = mJTime3;
    }

    public static TransitionDesc a() {
        return nativeMakeBlankTransitionDesc();
    }

    public static TransitionDesc b(String str) {
        return nativeMakeTransitionDesc(str);
    }

    private static native TransitionDesc nativeMakeBlankTransitionDesc();

    private static native TransitionDesc nativeMakeTransitionDesc(String str);

    public MJTime getSuggestedTotalDuration() {
        return this.f29976c;
    }

    public MJTime getSuggestedTransInDuration() {
        return this.f29977d;
    }

    public MJTime getSuggestedTransOutDuration() {
        return this.f29978e;
    }

    public String getTransitionID() {
        return this.f29974a;
    }
}
