package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f117794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(v2 v2Var) {
        super(1);
        this.f117794d = v2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(x8.D0(((rv1) obj).getString(4), this.f117794d.f117910a.getString(4)));
    }
}
