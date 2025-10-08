package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerNewLifeDebugUI;

/* loaded from: classes.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerNewLifeDebugUI f231348d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(RepairerNewLifeDebugUI repairerNewLifeDebugUI) {
        super(0);
        this.f231348d = repairerNewLifeDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerNewLifeDebugUI.f;
        return new hl.d2(this.f231348d.getContentView());
    }
}
