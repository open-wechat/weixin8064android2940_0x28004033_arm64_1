package q34;

import com.tencent.mm.R;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.surface.test.TestUI;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TestUI f332878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TestUI testUI) {
        super(0);
        this.f332878d = testUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (MagicSclViewContainer) this.f332878d.findViewById(R.id.cg7);
    }
}
