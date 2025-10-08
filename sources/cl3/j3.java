package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerMsgResendUI;

/* loaded from: classes.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgResendUI f24858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(RepairerMsgResendUI repairerMsgResendUI) {
        super(0);
        this.f24858d = repairerMsgResendUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerMsgResendUI.i;
        return new hl.c2(this.f24858d.getContentView());
    }
}
