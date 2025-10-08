package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class k4 extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f102238a;

    /* renamed from: b, reason: collision with root package name */
    public final long f102239b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(int i16, int i17, String str, LinkedList wecoinHotList, long j16) {
        super(i16, i17, str);
        kotlin.jvm.internal.o.g(wecoinHotList, "wecoinHotList");
        this.f102238a = wecoinHotList;
        this.f102239b = j16;
    }
}
