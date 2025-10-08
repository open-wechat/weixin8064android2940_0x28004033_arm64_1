package xq0;

import android.content.res.Resources;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class w7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426804d;

    public w7(ShootComposingPluginLayout shootComposingPluginLayout) {
        this.f426804d = shootComposingPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426804d;
        x musicTipsPlugin = shootComposingPluginLayout.getMusicTipsPlugin();
        int i16 = shootComposingPluginLayout.H1;
        String musicId = shootComposingPluginLayout.I1;
        q2 q2Var = (q2) musicTipsPlugin;
        q2Var.getClass();
        kotlin.jvm.internal.o.g(musicId, "musicId");
        s3 s3VarC = q2Var.c();
        s3VarC.getClass();
        x3 x3Var = s3VarC.f426697a;
        x3Var.getClass();
        x3Var.e().q(i16, musicId, true);
    }
}
