package s65;

import com.tencent.mm.rfx.RfxPagFrameInfo;
import com.tencent.mm.rfx.RfxPagView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class z1 implements com.tencent.mm.rfx.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f352730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f352731b;

    public z1(v1 v1Var, MMPAGView mMPAGView) {
        this.f352730a = v1Var;
        this.f352731b = mMPAGView;
    }

    @Override // com.tencent.mm.rfx.i
    public void a(RfxPagView rfxPagView) {
        this.f352730a.e(this.f352731b);
    }

    @Override // com.tencent.mm.rfx.i
    public void b(RfxPagView rfxPagView) {
        this.f352730a.d(this.f352731b);
    }

    @Override // com.tencent.mm.rfx.i
    public void c(RfxPagView rfxPagView) {
        this.f352730a.a(this.f352731b);
    }

    @Override // com.tencent.mm.rfx.i
    public void d(RfxPagView rfxPagView) {
        this.f352730a.c(this.f352731b);
    }

    @Override // com.tencent.mm.rfx.i
    public void e(RfxPagView rfxPagView, RfxPagFrameInfo rfxPagFrameInfo) {
    }

    @Override // com.tencent.mm.rfx.i
    public void f(RfxPagView rfxPagView) {
        this.f352730a.b(this.f352731b);
    }
}
