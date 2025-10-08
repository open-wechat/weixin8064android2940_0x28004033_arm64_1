package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426387d;

    public g7(ShootComposingPluginLayout shootComposingPluginLayout) {
        this.f426387d = shootComposingPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f426387d.getTemplateUIPlugin().f426561h.notifyDataSetChanged();
    }
}
