package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFourFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoFourFragment f280905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(DemoFourFragment demoFourFragment) {
        super(0);
        this.f280905d = demoFourFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoFourFragment demoFourFragment = this.f280905d;
        if (((ArrayList) demoFourFragment.f148745d).size() > 30) {
            demoFourFragment.P().h();
            il3.a aVar = demoFourFragment.f148754g;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            aVar.notifyDataSetChanged();
        } else {
            demoFourFragment.V();
            demoFourFragment.P().f(true);
        }
        return oh5.f0.f319900a;
    }
}
