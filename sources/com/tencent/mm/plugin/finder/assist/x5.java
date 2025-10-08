package com.tencent.mm.plugin.finder.assist;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f97180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f97181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f97182f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(AppCompatActivity appCompatActivity, int i16, com.tencent.mm.protobuf.g gVar) {
        super(0);
        this.f97180d = appCompatActivity;
        this.f97181e = i16;
        this.f97182f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f97180d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ma5.g gVarJ = new g32.i2(0, this.f97181e, null, this.f97182f, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3()).j();
        gVarJ.I(activity);
        gVarJ.K(w5.f97161a);
        return oh5.f0.f319900a;
    }
}
