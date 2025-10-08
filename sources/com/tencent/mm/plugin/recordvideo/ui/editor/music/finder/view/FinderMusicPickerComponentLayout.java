package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.i0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendDataFinderCgiFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.k;
import java.util.List;
import jj3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rJ\u0014\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/view/FinderMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment;", "getDefaultTabFragmentInstance", "", "getPageTypeArray", "", "getDefaultSelectPageTabType", "getLikeTabType", "", "yes", "Loh5/f0;", "setPlayFirstSongOnRecommendFinish", "Ljj3/b;", "setupInfo", "setupConfig", "", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderMusicPickerComponentLayout extends MusicPickerComponentLayout {

    /* renamed from: g, reason: collision with root package name */
    public final String f147052g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f147052g = "MicroMsg.Finder.MusicPickerComponentLayout";
    }

    private final MusicPickerRecommendDataFragment getDefaultTabFragmentInstance() {
        return (MusicPickerRecommendDataFragment) e(MusicPickerRecommendDataFinderCgiFragment.class);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getDefaultSelectPageTabType() {
        return 7;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getLikeTabType() {
        return 9;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int[] getPageTypeArray() {
        return new int[]{getDefaultSelectPageTabType(), getLikeTabType()};
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public a m() {
        i0 i0Var = new i0(this, this, false, null, false, null, 60, null);
        g gVarD = d();
        i0Var.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        i0Var.F = gVarD2 != null ? gVarD2.f146949q : null;
        return i0Var;
    }

    public final void o() {
        MusicPickerRecommendDataFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.k0();
        }
    }

    public final void setLocalAudioList(List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
        MusicPickerRecommendDataFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.n0(audioList);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public void setPlayFirstSongOnRecommendFinish(boolean z16) {
        MusicPickerRecommendDataFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.f147080t = z16;
        }
    }

    public final void setupConfig(b setupInfo) {
        o.g(setupInfo, "setupInfo");
        m2.j(this.f147052g, "setupConfig: ", null);
        k kVar = setupInfo.f280429c;
        if (setupInfo.f280428b) {
            kVar.f221640d = false;
        }
        setupLyricsGroup(kVar.f221638b);
        n(kVar.f221640d, kVar.f221639c);
        MusicPickerRecommendDataFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.p0(setupInfo.f280427a);
        }
    }
}
