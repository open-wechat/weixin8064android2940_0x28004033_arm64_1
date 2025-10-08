package rj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.SingleVideoEditMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSingleVideoEditRecommendFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerTemplateClipRecommendFragment;
import di5.l;
import kotlin.jvm.internal.q;
import pj3.e;

/* loaded from: classes12.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ SingleVideoEditMusicPickerComponentLayout f346602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SingleVideoEditMusicPickerComponentLayout singleVideoEditMusicPickerComponentLayout) {
        super(1);
        this.f346602d = singleVideoEditMusicPickerComponentLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = SingleVideoEditMusicPickerComponentLayout.f147025h;
        g gVarD = this.f346602d.d();
        e eVarJ = gVarD != null ? gVarD.j() : null;
        if (iIntValue != 5 && iIntValue == 6) {
            return new MusicPickerSingleVideoEditRecommendFragment(eVarJ);
        }
        return new MusicPickerTemplateClipRecommendFragment(eVarJ);
    }
}
