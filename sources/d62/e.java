package d62;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f208359d;

    /* renamed from: e */
    public final /* synthetic */ h f208360e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MMActivity mMActivity, h hVar) {
        super(0);
        this.f208359d = mMActivity;
        this.f208360e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new b62.h(this.f208359d, new d(this.f208360e));
    }
}
