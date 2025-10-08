package com.tencent.mm.plugin.finder.convert;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class uh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ int f99012d;

    /* renamed from: e */
    public final /* synthetic */ ji f99013e;

    /* renamed from: f */
    public final /* synthetic */ String f99014f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh(int i16, ji jiVar, String str) {
        super(0);
        this.f99012d = i16;
        this.f99013e = jiVar;
        this.f99014f = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f99012d;
        int iA = j42.y.a(j42.y.d(i16));
        List listA = j42.u.a(this.f99012d, null, iA, false, false, false, 0, 120, null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f99013e.f98101h, this.f99014f + " getTabLoaderDataList tabType=" + i16 + ",pageName=" + iA + ",dataList size=" + ((ArrayList) listA).size(), null);
        return listA;
    }
}
