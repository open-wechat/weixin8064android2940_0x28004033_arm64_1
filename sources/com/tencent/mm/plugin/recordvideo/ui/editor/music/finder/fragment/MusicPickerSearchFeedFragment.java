package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bk3.j;
import c75.r;
import c75.s;
import c75.s0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.b1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment;
import com.tencent.mm.plugin.vlog.model.i0;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import wq4.hr0;
import xj3.k;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerSearchFeedFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerSearchFragment;", "Lpj3/c;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MusicPickerSearchFeedFragment extends MusicPickerSearchFragment implements pj3.c {

    /* renamed from: w */
    public k f147042w;

    /* renamed from: x */
    public nj3.d f147043x;

    /* renamed from: y */
    public boolean f147044y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPickerSearchFeedFragment(pj3.e eVar, boolean z16, i0 scene, di5.a getSearchComponent) {
        super(eVar, z16, scene, getSearchComponent);
        o.g(scene, "scene");
        o.g(getSearchComponent, "getSearchComponent");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public boolean N() {
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 13;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public boolean P() {
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void S() {
        super.S();
        k kVar = this.f147042w;
        if (kVar != null) {
            kVar.c();
        }
        this.f147042w = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public hr0 c0() {
        return hr0.kFinderBgmListTypeSearchFeedCard;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public s d0(di5.a aVar, final p pVar) {
        return new s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerSearchFeedFragment$getItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == 2) {
                    return new j();
                }
                p pVar2 = pVar;
                MusicPickerSearchFeedFragment musicPickerSearchFeedFragment = this;
                return new yj3.c(pVar2, musicPickerSearchFeedFragment, musicPickerSearchFeedFragment.f147082m);
            }
        };
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public b1 e0() {
        return b1.f146920f;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public boolean f0() {
        k kVar = this.f147042w;
        if (kVar != null) {
            return kVar.f424308n;
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public void h0(boolean z16) {
        this.f147044y = z16;
        k kVar = this.f147042w;
        if (kVar != null) {
            kVar.f424302h = z16;
            if (z16) {
                kVar.a(false);
            } else {
                kVar.f("onDrawerVisibleChanged");
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public void j0(View view, int i16, s0 holder) {
        o.g(view, "view");
        o.g(holder, "holder");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public void k0(boolean z16) {
        k kVar;
        if (z16 || (kVar = this.f147042w) == null) {
            return;
        }
        kVar.f("onResultVisibleChanged");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public void l0(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        k kVar = this.f147042w;
        if (kVar != null) {
            kVar.a(false);
        }
        super.l0(recyclerView);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public void n0(boolean z16) {
        if (z16) {
            return;
        }
        ((t0) t0.f344539d).B(new g(this));
    }

    @Override // pj3.c
    public void o(View itemView, bk3.g item, int i16) throws Throwable {
        o.g(itemView, "itemView");
        o.g(item, "item");
        k kVar = this.f147042w;
        if (kVar != null) {
            kVar.b(item, i16);
        }
        U(itemView, item);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        k kVar = this.f147042w;
        if (kVar != null) {
            kVar.f("onPause");
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        k kVar = this.f147042w;
        if (kVar != null) {
            kVar.a(true);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        this.f147042w = new k(getActivity(), 13, this.f147057e, this.f147090u, this.f147056d, this.f147043x, this.f147083n, this.f147044y);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment
    public void p0(nj3.d dVar) {
        this.f147043x = dVar;
    }

    @Override // pj3.b
    public void s(View itemView, bk3.g feed, int i16) {
        o.g(itemView, "itemView");
        o.g(feed, "feed");
        pj3.e eVar = this.f147056d;
        if (eVar != null) {
            eVar.b(feed.f16837d);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void x() {
        k kVar = this.f147042w;
        if (kVar != null) {
            kVar.f("showSearching");
        }
        Y();
    }
}
