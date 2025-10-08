package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerMsgDebugUI;

/* loaded from: classes.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgDebugUI f25026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(RepairerMsgDebugUI repairerMsgDebugUI) {
        super(0);
        this.f25026d = repairerMsgDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerMsgDebugUI.f;
        return new hl.b2(this.f25026d.getContentView());
    }
}
