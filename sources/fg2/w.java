package fg2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import sf2.f1;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f229186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f229187f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f229188g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ dc5.f f229189h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(i0 i0Var, f1 f1Var, int i16, View view, dc5.f fVar) {
        super(0);
        this.f229185d = i0Var;
        this.f229186e = f1Var;
        this.f229187f = i16;
        this.f229188g = view;
        this.f229189h = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f229186e;
        int i16 = this.f229187f;
        i0 i0Var = this.f229185d;
        i0.d(i0Var, f1Var, i16, this.f229188g, this.f229189h);
        m2.j(i0Var.t(), "checkCustomAutoPlay onFirstFrameRendStartCallback tabId:" + i0Var.f229076e, null);
        return oh5.f0.f319900a;
    }
}
