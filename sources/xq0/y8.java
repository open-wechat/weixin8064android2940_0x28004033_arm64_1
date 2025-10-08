package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class y8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426857e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16) {
        super(1);
        this.f426856d = shootComposingPluginLayout;
        this.f426857e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426856d;
        if (zBooleanValue) {
            shootComposingPluginLayout.getMaterialImportPreviewUIPlugin().d(this.f426857e);
        }
        shootComposingPluginLayout.getMaterialImportPreviewUIPlugin().b();
        return oh5.f0.f319900a;
    }
}
