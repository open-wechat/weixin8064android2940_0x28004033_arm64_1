package j64;

import android.widget.RelativeLayout;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes3.dex */
public final class i implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f277678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f277679e;

    public i(MMPAGView mMPAGView, RelativeLayout relativeLayout) {
        this.f277678d = mMPAGView;
        this.f277679e = relativeLayout;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        MMPAGView mMPAGView2 = this.f277678d;
        mMPAGView2.i(this);
        this.f277679e.removeView(mMPAGView2);
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        MMPAGView mMPAGView2 = this.f277678d;
        mMPAGView2.i(this);
        this.f277679e.removeView(mMPAGView2);
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
