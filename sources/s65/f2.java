package s65;

import com.tencent.mm.view.MMPAGView;
import org.libpag.PAGView;

/* loaded from: classes14.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f352433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f352434e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(MMPAGView mMPAGView, boolean z16) {
        super(0);
        this.f352433d = mMPAGView;
        this.f352434e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        MMPAGView mMPAGView = this.f352433d;
        PAGView pAGView = mMPAGView.f200012e;
        boolean z16 = this.f352434e;
        pAGView.setVisibility(z16 ? 8 : 0);
        mMPAGView.f200013f.setVisibility(z16 ? 0 : 8);
        return oh5.f0.f319900a;
    }
}
