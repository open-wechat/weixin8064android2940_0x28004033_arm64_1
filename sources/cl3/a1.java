package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24747d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(RepairerFileListUI repairerFileListUI) {
        super(0);
        this.f24747d = repairerFileListUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerFileListUI.g;
        return new hl.u1(this.f24747d.getContentView());
    }
}
