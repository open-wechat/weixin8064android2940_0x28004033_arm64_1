package j52;

import com.tencent.mm.ui.widget.MMProcessBar;

/* loaded from: classes.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m5 f277036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(m5 m5Var) {
        super(1);
        this.f277036d = m5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        MMProcessBar mMProcessBar = this.f277036d.f277117h;
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(8);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("loadingBar");
        throw null;
    }
}
