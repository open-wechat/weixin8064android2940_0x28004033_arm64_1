package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerLoginAndRegUI;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerLoginAndRegUI f25014d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(RepairerLoginAndRegUI repairerLoginAndRegUI) {
        super(0);
        this.f25014d = repairerLoginAndRegUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerLoginAndRegUI.g;
        return new hl.q2(this.f25014d.getContentView());
    }
}
