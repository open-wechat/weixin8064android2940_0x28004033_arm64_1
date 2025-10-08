package xk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewToolUI;
import com.tencent.mm.ui.x2;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TmplWebViewToolUI f424385d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(TmplWebViewToolUI tmplWebViewToolUI) {
        super(0);
        this.f424385d = tmplWebViewToolUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f424385d.getIntent().getBooleanExtra(x2.f199144m, false));
    }
}
