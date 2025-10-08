package com.tencent.mm.sns_compose.page;

import android.content.res.Resources;
import java.util.List;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f183106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f183107e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f183108f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f183109g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, List list, di5.l lVar, int i16) {
        super(2);
        this.f183106d = str;
        this.f183107e = list;
        this.f183108f = lVar;
        this.f183109g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f183109g | 1;
        List list = this.f183107e;
        di5.l lVar = this.f183108f;
        s0.f(this.f183106d, list, lVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
