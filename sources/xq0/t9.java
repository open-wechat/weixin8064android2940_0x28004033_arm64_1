package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class t9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f426745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426746e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(boolean z16, ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426745d = z16;
        this.f426746e = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f426745d;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426746e;
        if (!z16) {
            shootComposingPluginLayout.getFlashControlPlugin().b(false);
            shootComposingPluginLayout.f1(false);
            em0.j jVar = shootComposingPluginLayout.f65462q;
            if (jVar != null) {
                jVar.setLightTorch(false);
            }
        } else if (shootComposingPluginLayout.getCurrentCameraIsFront()) {
            shootComposingPluginLayout.getFlashControlPlugin().b(true);
            shootComposingPluginLayout.f1(true);
            em0.j jVar2 = shootComposingPluginLayout.f65462q;
            if (jVar2 != null) {
                jVar2.setLightTorch(false);
            }
        } else {
            shootComposingPluginLayout.getFlashControlPlugin().b(false);
            shootComposingPluginLayout.f1(false);
            em0.j jVar3 = shootComposingPluginLayout.f65462q;
            if (jVar3 != null) {
                jVar3.setLightTorch(true);
            }
        }
        return oh5.f0.f319900a;
    }
}
