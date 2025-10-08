package wh1;

import android.view.MotionEvent;
import com.tencent.mm.ui.MMActivity;
import y45.v2;

/* loaded from: classes6.dex */
public class q implements v2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f392052d;

    public q(t tVar) {
        this.f392052d = tVar;
    }

    @Override // y45.v2
    public void E(int i16, int i17, int i18, int i19, float f16) {
        u uVar = this.f392052d.f392059f;
        if (uVar != null) {
            uVar.f(f16);
        }
    }

    @Override // y45.v2
    public boolean J() {
        u uVar = this.f392052d.f392059f;
        return uVar != null && uVar.g();
    }

    @Override // y45.v2
    public boolean a(MotionEvent motionEvent) {
        t tVar = this.f392052d;
        u uVar = tVar.f392059f;
        if (uVar != null) {
            uVar.a(motionEvent);
        }
        tVar.getClass();
        return false;
    }

    @Override // y45.v2
    public int b(boolean z16) {
        t tVar = this.f392052d;
        if (tVar.w() && !tVar.x()) {
            tVar.y();
        } else if (tVar.getActivity() instanceof MMActivity) {
            j25.c cVar = ((MMActivity) tVar.getActivity()).getSwipeBackLayout().f198035m;
            cVar.f276476p = cVar.f276477q;
            cVar.f276478r = false;
        }
        u uVar = tVar.f392059f;
        int iH = uVar != null ? uVar.h(z16) : 0;
        tVar.f392061h = z16;
        if (iH != 0) {
            return iH;
        }
        return 1;
    }

    @Override // y45.v2
    public void c(int i16, int i17) {
        u uVar = this.f392052d.f392059f;
        if (uVar != null) {
            uVar.c(i16, i17);
        }
    }

    @Override // y45.v2
    public boolean d(MotionEvent motionEvent) {
        u uVar = this.f392052d.f392059f;
        return uVar != null && uVar.d(motionEvent);
    }

    @Override // y45.v2
    public int e() {
        u uVar = this.f392052d.f392059f;
        if (uVar != null) {
            return uVar.e();
        }
        return 0;
    }

    @Override // y45.v2
    public boolean enableSwipeBack() {
        u uVar = this.f392052d.f392059f;
        return uVar != null && uVar.enableSwipeBack();
    }
}
