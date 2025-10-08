package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class p extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f102380a;

    public p(int i16, int i17, String str, boolean z16) {
        super(i16, i17, str);
        this.f102380a = z16;
    }

    public /* synthetic */ p(int i16, int i17, String str, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, i17, str, (i18 & 8) != 0 ? false : z16);
    }
}
