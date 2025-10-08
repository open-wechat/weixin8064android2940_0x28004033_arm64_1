package com.tencent.mm.plugin.recordvideo.ui.editor.music;

import android.content.Context;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m1;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.i0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.k;
import java.util.List;
import jj3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.hr0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/NewLifeMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "", "getPageTypeArray", "", "getDefaultSelectPageTabType", "Ljj3/b;", "setupInfo", "Loh5/f0;", "setupConfig", "", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class NewLifeMusicPickerComponentLayout extends MusicPickerComponentLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewLifeMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getDefaultSelectPageTabType() {
        return 11;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int[] getPageTypeArray() {
        return new int[]{11, 2};
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public a m() {
        i0 i0Var = new i0(this, this, false, hr0.kFinderBgmListTypeNewLifeSearch, false, null, 52, null);
        g gVarD = d();
        i0Var.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        i0Var.F = gVarD2 != null ? gVarD2.f146949q : null;
        return i0Var;
    }

    public final void setLocalAudioList(List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
        x xVar = (x) c(x.class);
        Fragment fragmentC = xVar != null ? xVar.c(getDefaultSelectPageTabType()) : null;
        MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = fragmentC instanceof MusicPickerRecommendDataFragment ? (MusicPickerRecommendDataFragment) fragmentC : null;
        if (musicPickerRecommendDataFragment != null) {
            musicPickerRecommendDataFragment.n0(audioList);
        }
    }

    public final void setupConfig(b setupInfo) {
        o.g(setupInfo, "setupInfo");
        m2.j("MicroMsg.AutoRegisterComponentLayout", "setupConfig: ", null);
        k kVar = setupInfo.f280429c;
        if (setupInfo.f280428b) {
            kVar.f221640d = false;
        }
        setupLyricsGroup(kVar.f221638b);
        n(kVar.f221640d, kVar.f221639c);
        x xVar = (x) c(x.class);
        m1 m1VarC = xVar != null ? xVar.c(getDefaultSelectPageTabType()) : null;
        MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = m1VarC instanceof MusicPickerRecommendDataFragment ? (MusicPickerRecommendDataFragment) m1VarC : null;
        if (musicPickerRecommendDataFragment != null) {
            musicPickerRecommendDataFragment.p0(setupInfo.f280427a);
        }
    }
}
