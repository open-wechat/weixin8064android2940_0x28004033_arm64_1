package rj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerTemplateClipRecommendFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.a0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import pj3.e;

/* loaded from: classes12.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f346604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f346605e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar, d dVar) {
        super(1);
        this.f346604d = lVar;
        this.f346605e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MusicPickerTemplateClipRecommendFragment defaultTabFragmentInstance;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l lVar = this.f346604d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        if (zBooleanValue) {
            MusicPickerComponentLayout musicPickerComponentLayoutD = this.f346605e.d();
            TemplateClipMusicPickerComponentLayout templateClipMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof TemplateClipMusicPickerComponentLayout ? (TemplateClipMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
            if (templateClipMusicPickerComponentLayout != null && (defaultTabFragmentInstance = templateClipMusicPickerComponentLayout.getDefaultTabFragmentInstance()) != null && !defaultTabFragmentInstance.f147095p) {
                m2.j(defaultTabFragmentInstance.f147093n, "onActivate: ", null);
                defaultTabFragmentInstance.f147095p = true;
                e eVar = defaultTabFragmentInstance.f147056d;
                if (eVar != null) {
                    eVar.d(5, new a0(defaultTabFragmentInstance));
                }
                WxRecyclerView wxRecyclerView = defaultTabFragmentInstance.f147057e;
                if (wxRecyclerView != null) {
                    wxRecyclerView.setAdapter(defaultTabFragmentInstance.f147094o);
                }
                WxRecyclerView wxRecyclerView2 = defaultTabFragmentInstance.f147057e;
                if (wxRecyclerView2 != null) {
                    wxRecyclerView2.post(new b0(defaultTabFragmentInstance));
                }
                defaultTabFragmentInstance.b0();
            }
        }
        return f0.f319900a;
    }
}
