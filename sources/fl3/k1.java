package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterHybridNavigatorDemoUI;
import kotlin.Result;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterHybridNavigatorDemoUI f231402d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(RepairerFlutterHybridNavigatorDemoUI repairerFlutterHybridNavigatorDemoUI) {
        super(1);
        this.f231402d = repairerFlutterHybridNavigatorDemoUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f231402d.e, "call dart service result : " + ((Object) Result.m319toStringimpl(value)), null);
        return oh5.f0.f319900a;
    }
}
