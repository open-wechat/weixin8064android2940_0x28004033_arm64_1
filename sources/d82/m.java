package d82;

import android.view.WindowManager;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f208999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar) {
        super(0);
        this.f208999d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f208999d;
        ((WindowManager) ((oh5.n) sVar.f209015x).getValue()).removeView(sVar.f13037s);
        return f0.f319900a;
    }
}
