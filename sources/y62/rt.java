package y62;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.live.widget.v30;

/* loaded from: classes3.dex */
public final class rt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ wt f431647d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt(wt wtVar) {
        super(0);
        this.f431647d = wtVar;
    }

    @Override // di5.a
    public Object invoke() {
        v30 v30Var = (v30) this.f431647d.E3(v30.class);
        if (v30Var == null) {
            return null;
        }
        FrameLayout likeContainer = v30Var.f113378t;
        kotlin.jvm.internal.o.f(likeContainer, "likeContainer");
        return likeContainer;
    }
}
