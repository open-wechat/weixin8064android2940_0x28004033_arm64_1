package qi0;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f337185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f337186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f337187f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f337188g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f337189h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Point f337190i;

    public d(int i16, View view, f fVar, boolean z16, t tVar, Point point) {
        this.f337185d = i16;
        this.f337186e = view;
        this.f337187f = fVar;
        this.f337188g = z16;
        this.f337189h = tVar;
        this.f337190i = point;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i16 = this.f337185d;
        Integer numValueOf = Integer.valueOf(i16);
        View view = this.f337186e;
        m2.j("MicroMsg.LiveFloatBallHelper", "addVoipView, no ball, state:%s, view:%s", numValueOf, view);
        f fVar = this.f337187f;
        zh1.t tVar = fVar.f337192a;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.I = true;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87633J = false;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.H = i16;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87638h = view;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.F = true;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.L = this.f337188g;
        fVar.f(this.f337189h);
        fVar.e(this.f337190i);
        fVar.f337192a.c1();
    }
}
