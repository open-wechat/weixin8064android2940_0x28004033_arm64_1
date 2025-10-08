package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.ks;
import wq4.v64;

/* loaded from: classes12.dex */
public class a1 extends a implements d, pj3.b {
    public String A;
    public ii3.z B;
    public long C;
    public int D;
    public pj3.e E;
    public pj3.d F;
    public final c65.c G;
    public final Runnable H;
    public final ArrayList I;

    /* renamed from: J, reason: collision with root package name */
    public b1 f146898J;
    public boolean K;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f146899h;

    /* renamed from: i, reason: collision with root package name */
    public final String f146900i;

    /* renamed from: m, reason: collision with root package name */
    public View f146901m;

    /* renamed from: n, reason: collision with root package name */
    public View f146902n;

    /* renamed from: o, reason: collision with root package name */
    public View f146903o;

    /* renamed from: p, reason: collision with root package name */
    public EditText f146904p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f146905q;

    /* renamed from: r, reason: collision with root package name */
    public RecyclerView f146906r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f146907s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f146908t;

    /* renamed from: u, reason: collision with root package name */
    public View f146909u;

    /* renamed from: v, reason: collision with root package name */
    public View f146910v;

    /* renamed from: w, reason: collision with root package name */
    public RecyclerView f146911w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f146912x;

    /* renamed from: y, reason: collision with root package name */
    public oj3.c f146913y;

    /* renamed from: z, reason: collision with root package name */
    public String f146914z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(ViewGroup parent, z status, boolean z16) {
        super(parent, status);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f146899h = z16;
        this.f146900i = "MicroMsg.MusicSearchInputComponent";
        ei3.v vVar = ei3.v.f221696d;
        this.G = new c65.c();
        this.H = new z0(this);
        this.I = new ArrayList();
        this.f146898J = b1.f146918d;
    }

    public static final void d(a1 a1Var, boolean z16) {
        EditText editText = a1Var.f146904p;
        if (editText != null) {
            m2.j(a1Var.l(), "setImeVisibility: " + z16, null);
            Runnable runnable = a1Var.H;
            if (z16) {
                editText.post(runnable);
                return;
            }
            editText.removeCallbacks(runnable);
            InputMethodManager inputMethodManager = (InputMethodManager) a1Var.f146916g.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void A() {
        LinearLayout linearLayout = this.f146908t;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView = this.f146906r;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        TextView textView = this.f146907s;
        if (textView != null) {
            textView.setVisibility(0);
        }
        View view = this.f146910v;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showNoResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showNoResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void M(ArrayList audioList, boolean z16) {
        EditorAudioView.a aVar;
        kotlin.jvm.internal.o.g(audioList, "audioList");
        if (!z16) {
            this.D = 0;
        }
        RecyclerView recyclerView = this.f146906r;
        AudioCacheInfo audioCacheInfo = (AudioCacheInfo) ph5.n0.X(audioList);
        ks ksVar = audioCacheInfo != null ? audioCacheInfo.H : null;
        pj3.d dVar = this.F;
        if (dVar != null && (aVar = ((e) dVar).f146936a.f146947o) != null) {
            aVar.k(recyclerView, ksVar);
        }
        LinearLayout linearLayout = this.f146908t;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.f146906r;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        TextView textView = this.f146907s;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.f146910v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showResultList", "(Ljava/util/ArrayList;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showResultList", "(Ljava/util/ArrayList;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16) {
            oj3.c cVar = this.f146913y;
            if (cVar != null) {
                oj3.c.B0(cVar, audioList, false, 2, null);
                return;
            }
            return;
        }
        oj3.c cVar2 = this.f146913y;
        if (cVar2 != null) {
            cVar2.N0(audioList);
        }
    }

    @Override // qj3.b
    public void b() {
        View viewA = a(R.id.pza);
        this.f146901m = viewA;
        if (viewA != null) {
            viewA.setOnClickListener(new t0(this));
        }
        View viewA2 = a(R.id.pz7);
        this.f146902n = viewA2;
        if (viewA2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewA2, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "initSearchInputViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "initSearchInputViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewA3 = a(R.id.qgo);
        this.f146903o = viewA3;
        Context context = this.f146916g;
        if (viewA3 != null) {
            viewA3.setContentDescription(is4.a.r(context, R.string.f45986ig));
        }
        View view = this.f146903o;
        if (view != null) {
            view.setOnClickListener(new u0(this));
        }
        EditText editText = (EditText) a(R.id.nm8);
        this.f146904p = editText;
        if (editText != null) {
            editText.setOnClickListener(new v0(this));
        }
        ImageView imageView = (ImageView) a(R.id.nm_);
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_search, is4.a.d(context, R.color.FG_2)));
        }
        ImageView imageView2 = (ImageView) a(R.id.nm9);
        this.f146905q = imageView2;
        if (imageView2 != null) {
            imageView2.setImageDrawable(gk.e(context, R.raw.icons_filled_close2, is4.a.d(context, R.color.FG_2)));
        }
        ImageView imageView3 = this.f146905q;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new w0(this));
        }
        this.f146909u = a(R.id.nma);
        this.f146906r = (RecyclerView) a(R.id.nmh);
        this.f146907s = (TextView) a(R.id.nmf);
        this.f146908t = (LinearLayout) a(R.id.nme);
        RecyclerView recyclerView = this.f146906r;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        }
        RecyclerView recyclerView2 = this.f146906r;
        if (recyclerView2 != null) {
            recyclerView2.f(new x0(this));
        }
        oj3.c cVarG = g(new ArrayList());
        this.f146913y = cVarG;
        if (cVarG != null) {
            cVarG.f20416o = new j0(this);
        }
        RecyclerView recyclerView3 = this.f146906r;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(cVarG);
        }
        this.f146910v = a(R.id.sax);
        this.f146911w = (RecyclerView) a(R.id.say);
        this.f146912x = (TextView) a(R.id.saz);
        RecyclerView recyclerView4 = this.f146911w;
        if (recyclerView4 != null) {
            recyclerView4.setLayoutManager(new GridLayoutManager(context, 2));
        }
        s0 s0Var = new s0(new c75.s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.component.MusicSearchInputComponent$getSearchCategoryViewFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                this.this$0.getClass();
                return new yj3.e();
            }
        }, this.I);
        s0Var.f20416o = new r0(this);
        RecyclerView recyclerView5 = this.f146911w;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(s0Var);
        }
        EditText editText2 = this.f146904p;
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new n0(this));
        }
        EditText editText3 = this.f146904p;
        if (editText3 != null) {
            editText3.addTextChangedListener(new o0(this));
        }
        EditText editText4 = this.f146904p;
        if (editText4 != null) {
            editText4.setOnEditorActionListener(new p0(this));
        }
        pj3.e eVar = this.E;
        if (eVar != null) {
            eVar.d(j(), new q0(this));
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a
    public void c(boolean z16) {
        qj3.c.a(this.f337608d, y.f147014h, null, 2, null);
        View view = this.f146902n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "hideSearchUI", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "hideSearchUI", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        n();
    }

    public c75.s e(final di5.a aVar, final di5.p pVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.component.MusicSearchInputComponent$buildRVItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    return new bk3.j();
                }
                a1 a1Var = this.this$0;
                return new bk3.l(pVar, a1Var, a1Var.f146899h, aVar);
            }
        };
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void f(qj3.d statusEnum, Bundle bundle) {
        kotlin.jvm.internal.o.g(statusEnum, "statusEnum");
        this.f337608d.f(statusEnum, bundle);
    }

    public oj3.c g(ArrayList initData) {
        kotlin.jvm.internal.o.g(initData, "initData");
        return new oj3.e(e(new k0(this), new l0(this)), initData);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public Activity getActivity() {
        Context context = this.f146916g;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public AudioCacheInfo h(v64 protoInfo) {
        kotlin.jvm.internal.o.g(protoInfo, "protoInfo");
        return AudioCacheInfo.f146494J.c(protoInfo, 3);
    }

    public void i(boolean z16, b1 searchType, ks ksVar) {
        kotlin.jvm.internal.o.g(searchType, "searchType");
        l();
        if (x8.K0(this.f146914z)) {
            return;
        }
        if (!z16 && ksVar == null) {
            x();
            Bundle bundle = new Bundle();
            bundle.putString("key_string_1", this.f146914z);
            this.f337608d.f(y.f147013g, bundle);
        }
        String str = this.f146914z;
        if (str == null) {
            str = "";
        }
        ii3.z zVar = this.B;
        if (zVar != null) {
            zVar.e();
        }
        long j16 = this.C;
        oj3.c cVar = this.f146913y;
        ii3.z zVar2 = new ii3.z(j16, str, cVar != null ? cVar.f320255J : 0, 0L, 0, 0, 16, null);
        this.B = zVar2;
        ma5.g gVarJ = zVar2.j();
        if (gVarJ != null) {
            gVarJ.m(this.G);
            gVarJ.s(new m0(this, str, z16));
        }
    }

    public int j() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void k(boolean z16) {
        this.K = z16;
    }

    public String l() {
        return this.f146900i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m() {
        /*
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r3.f146906r
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L13
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Le
            r0 = r1
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 != r1) goto L13
            r0 = r1
            goto L14
        L13:
            r0 = r2
        L14:
            if (r0 != 0) goto L2c
            android.widget.TextView r0 = r3.f146912x
            if (r0 == 0) goto L27
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = r2
        L23:
            if (r0 != r1) goto L27
            r0 = r1
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 == 0) goto L2b
            goto L2c
        L2b:
            r1 = r2
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1.m():boolean");
    }

    public void n() {
        ii3.z zVar = this.B;
        if (zVar != null) {
            zVar.e();
        }
        this.B = null;
        oj3.c cVar = this.f146913y;
        if (cVar != null) {
            cVar.f320255J = 0;
        }
        this.C = 0L;
        EditText editText = this.f146904p;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
        this.f146914z = "";
        this.A = "";
        this.D = 0;
        this.f146898J = b1.f146918d;
        oj3.c cVar2 = this.f146913y;
        if (cVar2 != null) {
            cVar2.N0(new LinkedList());
        }
    }

    public boolean p() {
        return false;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void q() {
        if (kotlin.jvm.internal.o.b(this.A, this.f146914z)) {
            m2.s(l(), "refreshSearchList: same string, no need to update", null);
            return;
        }
        yi3.h hVar = yi3.h.f437076a;
        yi3.h.c(hVar, "KEY_SEARCH_MUSIC_COUNT_INT", 0, 2, null);
        String str = this.f146914z;
        kotlin.jvm.internal.o.d(str);
        hVar.e("KEY_SEARCH_MUSIC_LIST_STRING", str);
        RecyclerView recyclerView = this.f146906r;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "refreshSearchList", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "refreshSearchList", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        oj3.c cVar = this.f146913y;
        if (cVar != null) {
            cVar.N0(new LinkedList());
        }
        this.C = 0L;
        oj3.c cVar2 = this.f146913y;
        if (cVar2 != null) {
            cVar2.f320255J = 0;
        }
        this.A = this.f146914z;
        b1 b1Var = b1.f146918d;
        this.f146898J = b1Var;
        i(false, b1Var, null);
    }

    public boolean r() {
        return false;
    }

    @Override // pj3.b
    public void s(View itemView, bk3.g feed, int i16) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(feed, "feed");
        pj3.e eVar = this.E;
        if (eVar != null) {
            eVar.b(feed.f16837d);
        }
    }

    public void t() {
        LinearLayout linearLayout = this.f146908t;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView = this.f146906r;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        TextView textView = this.f146907s;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.f146910v;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showSearchCategory", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showSearchCategory", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public String u() {
        String str = this.f146914z;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    /* renamed from: v */
    public oj3.c getF147090u() {
        return this.f146913y;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void x() {
        LinearLayout linearLayout = this.f146908t;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        RecyclerView recyclerView = this.f146906r;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        TextView textView = this.f146907s;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.f146910v;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showSearching", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showSearching", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
