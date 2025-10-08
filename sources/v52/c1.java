package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f378422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f378423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f378424f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderObject f378425g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zg0 f378426h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378427i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(f1 f1Var, Context context, Intent intent, FinderObject finderObject, zg0 zg0Var, zb5.d0 d0Var) {
        super(0);
        this.f378422d = f1Var;
        this.f378423e = context;
        this.f378424f = intent;
        this.f378425g = finderObject;
        this.f378426h = zg0Var;
        this.f378427i = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f378422d.ma(this.f378423e, this.f378424f, ph5.b0.c(this.f378425g), 0, this.f378426h, this.f378427i);
        return oh5.f0.f319900a;
    }
}
