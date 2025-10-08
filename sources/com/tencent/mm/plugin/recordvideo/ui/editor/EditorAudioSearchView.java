package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.VideoBGMSearchStruct;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dj3.m;
import ei3.v;
import hj3.i;
import hj3.j;
import hj3.k;
import hj3.l;
import hj3.n;
import hj3.p;
import hj3.q;
import hj3.r;
import hj3.s;
import hj3.t;
import hj3.u;
import ii3.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ma5.g;
import yi3.h;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0016B\u0019\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\b\"\u0010#B!\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010$\u001a\u00020\u0006\u00a2\u0006\u0004\b\"\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002J\u0017\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView;", "Landroid/widget/RelativeLayout;", "", "visible", "Loh5/f0;", "setImeVisibility", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "setScene", "isShow", "setShow", "position", "setSelection", "(Ljava/lang/Integer;)V", "", "B", "J", "getMRelatedRecId", "()J", "setMRelatedRecId", "(J)V", "mRelatedRecId", "Lhj3/i;", "C", "Lhj3/i;", "getCallback", "()Lhj3/i;", "setCallback", "(Lhj3/i;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class EditorAudioSearchView extends RelativeLayout {
    public static final /* synthetic */ int H = 0;
    public long A;

    /* renamed from: B, reason: from kotlin metadata */
    public long mRelatedRecId;

    /* renamed from: C, reason: from kotlin metadata */
    public i callback;
    public int D;
    public z E;
    public final s F;
    public final Runnable G;

    /* renamed from: d, reason: collision with root package name */
    public final String f146705d;

    /* renamed from: e, reason: collision with root package name */
    public int f146706e;

    /* renamed from: f, reason: collision with root package name */
    public View f146707f;

    /* renamed from: g, reason: collision with root package name */
    public View f146708g;

    /* renamed from: h, reason: collision with root package name */
    public View f146709h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f146710i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f146711m;

    /* renamed from: n, reason: collision with root package name */
    public EditText f146712n;

    /* renamed from: o, reason: collision with root package name */
    public Button f146713o;

    /* renamed from: p, reason: collision with root package name */
    public RecyclerView f146714p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f146715q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f146716r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f146717s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f146718t;

    /* renamed from: u, reason: collision with root package name */
    public m f146719u;

    /* renamed from: v, reason: collision with root package name */
    public long f146720v;

    /* renamed from: w, reason: collision with root package name */
    public int f146721w;

    /* renamed from: x, reason: collision with root package name */
    public int f146722x;

    /* renamed from: y, reason: collision with root package name */
    public String f146723y;

    /* renamed from: z, reason: collision with root package name */
    public AudioCacheInfo f146724z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAudioSearchView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f146705d = "MicroMsg.EditorAudioSearchView";
        this.f146722x = -1;
        v vVar = v.f221696d;
        this.D = 0;
        this.F = new s(this);
        this.G = new u(this);
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImeVisibility(boolean z16) {
        Runnable runnable = this.G;
        if (z16) {
            post(runnable);
            return;
        }
        removeCallbacks(runnable);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    public final void b() {
        EditorAudioView.a callback;
        f();
        ii3.u uVar = ii3.v.f270414h;
        ii3.v.f270416j.f58632e = 1L;
        uVar.a();
        g();
        EditText editText = this.f146712n;
        if (editText != null) {
            editText.clearFocus();
        }
        i iVar = this.callback;
        if (iVar != null && (callback = ((d) iVar).f146878a.getCallback()) != null) {
            callback.a();
        }
        i iVar2 = this.callback;
        if (iVar2 != null) {
            EditorAudioView editorAudioView = ((d) iVar2).f146878a;
            editorAudioView.setShowAudioPanel(true);
            editorAudioView.k(false);
            if (editorAudioView.getWithMusic()) {
                editorAudioView.g(editorAudioView.f146726J, true);
            } else {
                editorAudioView.I.x(null);
                EditorAudioView.a callback2 = editorAudioView.getCallback();
                if (callback2 != null) {
                    callback2.j(null);
                }
            }
            EditorAudioView.a callback3 = editorAudioView.getCallback();
            if (callback3 != null) {
                callback3.e();
            }
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void c(boolean z16) {
        if (x8.K0(this.f146723y)) {
            return;
        }
        if (!z16) {
            LinearLayout linearLayout = this.f146716r;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RecyclerView recyclerView = this.f146714p;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            TextView textView = this.f146715q;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        z zVar = this.E;
        if (zVar != null) {
            zVar.e();
        }
        long j16 = this.f146720v;
        String str = this.f146723y;
        o.d(str);
        z zVar2 = new z(j16, str, this.f146721w, this.mRelatedRecId, 0, this.D, 16, null);
        this.E = zVar2;
        g gVarJ = zVar2.j();
        if (gVarJ != null) {
            gVarJ.s(new j(this, z16));
        }
    }

    public final void d() {
        View.inflate(getContext(), R.layout.cwf, this);
        this.f146710i = (TextView) findViewById(R.id.nm7);
        this.f146711m = (TextView) findViewById(R.id.nml);
        this.f146712n = (EditText) findViewById(R.id.nm8);
        this.f146713o = (Button) findViewById(R.id.nmb);
        this.f146714p = (RecyclerView) findViewById(R.id.nmh);
        this.f146715q = (TextView) findViewById(R.id.nmf);
        this.f146716r = (LinearLayout) findViewById(R.id.nme);
        this.f146717s = (ImageView) findViewById(R.id.nm9);
        this.f146707f = findViewById(R.id.nmk);
        this.f146708g = findViewById(R.id.nmi);
        this.f146709h = findViewById(R.id.nm6);
        this.f146718t = (ImageView) findViewById(R.id.nm_);
        RecyclerView recyclerView = this.f146714p;
        if (recyclerView != null) {
            recyclerView.setFocusable(false);
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f16 = (17.0f * displayMetrics.density) / context.getResources().getDisplayMetrics().density;
        TextView textView = this.f146710i;
        if (textView != null) {
            textView.setTextSize(1, f16);
        }
        TextView textView2 = this.f146711m;
        if (textView2 != null) {
            textView2.setTextSize(1, f16);
        }
        Button button = this.f146713o;
        if (button != null) {
            button.setTextSize(1, f16);
        }
        ImageView imageView = this.f146718t;
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_search, is4.a.d(getContext(), R.color.a7d)));
        }
        Button button2 = this.f146713o;
        if (button2 != null) {
            button2.setEnabled(false);
        }
        ImageView imageView2 = this.f146717s;
        if (imageView2 != null) {
            imageView2.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_close2, is4.a.d(getContext(), R.color.a9z)));
        }
        ImageView imageView3 = this.f146717s;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new k(this));
        }
        RecyclerView recyclerView2 = this.f146714p;
        ViewGroup.LayoutParams layoutParams = recyclerView2 != null ? recyclerView2.getLayoutParams() : null;
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = nk.c(getContext()) + is4.a.b(getContext(), 16);
        RecyclerView recyclerView3 = this.f146714p;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        RecyclerView recyclerView4 = this.f146714p;
        if (recyclerView4 != null) {
            recyclerView4.f(this.F);
        }
        m mVar = new m();
        this.f146719u = mVar;
        RecyclerView recyclerView5 = this.f146714p;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(mVar);
        }
        TextView textView3 = this.f146710i;
        if (textView3 != null) {
            textView3.setOnClickListener(new l(this));
        }
        Button button3 = this.f146713o;
        if (button3 != null) {
            button3.setOnClickListener(new hj3.m(this));
        }
        EditText editText = this.f146712n;
        if (editText != null) {
            editText.setOnFocusChangeListener(new n(this));
        }
        EditText editText2 = this.f146712n;
        if (editText2 != null) {
            editText2.addTextChangedListener(new hj3.o(this));
        }
        EditText editText3 = this.f146712n;
        if (editText3 != null) {
            editText3.setOnEditorActionListener(new p(this));
        }
        m mVar2 = this.f146719u;
        if (mVar2 != null) {
            mVar2.f211966o = new q(this);
        }
        setOnClickListener(new r(this));
        int i16 = nk.b(getContext()).y;
        this.f146706e = i16;
        setTranslationY(i16);
        i();
    }

    public final void e() {
        EditorAudioView.a callback;
        m mVar = this.f146719u;
        if (o.b(mVar != null ? mVar.f211960f : null, this.f146723y)) {
            m2.s(this.f146705d, "refreshSearchList: same string, no need to update", null);
            return;
        }
        h hVar = h.f437076a;
        h.c(hVar, "KEY_SEARCH_MUSIC_COUNT_INT", 0, 2, null);
        String str = this.f146723y;
        o.d(str);
        hVar.e("KEY_SEARCH_MUSIC_LIST_STRING", str);
        m mVar2 = this.f146719u;
        if (mVar2 != null) {
            mVar2.x(null);
        }
        RecyclerView recyclerView = this.f146714p;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "refreshSearchList", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "refreshSearchList", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        m mVar3 = this.f146719u;
        if (mVar3 != null) {
            mVar3.y(new LinkedList());
        }
        Button button = this.f146713o;
        if (button != null) {
            button.setEnabled(false);
        }
        this.f146720v = 0L;
        this.f146722x = -1;
        this.f146721w = 0;
        m mVar4 = this.f146719u;
        if (mVar4 != null) {
            mVar4.f211960f = this.f146723y;
        }
        this.f146724z = null;
        this.A = 0L;
        View view = this.f146707f;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f146708g;
        if (view2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c(false);
        i iVar = this.callback;
        if (iVar == null || (callback = ((d) iVar).f146878a.getCallback()) == null) {
            return;
        }
        callback.a();
    }

    public final void f() {
        if (this.f146724z != null) {
            StringBuilder sb6 = new StringBuilder();
            ii3.u uVar = ii3.v.f270414h;
            if (x8.K0(ii3.v.f270416j.f58633f)) {
                AudioCacheInfo audioCacheInfo = this.f146724z;
                sb6.append(audioCacheInfo != null ? Integer.valueOf(audioCacheInfo.f146496e) : null);
                sb6.append(":1:");
                sb6.append(System.currentTimeMillis() - this.A);
            } else {
                sb6.append(";");
                AudioCacheInfo audioCacheInfo2 = this.f146724z;
                sb6.append(audioCacheInfo2 != null ? Integer.valueOf(audioCacheInfo2.f146496e) : null);
                sb6.append(":1:");
                sb6.append(System.currentTimeMillis() - this.A);
            }
            VideoBGMSearchStruct videoBGMSearchStruct = ii3.v.f270416j;
            videoBGMSearchStruct.f58633f = videoBGMSearchStruct.b("Behavior", videoBGMSearchStruct.f58633f + ((Object) sb6), true);
        }
    }

    public final void g() {
        m2.j(this.f146705d, "reset", null);
        this.f146721w = 0;
        this.f146722x = -1;
        this.f146720v = 0L;
        Button button = this.f146713o;
        if (button != null) {
            button.setEnabled(false);
        }
        EditText editText = this.f146712n;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
        m mVar = this.f146719u;
        if (mVar != null) {
            mVar.f211960f = "";
        }
        if (mVar != null) {
            mVar.x(null);
        }
        RecyclerView recyclerView = this.f146714p;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "reset", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "reset", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        m mVar2 = this.f146719u;
        if (mVar2 != null) {
            mVar2.y(new LinkedList());
        }
        i();
        this.f146723y = null;
        this.f146724z = null;
        this.A = 0L;
        z zVar = this.E;
        if (zVar != null) {
            zVar.e();
        }
        this.E = null;
    }

    public final i getCallback() {
        return this.callback;
    }

    public final long getMRelatedRecId() {
        return this.mRelatedRecId;
    }

    public final void h(int i16) {
        EditorAudioView.a callback;
        m mVar = this.f146719u;
        boolean z16 = false;
        if (mVar != null && mVar.f211959e == i16) {
            return;
        }
        this.f146722x = i16;
        AudioCacheInfo audioCacheInfoV = mVar != null ? mVar.v(i16) : null;
        if (audioCacheInfoV != null && audioCacheInfoV.f146503o == 4) {
            i iVar = this.callback;
        } else {
            if (audioCacheInfoV != null && audioCacheInfoV.f146503o == 3) {
                m mVar2 = this.f146719u;
                if (mVar2 != null) {
                    mVar2.x(Integer.valueOf(i16));
                }
                i iVar2 = this.callback;
                if (iVar2 != null) {
                    d dVar = (d) iVar2;
                    if (audioCacheInfoV != null && audioCacheInfoV.f146503o == 3) {
                        z16 = true;
                    }
                    if (z16 && (callback = dVar.f146878a.getCallback()) != null) {
                        callback.j(audioCacheInfoV);
                    }
                }
                Button button = this.f146713o;
                if (button != null) {
                    button.setEnabled(true);
                }
                f();
            }
        }
        this.f146724z = audioCacheInfoV;
        this.A = System.currentTimeMillis();
    }

    public final void i() {
        View view = this.f146707f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showTagsPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showTagsPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f146708g;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showTagsPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioSearchView", "showTagsPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setCallback(i iVar) {
        this.callback = iVar;
    }

    public final void setMRelatedRecId(long j16) {
        this.mRelatedRecId = j16;
    }

    public final void setScene(int i16) {
        m2.j(this.f146705d, "setScene() called with: scene = " + i16, null);
        this.D = i16;
    }

    public final void setSelection(Integer position) {
        m mVar = this.f146719u;
        if (mVar != null) {
            mVar.x(position);
        }
    }

    public final void setShow(boolean z16) {
        if (!z16) {
            animate().translationY(this.f146706e).withEndAction(new t(this)).start();
            EditText editText = this.f146712n;
            if (editText != null) {
                editText.clearFocus();
                return;
            }
            return;
        }
        ii3.u uVar = ii3.v.f270414h;
        ii3.v.f270416j.f58636i = this.mRelatedRecId;
        setVisibility(0);
        animate().translationY(0.0f).start();
        EditText editText2 = this.f146712n;
        if (editText2 != null) {
            editText2.requestFocus();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAudioSearchView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f146705d = "MicroMsg.EditorAudioSearchView";
        this.f146722x = -1;
        v vVar = v.f221696d;
        this.D = 0;
        this.F = new s(this);
        this.G = new u(this);
        d();
    }
}
