package com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.j1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSingleVideoEditRecommendFragment;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.k;
import java.util.List;
import jj3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rj3.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/drawer/SingleVideoEditMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerSingleVideoEditRecommendFragment;", "getDefaultTabFragmentInstance", "", "getPageTypeArray", "", "getDefaultSelectPageTabType", "Ljj3/b;", "setupInfo", "Loh5/f0;", "setupConfig", "", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class SingleVideoEditMusicPickerComponentLayout extends MusicPickerComponentLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f147025h = 0;

    /* renamed from: g, reason: collision with root package name */
    public final String f147026g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleVideoEditMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f147026g = "MicroMsg.SingleVideoEditMusicPickerComponentLayout";
    }

    private final MusicPickerSingleVideoEditRecommendFragment getDefaultTabFragmentInstance() {
        return (MusicPickerSingleVideoEditRecommendFragment) e(MusicPickerSingleVideoEditRecommendFragment.class);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getDefaultSelectPageTabType() {
        return 6;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int[] getPageTypeArray() {
        return new int[]{6};
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public x l() {
        return new x(this, this, getPageTypeArray(), getDefaultSelectPageTabType(), new a(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a m() {
        j1 j1Var = new j1(this, this);
        g gVarD = d();
        j1Var.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        j1Var.F = gVarD2 != null ? gVarD2.f146949q : null;
        return j1Var;
    }

    public final void o() {
        m2.j(this.f147026g, "onActivate: ", null);
        MusicPickerSingleVideoEditRecommendFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.k0();
        }
    }

    public final void setLocalAudioList(List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
        MusicPickerSingleVideoEditRecommendFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.n0(audioList);
        }
    }

    public final void setupConfig(b setupInfo) {
        o.g(setupInfo, "setupInfo");
        m2.j(this.f147026g, "setupConfig: ", null);
        k kVar = setupInfo.f280429c;
        if (setupInfo.f280428b) {
            kVar.f221640d = false;
        }
        setupLyricsGroup(kVar.f221638b);
        n(kVar.f221640d, kVar.f221639c);
        MusicPickerSingleVideoEditRecommendFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.p0(setupInfo.f280427a);
        }
    }
}
