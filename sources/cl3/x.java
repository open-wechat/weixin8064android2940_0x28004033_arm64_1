package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f25001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(RepairerBlockDetectUI repairerBlockDetectUI) {
        super(0);
        this.f25001d = repairerBlockDetectUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerBlockDetectUI.f;
        return new hl.p1(this.f25001d.getContentView());
    }
}
