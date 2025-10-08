package com.tencent.mm.plugin.finder.nearby.video;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class l extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public Object f115272a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, int i17, String str, Object obj, int i18, kotlin.jvm.internal.i iVar) {
        super(i16, i17, str);
        obj = (i18 & 8) != 0 ? null : obj;
        this.f115272a = obj;
    }
}
