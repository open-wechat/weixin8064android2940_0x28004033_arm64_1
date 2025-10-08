package xq0;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import java.util.List;

/* loaded from: classes6.dex */
public final class x3 extends nj3.h {

    /* renamed from: o, reason: collision with root package name */
    public final di5.l f426817o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(Context context, di5.l ignoreBackgroundTouchEvent) {
        super(context, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ignoreBackgroundTouchEvent, "ignoreBackgroundTouchEvent");
        this.f426817o = ignoreBackgroundTouchEvent;
    }

    @Override // nj3.c
    public gj3.c a() {
        return new w3(this, this.f311867d);
    }

    @Override // nj3.c
    public void b() {
        fj3.u uVar = this.f311869f;
        if (uVar != null) {
            uVar.setCancelSettleOnDown(false);
        }
        e().o();
    }

    @Override // nj3.h
    public MusicPickerComponentLayout c() {
        ShootComposingMusicPickerComponentLayout shootComposingMusicPickerComponentLayout = new ShootComposingMusicPickerComponentLayout(this.f311867d, null);
        shootComposingMusicPickerComponentLayout.setMusicPickerDrawer(this);
        return shootComposingMusicPickerComponentLayout;
    }

    @Override // nj3.d
    public void close() throws Resources.NotFoundException {
        fj3.u uVar = this.f311869f;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
    }

    public final ShootComposingMusicPickerComponentLayout e() {
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        kotlin.jvm.internal.o.e(musicPickerComponentLayoutD, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingMusicPickerComponentLayout");
        return (ShootComposingMusicPickerComponentLayout) musicPickerComponentLayoutD;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setLocalAudioList(List audioList) {
        kotlin.jvm.internal.o.g(audioList, "audioList");
        ShootComposingMusicPickerComponentLayout shootComposingMusicPickerComponentLayoutE = e();
        int i16 = ShootComposingMusicPickerComponentLayout.f65452i;
        shootComposingMusicPickerComponentLayoutE.r(audioList, false, true);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setPlayMusicWhenSearchFinish(boolean z16) {
        e().setPlayFirstSongOnRecommendFinish(z16);
    }
}
