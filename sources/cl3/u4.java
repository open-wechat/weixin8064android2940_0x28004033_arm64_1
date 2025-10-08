package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerShowMsgXmlUI;

/* loaded from: classes.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerShowMsgXmlUI f24979d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(RepairerShowMsgXmlUI repairerShowMsgXmlUI) {
        super(0);
        this.f24979d = repairerShowMsgXmlUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerShowMsgXmlUI.f;
        return new hl.h2(this.f24979d.getContentView());
    }
}
