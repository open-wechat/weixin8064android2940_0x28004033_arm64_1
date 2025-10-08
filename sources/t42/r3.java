package t42;

import android.view.View;
import java.util.HashMap;
import wq4.w26;

/* loaded from: classes2.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f361197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f361198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b52.h f361199f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f361200g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(t3 t3Var, long j16, b52.h hVar, View view) {
        super(0);
        this.f361197d = t3Var;
        this.f361198e = j16;
        this.f361199f = hVar;
        this.f361200g = view;
    }

    @Override // di5.a
    public Object invoke() {
        w26 w26Var;
        b52.h hVar = this.f361199f;
        int integer = (hVar == null || (w26Var = hVar.f12660i) == null) ? -1 : w26Var.getInteger(2);
        HashMap map = t3.f361248y;
        this.f361197d.F(this.f361198e, integer);
        this.f361199f.f(400L, this.f361200g, true, null);
        return oh5.f0.f319900a;
    }
}
