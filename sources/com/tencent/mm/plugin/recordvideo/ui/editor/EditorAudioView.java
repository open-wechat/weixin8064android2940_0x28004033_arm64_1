package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;
import com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.InsectRelativeLayout;
import di5.l;
import dj3.m;
import ei3.k;
import hi3.p;
import hj3.a0;
import hj3.b0;
import hj3.c0;
import hj3.d0;
import hj3.e0;
import hj3.f0;
import hj3.g0;
import hj3.h0;
import hj3.i0;
import hj3.j0;
import hj3.k0;
import hj3.l0;
import hj3.v;
import hj3.w;
import hj3.x;
import hj3.y;
import hj3.z;
import hq.i;
import ii3.p0;
import ii3.u;
import ij3.q;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.chromium.base.BaseSwitches;
import rg0.j1;
import u3.f;
import u3.j;
import wq4.i34;
import wq4.ks;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001]B!\u0012\u0006\u0010V\u001a\u00020U\u0012\b\u0010X\u001a\u0004\u0018\u00010W\u0012\u0006\u0010Y\u001a\u00020\u000f\u00a2\u0006\u0004\bZ\u0010[B\u001b\b\u0016\u0012\u0006\u0010V\u001a\u00020U\u0012\b\u0010X\u001a\u0004\u0018\u00010W\u00a2\u0006\u0004\bZ\u0010\\J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0016\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0015j\b\u0012\u0004\u0012\u00020\f`\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001e\u0010\u001b\u001a\u00020\b2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0019H\u0016J\u0006\u0010\u001d\u001a\u00020\u001cR#\u0010$\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R#\u0010'\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R#\u0010*\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R#\u0010/\u001a\n \u001f*\u0004\u0018\u00010+0+8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010.R#\u00104\u001a\n \u001f*\u0004\u0018\u000100008BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u00103R#\u00109\u001a\n \u001f*\u0004\u0018\u000105058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010!\u001a\u0004\b7\u00108R#\u0010<\u001a\n \u001f*\u0004\u0018\u00010+0+8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b:\u0010!\u001a\u0004\b;\u0010.R\"\u0010C\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010G\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bD\u0010>\u001a\u0004\bE\u0010@\"\u0004\bF\u0010BR\"\u0010K\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bH\u0010>\u001a\u0004\bI\u0010@\"\u0004\bJ\u0010BR$\u0010\u001a\u001a\u0004\u0018\u00010L8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bS\u0010@\u00a8\u0006^"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView;", "Lcom/tencent/mm/ui/widget/InsectRelativeLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/contract/IAudioPanelView;", "", "Lwq4/i34;", "getLyricsItemInfos", "", "show", "Loh5/f0;", "setShowAudioPanel", "enable", "setPlayMusicWhenSearchFinish", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "", "resId", "setBackground", "Lc8/h0;", "player", "setMusicPlayer", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getAllAudioCacheInfo", "setShow", "Lkotlin/Function1;", "callback", "setOnVisibleChangeCallback", "", "getMusicRequestId", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "u", "Loh5/g;", "getMuteMusicText", "()Landroid/widget/TextView;", "muteMusicText", BaseSwitches.V, "getMuteOriginText", "muteOriginText", "w", "getLyricsText", "lyricsText", "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getSelectFinderVideoBtn", "()Landroid/view/View;", "selectFinderVideoBtn", "Landroid/widget/ImageView;", "B", "getFavFinderVideoRedDot", "()Landroid/widget/ImageView;", "favFinderVideoRedDot", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioSelectFinderVideoView;", "C", "getSelectFinderVideoPanel", "()Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioSelectFinderVideoView;", "selectFinderVideoPanel", "H", "getCenterCloseGroup", "centerCloseGroup", "P", "Z", "getMuteOriginDefault", "()Z", "setMuteOriginDefault", "(Z)V", "muteOriginDefault", "Q", "getMuteOrigin", "setMuteOrigin", "muteOrigin", "R", "getWithMusic", "setWithMusic", "withMusic", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;", ExifInterface.LONGITUDE_WEST, "Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;", "getCallback", "()Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;", "setCallback", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;)V", "getShouldShowSelectFinderVideoRedDot", "shouldShowSelectFinderVideoRedDot", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "a", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class EditorAudioView extends InsectRelativeLayout implements IAudioPanelView {

    /* renamed from: l1 */
    public static final /* synthetic */ int f146725l1 = 0;

    /* renamed from: A */
    public final g selectFinderVideoBtn;

    /* renamed from: B, reason: from kotlin metadata */
    public final g favFinderVideoRedDot;

    /* renamed from: C, reason: from kotlin metadata */
    public final g selectFinderVideoPanel;
    public int D;
    public int E;
    public int F;
    public final kk3.e G;

    /* renamed from: H, reason: from kotlin metadata */
    public final g centerCloseGroup;
    public final m I;

    /* renamed from: J */
    public int f146726J;
    public ii3.e K;
    public boolean L;
    public boolean M;
    public final LinkedList N;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean muteOriginDefault;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean muteOrigin;

    /* renamed from: R, reason: from kotlin metadata */
    public boolean withMusic;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;

    /* renamed from: W */
    public a callback;

    /* renamed from: m */
    public final View f146727m;

    /* renamed from: n */
    public final RecyclerView f146728n;

    /* renamed from: o */
    public final ImageView f146729o;

    /* renamed from: p */
    public final ImageView f146730p;

    /* renamed from: p0 */
    public l f146731p0;

    /* renamed from: q */
    public final ImageView f146732q;

    /* renamed from: r */
    public final View f146733r;

    /* renamed from: s */
    public final View f146734s;

    /* renamed from: t */
    public final View f146735t;

    /* renamed from: u, reason: from kotlin metadata */
    public final g muteMusicText;

    /* renamed from: v */
    public final g muteOriginText;

    /* renamed from: w, reason: from kotlin metadata */
    public final g lyricsText;

    /* renamed from: x */
    public final View f146739x;

    /* renamed from: x0 */
    public c65.c f146740x0;

    /* renamed from: y */
    public final EditorAudioSearchView f146741y;

    /* renamed from: y0 */
    public boolean f146742y0;

    /* renamed from: z */
    public final ViewGroup f146743z;

    public interface a {
        void a();

        default void b(AudioCacheInfo info) {
            o.g(info, "info");
        }

        void c(AudioCacheInfo audioCacheInfo);

        void d(boolean z16, List list);

        void e();

        default void f(String searchWord) {
            o.g(searchWord, "searchWord");
        }

        void g(boolean z16);

        default void h(ks item, View itemView, boolean z16) {
            o.g(item, "item");
            o.g(itemView, "itemView");
        }

        default void i(AudioCacheInfo audioCacheInfo, String sourceTabType, View view, boolean z16, boolean z17, Bundle bundle) {
            o.g(sourceTabType, "sourceTabType");
        }

        void j(AudioCacheInfo audioCacheInfo);

        default void k(View view, ks ksVar) {
        }

        default void l() {
        }

        default void m(View view) {
        }

        default void n(boolean z16, AudioCacheInfo audioCacheInfo) {
        }

        default void toggleLyrics(boolean z16) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAudioView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.muteMusicText = h.a(new e0(this));
        this.muteOriginText = h.a(new f0(this));
        this.lyricsText = h.a(new d0(this));
        this.selectFinderVideoBtn = h.a(new h0(this));
        this.favFinderVideoRedDot = h.a(new b0(this));
        this.selectFinderVideoPanel = h.a(new i0(this));
        Object obj = j.f369215a;
        this.D = f.a(context, R.color.a9z);
        this.E = R.raw.popvideo_post_selected_origin;
        this.G = new kk3.e();
        this.centerCloseGroup = h.a(new a0(this));
        this.N = new LinkedList();
        this.U = true;
        this.V = true;
        this.f146740x0 = new c65.c();
        g0 g0Var = new g0(this);
        View.inflate(context, R.layout.cw6, this);
        View viewFindViewById = findViewById(R.id.nk1);
        o.f(viewFindViewById, "findViewById(...)");
        this.f146727m = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.nnm);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f146739x = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.nm5);
        o.f(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        this.f146728n = recyclerView;
        View viewFindViewById4 = findViewById(R.id.nmg);
        o.f(viewFindViewById4, "findViewById(...)");
        EditorAudioSearchView editorAudioSearchView = (EditorAudioSearchView) viewFindViewById4;
        this.f146741y = editorAudioSearchView;
        View viewFindViewById5 = findViewById(R.id.nok);
        o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = findViewById(R.id.nmu);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f146743z = (ViewGroup) viewFindViewById6;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        m mVar = new m();
        this.I = mVar;
        i iVar = new i();
        iVar.f264329n = g0Var;
        iVar.b(recyclerView);
        recyclerView.setAdapter(mVar);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, context.getResources().getDrawable(R.raw.icons_filled_search));
        stateListDrawable.addState(new int[0], gk.e(context, R.raw.icons_filled_search, is4.a.d(context, R.color.a9z)));
        ((ImageView) viewFindViewById5).setImageDrawable(stateListDrawable);
        mVar.f211966o = new v(this);
        View viewFindViewById7 = findViewById(R.id.nm3);
        o.f(viewFindViewById7, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById7;
        this.f146729o = imageView;
        View viewFindViewById8 = findViewById(R.id.nm2);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f146733r = viewFindViewById8;
        Boolean bool = Boolean.TRUE;
        viewFindViewById8.setTag(R.id.e7_, bool);
        imageView.setImageDrawable(gk.e(context, this.E, this.F));
        j(viewFindViewById8, R.id.nk, R.string.gf);
        viewFindViewById8.setOnClickListener(new com.tencent.mm.plugin.recordvideo.ui.editor.a(this, context));
        View viewFindViewById9 = findViewById(R.id.nlx);
        o.f(viewFindViewById9, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById9;
        this.f146732q = imageView2;
        View viewFindViewById10 = findViewById(R.id.nlw);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f146735t = viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.nm0);
        o.f(viewFindViewById11, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById11;
        this.f146730p = imageView3;
        View viewFindViewById12 = findViewById(R.id.nlz);
        o.f(viewFindViewById12, "findViewById(...)");
        this.f146734s = viewFindViewById12;
        viewFindViewById12.setTag(R.id.e7_, bool);
        imageView3.setImageDrawable(gk.e(context, this.E, this.F));
        j(viewFindViewById12, R.id.nj, R.string.gf);
        viewFindViewById12.setOnClickListener(new w(this));
        viewFindViewById10.setTag(R.id.e7_, Boolean.FALSE);
        imageView2.setImageDrawable(gk.e(context, R.raw.ui_rescoures_checkbox_unselected, -1));
        j(viewFindViewById10, R.id.ni, R.string.ge);
        viewFindViewById10.setOnClickListener(new x(this));
        getCenterCloseGroup().setOnClickListener(new y(this));
        setOnClickListener(new z(this));
        viewFindViewById2.setOnClickListener(new b(this));
        viewFindViewById.setTranslationY(getResources().getDimension(R.dimen.abf));
        editorAudioSearchView.setCallback(new d(this));
        getSelectFinderVideoBtn().setOnClickListener(new c(this));
        getSelectFinderVideoPanel().setCallback(new e(this));
    }

    public static final void f(EditorAudioView editorAudioView, boolean z16) {
        if (!z16) {
            editorAudioView.getSelectFinderVideoPanel().setShow(false);
        } else {
            editorAudioView.V = false;
            editorAudioView.getSelectFinderVideoPanel().setShow(true);
        }
    }

    private final View getCenterCloseGroup() {
        return (View) ((n) this.centerCloseGroup).getValue();
    }

    public final ImageView getFavFinderVideoRedDot() {
        return (ImageView) ((n) this.favFinderVideoRedDot).getValue();
    }

    private final List<i34> getLyricsItemInfos() {
        ArrayList<ii3.h> arrayList;
        AudioCacheInfo audioCacheInfoV = this.I.v(this.f146726J);
        ArrayList arrayList2 = new ArrayList();
        if (audioCacheInfoV != null && (arrayList = audioCacheInfoV.f146498g) != null) {
            for (ii3.h hVar : arrayList) {
                i34 i34Var = new i34();
                i34Var.f401311d = hVar.f270351a;
                i34Var.f401312e = hVar.f270352b;
                arrayList2.add(i34Var);
            }
        }
        return arrayList2;
    }

    private final TextView getLyricsText() {
        return (TextView) ((n) this.lyricsText).getValue();
    }

    private final TextView getMuteMusicText() {
        return (TextView) ((n) this.muteMusicText).getValue();
    }

    private final TextView getMuteOriginText() {
        return (TextView) ((n) this.muteOriginText).getValue();
    }

    private final View getSelectFinderVideoBtn() {
        return (View) ((n) this.selectFinderVideoBtn).getValue();
    }

    private final EditorAudioSelectFinderVideoView getSelectFinderVideoPanel() {
        return (EditorAudioSelectFinderVideoView) ((n) this.selectFinderVideoPanel).getValue();
    }

    public static /* synthetic */ void i(EditorAudioView editorAudioView, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        editorAudioView.g(i16, z16);
    }

    public final void setShowAudioPanel(boolean z16) {
        View view = this.f146727m;
        if (!z16) {
            view.animate().cancel();
            view.animate().translationY(view.getHeight()).withEndAction(new l0(this)).start();
            return;
        }
        View view2 = this.f146727m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "setShowAudioPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "setShowAudioPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.animate().cancel();
        view.animate().translationY(0.0f).start();
    }

    @Override // com.tencent.mm.ui.widget.InsectRelativeLayout
    public boolean a(int i16) {
        View view = this.f146727m;
        if (view.getPaddingBottom() == i16) {
            return true;
        }
        view.post(new c0(view, i16));
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void addAudioListForAudioCache(int i16, List audioList) {
        o.g(audioList, "audioList");
        this.I.y(audioList);
        if (audioList.size() > i16) {
            RecyclerView recyclerView = this.f146728n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "addAudioListForAudioCache", "(ILjava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "addAudioListForAudioCache", "(ILjava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
            g(i16, false);
        }
        this.L = true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void back() {
        boolean z16;
        a callback;
        EditorAudioSearchView editorAudioSearchView = this.f146741y;
        boolean z17 = true;
        if (editorAudioSearchView.getVisibility() == 0) {
            EditText editText = editorAudioSearchView.f146712n;
            if (x8.J0(editText != null ? editText.getText() : null)) {
                editorAudioSearchView.b();
            } else {
                editorAudioSearchView.f();
                u uVar = ii3.v.f270414h;
                ii3.v.f270416j.f58632e = 1L;
                uVar.a();
                editorAudioSearchView.g();
                hj3.i iVar = editorAudioSearchView.callback;
                if (iVar != null && (callback = ((d) iVar).f146878a.getCallback()) != null) {
                    callback.a();
                }
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        EditorAudioSelectFinderVideoView selectFinderVideoPanel = getSelectFinderVideoPanel();
        if (selectFinderVideoPanel.getVisibility() == 0) {
            q qVar = selectFinderVideoPanel.callback;
            if (qVar != null) {
                ((e) qVar).a();
            }
        } else {
            z17 = false;
        }
        if (z17) {
            return;
        }
        setShow(false);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void destroy() {
        m2.j("MicroMsg.EditorAudioView", "destroy", null);
        this.T = true;
        this.f146740x0.dead();
        this.f146741y.g();
        getSelectFinderVideoPanel().e();
        ii3.e eVar = this.K;
        if (eVar != null) {
            eVar.c();
        }
        ii3.e eVar2 = this.K;
        if (eVar2 == null) {
            return;
        }
        eVar2.f270339w = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void enableSelectFinderVideo(boolean z16) {
        this.G.f290923b = z16;
        View selectFinderVideoBtn = getSelectFinderVideoBtn();
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(selectFinderVideoBtn, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "enableSelectFinderVideo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        selectFinderVideoBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(selectFinderVideoBtn, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "enableSelectFinderVideo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getFavFinderVideoRedDot().setVisibility(getShouldShowSelectFinderVideoRedDot() ? 0 : 8);
    }

    public final void g(int i16, boolean z16) {
        m mVar = this.I;
        if (z16 || mVar.f211959e != i16) {
            this.f146726J = i16;
            AudioCacheInfo audioCacheInfoV = mVar.v(i16);
            if (audioCacheInfoV != null && audioCacheInfoV.f146503o == 4) {
                return;
            }
            if (audioCacheInfoV != null && audioCacheInfoV.f146503o == 2) {
                mVar.x(null);
                a callback = getCallback();
                if (callback != null) {
                    callback.j(audioCacheInfoV);
                }
                k(true);
                setShowAudioPanel(false);
                return;
            }
            mVar.x(Integer.valueOf(i16));
            a callback2 = getCallback();
            if (callback2 != null) {
                callback2.j(audioCacheInfoV);
            }
            m(true);
            boolean z17 = audioCacheInfoV != null && audioCacheInfoV.f146506r;
            if (this.M) {
                View view = this.f146735t;
                int i17 = z17 ? 0 : 4;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "selectItem", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "selectItem", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (this.S) {
                List<i34> lyricsItemInfos = getLyricsItemInfos();
                a callback3 = getCallback();
                if (callback3 != null) {
                    callback3.d(z17, lyricsItemInfos);
                }
            }
        }
    }

    public final ArrayList<AudioCacheInfo> getAllAudioCacheInfo() {
        return this.I.f211958d;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public a getCallback() {
        return this.callback;
    }

    public final long getMusicRequestId() {
        ii3.e eVar = this.K;
        if (eVar != null) {
            return eVar.f270324h;
        }
        return -1L;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean getMuteOrigin() {
        return this.muteOrigin;
    }

    public final boolean getMuteOriginDefault() {
        return this.muteOriginDefault;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean getShouldShowSelectFinderVideoRedDot() {
        kk3.e eVar = this.G;
        eVar.getClass();
        ((u12.h) ((m00.g0) n0.c(m00.g0.class))).getClass();
        k12.b bVar = k12.b.f285577e;
        int integer = bVar.u1().e().getInteger(6);
        int integer2 = bVar.u1().e().getInteger(7);
        Integer numValueOf = Integer.valueOf(integer);
        Integer numValueOf2 = Integer.valueOf(integer2);
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        if (!eVar.f290923b) {
            return false;
        }
        g gVar = eVar.f290922a;
        if (((r4) ((n) gVar).getValue()).i("enter_select_finder_video_panel", false) || ((r4) ((n) gVar).getValue()).n("enter_editor_audio_panel_count", 0) >= 3) {
            return false;
        }
        return iIntValue > 0 || iIntValue2 > 0;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean getWithMusic() {
        return this.withMusic;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    /* renamed from: isClickFinderAudioWhenShowRedDot, reason: from getter */
    public boolean getF146742y0() {
        return this.f146742y0;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean isShow() {
        if (getVisibility() == 0) {
            return true;
        }
        if (this.f146741y.getVisibility() == 0) {
            return true;
        }
        return getSelectFinderVideoPanel().getVisibility() == 0;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean isShowFinderRedDot() {
        return getFavFinderVideoRedDot().getVisibility() == 0;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean isShowFinderSelectPanel() {
        return getSelectFinderVideoPanel().getVisibility() == 0;
    }

    public final void j(View view, int i16, int i17) {
        o.g(view, "view");
        view.setTag(i16, is4.a.r(getContext(), i17));
    }

    public final void k(boolean z16) {
        EditorAudioSearchView editorAudioSearchView = this.f146741y;
        if (!z16) {
            editorAudioSearchView.setShow(false);
        } else {
            this.V = false;
            editorAudioSearchView.setShow(true);
        }
    }

    public final void l() throws Resources.NotFoundException {
        m(!getWithMusic());
        boolean withMusic = getWithMusic();
        EditorAudioSearchView editorAudioSearchView = this.f146741y;
        if (withMusic) {
            int i16 = this.f146726J;
            if (i16 != -1) {
                g(i16, false);
            } else {
                editorAudioSearchView.h(editorAudioSearchView.f146722x);
            }
        } else {
            a callback = getCallback();
            if (callback != null) {
                callback.j(null);
            }
            this.I.x(null);
            editorAudioSearchView.setSelection(null);
            u uVar = ii3.v.f270414h;
            ii3.v vVar = ii3.v.f270415i;
            if (vVar != null) {
                vVar.b();
            }
            this.S = false;
            this.f146732q.setImageDrawable(gk.e(getContext(), R.raw.ui_rescoures_checkbox_unselected, -1));
            j(this.f146735t, R.id.ni, R.string.ge);
        }
        this.f146734s.setTag(R.id.e7_, Boolean.valueOf(getWithMusic()));
    }

    public final void m(boolean z16) {
        View view = this.f146734s;
        ImageView imageView = this.f146730p;
        if (z16) {
            imageView.setImageDrawable(gk.e(getContext(), this.E, this.F));
            j(view, R.id.nj, R.string.gf);
        } else {
            imageView.setImageDrawable(gk.e(getContext(), R.raw.ui_rescoures_checkbox_unselected, -1));
            j(view, R.id.nj, R.string.ge);
        }
        setWithMusic(z16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean onBackPress() {
        if (!isShow()) {
            return false;
        }
        back();
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void reset() throws Resources.NotFoundException {
        m2.j("MicroMsg.EditorAudioView", "reset", null);
        this.f146740x0.dead();
        this.f146740x0 = new c65.c();
        setMuteOrigin(this.muteOriginDefault);
        boolean muteOrigin = getMuteOrigin();
        View view = this.f146733r;
        ImageView imageView = this.f146729o;
        if (muteOrigin) {
            imageView.setImageDrawable(gk.e(getContext(), R.raw.ui_rescoures_checkbox_unselected, -1));
            j(view, R.id.nk, R.string.ge);
        } else {
            imageView.setImageDrawable(gk.e(getContext(), this.E, this.F));
            j(view, R.id.nk, R.string.gf);
        }
        setWithMusic(false);
        this.S = false;
        this.f146730p.setImageDrawable(gk.e(getContext(), this.E, this.F));
        j(this.f146734s, R.id.nj, R.string.gf);
        this.f146732q.setImageDrawable(gk.e(getContext(), R.raw.ui_rescoures_checkbox_unselected, -1));
        j(this.f146735t, R.id.ni, R.string.ge);
        View view2 = this.f146733r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f146734s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.M) {
            View view4 = this.f146735t;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = this.f146735t;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f146741y.g();
        ii3.e eVar = this.K;
        if (eVar != null) {
            eVar.c();
        }
        this.L = false;
        this.N.clear();
        this.V = true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void resetStyle(Integer num, Integer num2, String str, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, boolean z16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        View centerCloseGroup = getCenterCloseGroup();
        int i16 = z16 ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(centerCloseGroup, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "resetStyle", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        centerCloseGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(centerCloseGroup, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "resetStyle", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (num4 != null && num4.intValue() != 0) {
            Context context = getContext();
            int iIntValue = num4.intValue();
            Object obj = j.f369215a;
            this.D = f.a(context, iIntValue);
            getMuteMusicText().setTextColor(this.D);
            getMuteOriginText().setTextColor(this.D);
            getLyricsText().setTextColor(this.D);
        }
        if (num6 != null && num6.intValue() != 0) {
            Context context2 = getContext();
            int iIntValue2 = num6.intValue();
            Object obj2 = j.f369215a;
            this.F = f.a(context2, iIntValue2);
        }
        if (num5 != null && num5.intValue() != 0) {
            this.E = num5.intValue();
        }
        this.I.w(num7, num8, num9, num10, num11);
        if (num12 != null && num12.intValue() != 0) {
            this.f146739x.setBackground(is4.a.i(getContext(), num12.intValue()));
        }
        if (!getMuteOrigin()) {
            this.f146729o.setImageDrawable(gk.e(getContext(), this.E, this.F));
            j(this.f146733r, R.id.nk, R.string.gf);
        }
        if (getWithMusic()) {
            this.f146730p.setImageDrawable(gk.e(getContext(), this.E, this.F));
            j(this.f146734s, R.id.nj, R.string.gf);
        }
        if (this.S) {
            this.f146732q.setImageDrawable(gk.e(getContext(), this.E, this.F));
            j(this.f146735t, R.id.ni, R.string.gf);
        }
        EditorAudioSearchView editorAudioSearchView = this.f146741y;
        m mVar = editorAudioSearchView.f146719u;
        if (mVar != null) {
            mVar.w(null, num8, null, null, null);
        }
        Button button = editorAudioSearchView.f146713o;
        if (button != null) {
            button.setBackgroundResource(R.drawable.fm);
            if (num2 != null && num2.intValue() != 0) {
                Context context3 = button.getContext();
                int iIntValue3 = num2.intValue();
                Object obj3 = j.f369215a;
                button.setTextColor(f.a(context3, iIntValue3));
            }
            if (str != null) {
                button.setText(str);
            }
        }
        if (editorAudioSearchView.f146712n != null && num3 != null && num3.intValue() != 0) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
                o.f(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                declaredField.set(editorAudioSearchView.f146712n, num3);
            } catch (Exception unused) {
                m2.e(editorAudioSearchView.f146705d, "fail to reset editView cursor style: " + editorAudioSearchView.f146712n + ", " + num3, null);
            }
        }
        getSelectFinderVideoPanel().f(num, num2, str);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setBackground(int i16) {
        this.f146727m.setBackgroundResource(i16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setCallback(a aVar) {
        this.callback = aVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setLocalAudioList(List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
        LinkedList linkedList = this.N;
        linkedList.clear();
        linkedList.addAll(audioList);
    }

    public final void setMusicPlayer(c8.h0 player) {
        o.g(player, "player");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setMuteOrigin(boolean z16) {
        this.muteOrigin = z16;
    }

    public final void setMuteOriginDefault(boolean z16) {
        this.muteOriginDefault = z16;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setOnVisibleChangeCallback(l lVar) {
        this.f146731p0 = lVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setPlayMusicWhenSearchFinish(boolean z16) {
        this.U = z16;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setShow(boolean z16) {
        View view = this.f146727m;
        if (!z16) {
            l lVar = this.f146731p0;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            view.animate().cancel();
            view.animate().translationY(view.getHeight()).withEndAction(new k0(this)).start();
            return;
        }
        kk3.e eVar = this.G;
        if (eVar.f290923b) {
            g gVar = eVar.f290922a;
            ((r4) ((n) gVar).getValue()).x("enter_editor_audio_panel_count", ((r4) ((n) gVar).getValue()).n("enter_editor_audio_panel_count", 0) + 1);
        }
        setVisibility(0);
        l lVar2 = this.f146731p0;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.TRUE);
        }
        view.animate().cancel();
        view.animate().translationY(0.0f).start();
        int i16 = p.f261969a;
        q3 q3VarD = j1.e().d();
        o.f(q3VarD, "getWorkerHandler(...)");
        q3VarD.post(new j0(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setWithMusic(boolean z16) {
        this.withMusic = z16;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setup(String videoPath, ArrayList imageList, long j16, long j17, boolean z16, k config, boolean z17) {
        o.g(videoPath, "videoPath");
        o.g(imageList, "imageList");
        o.g(config, "config");
        m2.j("MicroMsg.EditorAudioView", "setup  ".concat(videoPath), null);
        if (z16) {
            config.f221640d = false;
        }
        this.f146741y.setScene(config.f221642f.ordinal());
        this.K = !x8.K0(videoPath) ? new p0(this.f146740x0, videoPath, j16, j17, config.f221642f.ordinal()) : new ii3.e0(this.f146740x0, imageList, config.f221642f.ordinal());
        if (z17) {
            this.K = null;
        }
        ii3.e eVar = this.K;
        if (eVar != null) {
            eVar.f270339w = new hj3.n0(this);
        }
        if (eVar != null) {
            eVar.h();
        }
        ii3.e eVar2 = this.K;
        fi3.b bVar = fi3.b.f229606b;
        if (eVar2 != null) {
            eVar2.f270328l = config.f221637a && ((fi3.a) bVar.a()).f229604h;
        }
        ii3.e eVar3 = this.K;
        if (eVar3 != null) {
            eVar3.b();
        }
        boolean z18 = config.f221638b && ((fi3.a) bVar.a()).f229602f;
        this.M = z18;
        if (z18) {
            View view = this.f146735t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkShowLyrics", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkShowLyrics", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f146735t;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkShowLyrics", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkShowLyrics", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z19 = config.f221639c;
        this.muteOriginDefault = z19;
        setMuteOrigin(z19);
        if (config.f221640d) {
            View view3 = this.f146733r;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkMuteOrigin", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkMuteOrigin", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            boolean muteOrigin = getMuteOrigin();
            View view4 = this.f146733r;
            ImageView imageView = this.f146729o;
            if (muteOrigin) {
                imageView.setImageDrawable(gk.e(getContext(), R.raw.ui_rescoures_checkbox_unselected, -1));
                j(view4, R.id.nk, R.string.ge);
            } else {
                imageView.setImageDrawable(gk.e(getContext(), this.E, this.F));
                j(view4, R.id.nk, R.string.gf);
            }
        } else {
            View view5 = this.f146733r;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkMuteOrigin", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView", "checkMuteOrigin", "(Lcom/tencent/mm/plugin/recordvideo/config/EditorConfig;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!this.L) {
            m mVar = this.I;
            mVar.x(-1);
            LinkedList linkedList = this.N;
            linkedList.size();
            if (linkedList.isEmpty()) {
                m(false);
                AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
                audioCacheInfo.f146503o = 4;
                List listC = ph5.b0.c(audioCacheInfo);
                mVar.x(-1);
                mVar.y(listC);
            } else {
                m(true);
                mVar.y(linkedList);
                mVar.x(0);
                a callback = getCallback();
                if (callback != null) {
                    callback.j((AudioCacheInfo) linkedList.getFirst());
                }
            }
        }
        ViewGroup viewGroup = this.f146743z;
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childCount != 0 && childAt.getVisibility() == 0 && (childAt instanceof LinearLayout)) {
                ((LinearLayout) childAt).setGravity(8388613);
                return;
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void toggleLyrics(boolean z16) {
        this.S = z16;
        List<i34> lyricsItemInfos = getLyricsItemInfos();
        ImageView imageView = this.f146732q;
        View view = this.f146735t;
        if (z16) {
            imageView.setImageDrawable(gk.e(getContext(), this.E, this.F));
            j(view, R.id.ni, R.string.gf);
            a callback = getCallback();
            if (callback != null) {
                callback.d(true, lyricsItemInfos);
            }
            m(true);
            i(this, this.f146726J, false, 2, null);
        } else {
            imageView.setImageDrawable(gk.e(getContext(), R.raw.ui_rescoures_checkbox_unselected, -1));
            j(view, R.id.ni, R.string.ge);
            a callback2 = getCallback();
            if (callback2 != null) {
                callback2.d(false, lyricsItemInfos);
            }
        }
        view.setTag(R.id.e7_, Boolean.valueOf(z16));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorAudioView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
