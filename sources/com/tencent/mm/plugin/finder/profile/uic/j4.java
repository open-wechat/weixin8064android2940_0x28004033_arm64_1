package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class j4 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f116985a;

    static {
        int[] iArr = new int[FinderProfileFeedLoader.State.values().length];
        try {
            iArr[FinderProfileFeedLoader.State.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FinderProfileFeedLoader.State.LOADED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FinderProfileFeedLoader.State.FAILURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FinderProfileFeedLoader.State.PRIVATE_LOCK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FinderProfileFeedLoader.State.BLOCKED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f116985a = iArr;
    }
}
