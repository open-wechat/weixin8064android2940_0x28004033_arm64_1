package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerLikeBgmFinderCgiFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendFeedFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dz0.a7;
import kotlin.Metadata;
import m00.j0;
import m00.k0;
import y00.v0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerDataFragment;", "Landroidx/fragment/app/Fragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public abstract class MusicPickerDataFragment extends HellAndroidXFragment {

    /* renamed from: d */
    public final pj3.e f147056d;

    /* renamed from: e */
    public WxRecyclerView f147057e;

    /* renamed from: f */
    public TextView f147058f;

    /* renamed from: g */
    public LinearLayout f147059g;

    /* renamed from: h */
    public final c65.c f147060h;

    /* renamed from: i */
    public final String f147061i;

    public MusicPickerDataFragment() {
        this(null);
    }

    public void A() {
        Z();
    }

    public boolean N() {
        return this instanceof MusicPickerLikeBgmFinderCgiFragment;
    }

    public abstract int O();

    public boolean P() {
        return this instanceof MusicPickerRecommendFeedFragment;
    }

    public void S() {
        this.f147060h.dead();
    }

    public final void T(View view, bk3.g gVar) {
        ek3.a.a(ek3.a.f221951a, this.f147056d, O(), gVar, view, false, true, null, 64, null);
    }

    public final void U(View view, bk3.g gVar) {
        ek3.a.a(ek3.a.f221951a, this.f147056d, O(), gVar, view, true, false, null, 64, null);
    }

    public void V() {
    }

    public void W() {
    }

    public void X(String musicId, boolean z16) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
    }

    public final void Y() {
        LinearLayout linearLayout = this.f147059g;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(8);
        }
        TextView textView = this.f147058f;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void Z() {
        LinearLayout linearLayout = this.f147059g;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(8);
        }
        TextView textView = this.f147058f;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public void b0() {
        LinearLayout linearLayout = this.f147059g;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(0);
        }
        TextView textView = this.f147058f;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        toString();
        return inflater.inflate(R.layout.dcx, viewGroup, false);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        toString();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        toString();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        m2.j(this.f147061i, "onViewCreated: " + this, null);
        this.f147059g = (LinearLayout) view.findViewById(R.id.q1j);
        this.f147058f = (TextView) view.findViewById(R.id.q1k);
        this.f147057e = (WxRecyclerView) view.findViewById(R.id.pz4);
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(getContext(), 1, false);
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(wxLinearLayoutManager);
        }
        WxRecyclerView wxRecyclerView2 = this.f147057e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.P(new b());
        }
        Context context = getContext();
        WxRecyclerView wxRecyclerView3 = this.f147057e;
        if (N()) {
            zj3.f fVar = zj3.f.f445285a;
            boolean zP = P();
            bv4.m mVarC = n0.c(k0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (((a7) ((k0) mVarC)).Ca(j0.f301606i) && context != null && wxRecyclerView3 != null && zP) {
                if (zj3.f.f445290f == null) {
                    bv4.m mVarC2 = n0.c(v0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    zj3.f.f445290f = new dj2.f(context, 0);
                }
                c75.o.b(wxRecyclerView3, new zj3.a(), zj3.b.f445279d);
            }
        }
    }

    public void x() {
        Y();
    }

    public MusicPickerDataFragment(pj3.e eVar) {
        this.f147056d = eVar;
        this.f147060h = new c65.c();
        this.f147061i = "MicroMsg.MusicPickerDataFragment";
    }
}
