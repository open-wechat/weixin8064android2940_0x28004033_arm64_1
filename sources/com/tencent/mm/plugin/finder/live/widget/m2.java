package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f112467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f112468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(z2 z2Var, FinderObject finderObject) {
        super(0);
        this.f112467d = z2Var;
        this.f112468e = finderObject;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        z2 z2Var = this.f112467d;
        z2Var.getClass();
        z2Var.b(this.f112468e, yc2.u1.f434599v, null);
        return oh5.f0.f319900a;
    }
}
