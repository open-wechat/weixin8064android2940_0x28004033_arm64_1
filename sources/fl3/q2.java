package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231461d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(RepairerImageLoaderDemoUI repairerImageLoaderDemoUI) {
        super(0);
        this.f231461d = repairerImageLoaderDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerImageLoaderDemoUI.n;
        return new hl.y1(this.f231461d.getContentView());
    }
}
