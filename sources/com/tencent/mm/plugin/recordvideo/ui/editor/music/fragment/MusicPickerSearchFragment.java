package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.b1;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.hr0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerSearchFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerDataFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/component/d;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class MusicPickerSearchFragment extends MusicPickerDataFragment implements com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f147082m;

    /* renamed from: n, reason: collision with root package name */
    public final i0 f147083n;

    /* renamed from: o, reason: collision with root package name */
    public final di5.a f147084o;

    /* renamed from: p, reason: collision with root package name */
    public final String f147085p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f147086q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f147087r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f147088s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f147089t;

    /* renamed from: u, reason: collision with root package name */
    public oj3.c f147090u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f147091v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPickerSearchFragment(pj3.e eVar, boolean z16, i0 scene, di5.a getSearchComponent) {
        super(eVar);
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(getSearchComponent, "getSearchComponent");
        this.f147082m = z16;
        this.f147083n = scene;
        this.f147084o = getSearchComponent;
        this.f147085p = "MicroMsg.MusicPickerSearchFragment[" + hashCode() + ']';
        oh5.i iVar = oh5.i.f319905f;
        this.f147086q = oh5.h.b(iVar, new w(this));
        this.f147087r = oh5.h.b(iVar, new v(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void M(ArrayList audioList, boolean z16) {
        kotlin.jvm.internal.o.g(audioList, "audioList");
        if (z16) {
            oj3.c cVar = this.f147090u;
            if (cVar != null) {
                oj3.c.B0(cVar, audioList, false, 2, null);
            }
        } else {
            oj3.c cVar2 = this.f147090u;
            if (cVar2 != null) {
                cVar2.N0(audioList);
            }
        }
        b0();
        n0(z16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void W() {
        o0();
    }

    public hr0 c0() {
        return hr0.kFinderBgmListTypeSearch;
    }

    public c75.s d0(final di5.a aVar, final di5.p pVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    return new bk3.j();
                }
                MusicPickerSearchFragment musicPickerSearchFragment = this.this$0;
                musicPickerSearchFragment.getClass();
                return new bk3.l(pVar, new a(musicPickerSearchFragment), this.this$0.f147082m, aVar);
            }
        };
    }

    public b1 e0() {
        return b1.f146918d;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void f(qj3.d statusEnum, Bundle bundle) {
        kotlin.jvm.internal.o.g(statusEnum, "statusEnum");
    }

    public boolean f0() {
        return false;
    }

    public void h0(boolean z16) {
    }

    public void j0(View view, int i16, s0 holder) {
        bk3.g gVar;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        oj3.c cVar = this.f147090u;
        if (!(cVar != null && cVar.H0(i16) == 1) || (gVar = (bk3.g) holder.f20435i) == null) {
            return;
        }
        AudioCacheInfo audioCacheInfo = gVar.f16837d;
        audioCacheInfo.f146511w = i16;
        String strA = audioCacheInfo.a();
        m2.j(this.f147085p, "onMusicItemClick: position: " + i16 + ", " + strA, null);
        oj3.c cVar2 = this.f147090u;
        boolean zB = kotlin.jvm.internal.o.b(cVar2 != null ? cVar2.I : null, strA);
        pj3.e eVar = this.f147056d;
        if (!zB) {
            if (eVar != null) {
                eVar.e(O(), audioCacheInfo, true, false);
            }
            oj3.c cVar3 = this.f147090u;
            if (cVar3 != null) {
                cVar3.M0(strA);
            }
        } else if (eVar != null) {
            pj3.e.c(eVar, O(), gVar.f16837d, false, false, 8, null);
        }
        U(view, gVar);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void k(boolean z16) {
        this.f147091v = z16;
    }

    public void k0(boolean z16) {
    }

    public void l0(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iY = ((LinearLayoutManager) layoutManager).y();
        oj3.c cVar = this.f147090u;
        if (cVar == null || iY != cVar.getItemCount() - 1 || !this.f147091v || cVar.J0()) {
            return;
        }
        ArrayList arrayList = cVar.H;
        int size = arrayList.size();
        arrayList.add(new bk3.i());
        cVar.notifyItemRangeInserted(size, 1);
        ((xj3.b) this.f147087r.getValue()).a(((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d) this.f147086q.getValue()).u(), true, e0(), null);
    }

    public void n0(boolean z16) {
    }

    public final void o0() {
        this.f147089t = !this.f147088s;
        oj3.c cVar = this.f147090u;
        if (cVar != null && cVar.f320255J == 0) {
            ((xj3.b) this.f147087r.getValue()).a(((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d) this.f147086q.getValue()).u(), false, e0(), null);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.f(new t(this));
        }
        pj3.e eVar = this.f147056d;
        if (eVar != null) {
            eVar.d(3, new u(this));
        }
        oj3.e eVar2 = new oj3.e(d0(new q(this), new r(this)), new ArrayList());
        this.f147090u = eVar2;
        eVar2.f20416o = new s(this);
        WxRecyclerView wxRecyclerView2 = this.f147057e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(eVar2);
        }
        this.f147088s = true;
        if (this.f147089t) {
            o0();
        }
    }

    public void p0(nj3.d dVar) {
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void q() {
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerSearchFragment", "refreshSearchList", "()V", "Undefined", "scrollToPosition", "(I)V");
            wxRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerSearchFragment", "refreshSearchList", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        oj3.c cVar = this.f147090u;
        if (cVar != null) {
            cVar.N0(new LinkedList());
        }
        oj3.c cVar2 = this.f147090u;
        if (cVar2 == null) {
            return;
        }
        cVar2.f320255J = 0;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public String u() {
        return "";
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    /* renamed from: v, reason: from getter */
    public oj3.c getF147090u() {
        return this.f147090u;
    }
}
