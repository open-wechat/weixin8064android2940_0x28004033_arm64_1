package nj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerLikeBgmFinderCgiFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerMaasRecommendFinderCgiFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendDataFinderCgiFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendFeedFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerNewLifeRecommendDataFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerTemplateClipRecommendFragment;
import com.tencent.mm.plugin.vlog.model.i0;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPickerComponentLayout f311871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MusicPickerComponentLayout musicPickerComponentLayout) {
        super(1);
        this.f311871d = musicPickerComponentLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        MusicPickerComponentLayout musicPickerComponentLayout = this.f311871d;
        boolean zG = musicPickerComponentLayout.g();
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g gVarD = musicPickerComponentLayout.d();
        pj3.e eVarJ = gVarD != null ? gVarD.j() : null;
        i0 scene = musicPickerComponentLayout.getPageType();
        o.g(scene, "scene");
        switch (iIntValue) {
            case 1:
                return new MusicPickerRecommendDataFragment(eVarJ, false, 2, null);
            case 2:
                return new MusicPickerLikeBgmFragment(eVarJ, zG);
            case 3:
            case 6:
            case 10:
            default:
                return new MusicPickerLikeBgmFragment(eVarJ, zG);
            case 4:
                return new MusicPickerMaasRecommendFragment(eVarJ, false);
            case 5:
                return new MusicPickerTemplateClipRecommendFragment(eVarJ);
            case 7:
                return new MusicPickerRecommendDataFinderCgiFragment(eVarJ, zG);
            case 8:
                return new MusicPickerMaasRecommendFinderCgiFragment(eVarJ, zG);
            case 9:
                return new MusicPickerLikeBgmFinderCgiFragment(eVarJ, zG);
            case 11:
                return new MusicPickerNewLifeRecommendDataFragment(eVarJ, zG);
            case 12:
                return new MusicPickerRecommendFeedFragment(eVarJ, zG, scene);
        }
    }
}
