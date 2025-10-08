package cn2;

import android.content.Context;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView;
import com.tencent.mm.plugin.vlog.model.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ki3.r2;
import ph5.p0;

/* loaded from: classes12.dex */
public final class e implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f25432d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f25433e;

    /* renamed from: f, reason: collision with root package name */
    public ti3.h f25434f;

    /* renamed from: g, reason: collision with root package name */
    public EditorAudioView f25435g;

    /* renamed from: h, reason: collision with root package name */
    public List f25436h;

    /* renamed from: i, reason: collision with root package name */
    public final ei3.k f25437i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f25438m;

    /* renamed from: n, reason: collision with root package name */
    public AudioCacheInfo f25439n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f25440o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f25441p;

    /* renamed from: q, reason: collision with root package name */
    public final long f25442q;

    /* renamed from: r, reason: collision with root package name */
    public final List f25443r;

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f25444s;

    public e(ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f25432d = parent;
        this.f25433e = status;
        this.f25436h = p0.f327427d;
        this.f25437i = new ei3.k();
        this.f25441p = true;
        this.f25442q = 500L;
        this.f25443r = new ArrayList();
        this.f25444s = new d(this);
    }

    public final void a() {
        if (this.f25435g != null) {
            return;
        }
        ViewGroup viewGroup = this.f25432d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        EditorAudioView editorAudioView = new EditorAudioView(context, null);
        this.f25435g = editorAudioView;
        editorAudioView.setVisibility(8);
        viewGroup.addView(this.f25435g);
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        this.f25434f = new ti3.h(context2);
        EditorAudioView editorAudioView2 = this.f25435g;
        if (editorAudioView2 != null) {
            editorAudioView2.setBackground(R.drawable.b8v);
        }
        EditorAudioView editorAudioView3 = this.f25435g;
        if (editorAudioView3 != null) {
            editorAudioView3.setOnVisibleChangeCallback(new b(this));
        }
        EditorAudioView editorAudioView4 = this.f25435g;
        if (editorAudioView4 != null) {
            editorAudioView4.enableSelectFinderVideo(v0.a());
        }
        EditorAudioView editorAudioView5 = this.f25435g;
        if (editorAudioView5 != null) {
            IAudioPanelView.resetStyle$default(editorAudioView5, Integer.valueOf(R.drawable.f37735fm), null, null, Integer.valueOf(R.drawable.f38886b40), null, Integer.valueOf(R.raw.popvideo_post_selected_origin), null, null, null, null, null, null, null, true, 8144, null);
        }
        EditorAudioView editorAudioView6 = this.f25435g;
        if (editorAudioView6 != null) {
            editorAudioView6.setCallback(new c(this));
        }
        EditorAudioView editorAudioView7 = this.f25435g;
        if (editorAudioView7 != null) {
            editorAudioView7.setLocalAudioList(this.f25436h);
        }
        EditorAudioView editorAudioView8 = this.f25435g;
        if (editorAudioView8 != null) {
            IAudioPanelView.setup$default(editorAudioView8, "", new ArrayList(), -1L, -1L, false, this.f25437i, this.f25438m, 16, null);
        }
    }

    public final void b() {
        ti3.h hVar = this.f25434f;
        if (hVar != null) {
            hVar.a();
        }
        Iterator it = this.f25443r.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    public final void c() {
        ti3.h hVar = this.f25434f;
        if (hVar != null) {
            hVar.e();
        }
        Iterator it = this.f25443r.iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    public final void d(RecordConfigProvider recordConfigProvider, boolean z16, boolean z17) {
        Integer numValueOf = recordConfigProvider != null ? Integer.valueOf(recordConfigProvider.F) : null;
        ei3.k kVar = this.f25437i;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            ei3.v vVar = ei3.v.f221697e;
            kVar.getClass();
            kVar.f221642f = vVar;
            kVar.f221638b = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_video_editor_lyrics_enable, 0) == 1;
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            ei3.v vVar2 = ei3.v.f221699g;
            kVar.getClass();
            kVar.f221642f = vVar2;
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            ei3.v vVar3 = ei3.v.f221696d;
            kVar.getClass();
            kVar.f221642f = vVar3;
            kVar.f221638b = true;
            kVar.f221641e = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_story_visitor_enable, false);
        } else if (numValueOf != null && numValueOf.intValue() == 5) {
            ei3.v vVar4 = ei3.v.f221698f;
            kVar.getClass();
            kVar.f221642f = vVar4;
        } else if (numValueOf != null && numValueOf.intValue() == 11) {
            ei3.v vVar5 = ei3.v.f221700h;
            kVar.getClass();
            kVar.f221642f = vVar5;
            kVar.f221638b = false;
        }
        kVar.f221640d = z16;
        this.f25438m = z17;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorAudioView editorAudioView = this.f25435g;
        return editorAudioView != null && editorAudioView.onBackPress();
    }

    @Override // ki3.r2
    public void onPause() {
        b();
    }

    @Override // ki3.r2
    public void onResume() {
        if (!this.f25440o || this.f25439n == null) {
            return;
        }
        c();
    }

    @Override // ki3.r2
    public void release() {
        this.f25439n = null;
        ti3.h hVar = this.f25434f;
        if (hVar != null) {
            hVar.d();
        }
        EditorAudioView editorAudioView = this.f25435g;
        if (editorAudioView != null) {
            editorAudioView.destroy();
        }
    }

    @Override // ki3.r2
    public void reset() {
        ti3.h hVar;
        if (this.f25439n == null || (hVar = this.f25434f) == null) {
            return;
        }
        hVar.f(0L);
    }
}
