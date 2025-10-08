package com.tencent.mm.plugin.vlog.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Size;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import cj3.o;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditResultStruct;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.model.b0;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.u0;
import com.tencent.mm.plugin.vlog.model.v0;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropLayout;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropOperationLayout;
import com.tencent.mm.plugin.vlog.ui.widget.PagInputView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.ok;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.wcdb.core.Database;
import dq.c0;
import fn0.b;
import gi3.e;
import hi3.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import je0.c;
import ki3.i;
import ki3.m;
import ki3.q;
import ki3.t;
import kj3.a0;
import kk3.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.h2;
import lb4.d;
import lt2.f;
import m51.u;
import org.json.JSONException;
import qb4.d1;
import qb4.f1;
import qb4.h1;
import qb4.j1;
import qb4.k;
import qb4.k1;
import qb4.l;
import qb4.n0;
import qb4.o0;
import qb4.p0;
import qb4.q0;
import qb4.w0;
import tb4.a3;
import tb4.a4;
import tb4.c4;
import tb4.e1;
import tb4.f4;
import tb4.g2;
import tb4.g3;
import tb4.i3;
import tb4.k0;
import tb4.l2;
import tb4.n;
import tb4.n1;
import tb4.p1;
import tb4.p3;
import tb4.p4;
import tb4.q2;
import tb4.q4;
import tb4.s1;
import tb4.x;
import tb4.y2;
import ub4.r;
import uh3.y;
import ui3.z;
import wb4.j;
import xb4.s;
import yi3.g;
import yi3.h;
import zb4.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016R\"\u0010\u0012\u001a\u00020\u000b8\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "Ltb4/z;", "Lkb4/b;", "template", "Loh5/f0;", "setupTemplateVideoPlugins", "", "selectFirst", "setupImageEditPlugins", "Ltb4/k0;", "J", "Ltb4/k0;", "getMultiPreviewPlugin", "()Ltb4/k0;", "setMultiPreviewPlugin", "(Ltb4/k0;)V", "multiPreviewPlugin", "Lcj3/o;", "y1", "Lcj3/o;", "getCurrentStyle", "()Lcj3/o;", "setCurrentStyle", "(Lcj3/o;)V", "currentStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class MultiVideoPluginLayout extends BasePluginLayout implements z, tb4.z {
    public static final /* synthetic */ int F1 = 0;
    public final p3 A;
    public boolean A1;
    public final j B;
    public l B1;
    public String C;
    public final int C1;
    public boolean D;
    public boolean D1;
    public RecordConfigProvider E;
    public long E1;
    public b F;
    public final u0 G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public k0 multiPreviewPlugin;
    public final x K;
    public final s1 L;
    public final f4 M;
    public final p4 N;
    public final n P;
    public final s Q;
    public final g0 R;
    public final e1 S;
    public final n1 T;
    public final p1 U;
    public final a4 V;
    public final a W;

    /* renamed from: h, reason: collision with root package name */
    public final View f165800h;

    /* renamed from: i, reason: collision with root package name */
    public y f165801i;

    /* renamed from: l1, reason: collision with root package name */
    public final y2 f165802l1;

    /* renamed from: m, reason: collision with root package name */
    public long f165803m;

    /* renamed from: n, reason: collision with root package name */
    public int f165804n;

    /* renamed from: o, reason: collision with root package name */
    public int f165805o;

    /* renamed from: p, reason: collision with root package name */
    public int f165806p;

    /* renamed from: p0, reason: collision with root package name */
    public final a3 f165807p0;

    /* renamed from: p1, reason: collision with root package name */
    public final q4 f165808p1;

    /* renamed from: q, reason: collision with root package name */
    public String f165809q;

    /* renamed from: q1, reason: collision with root package name */
    public final q2 f165810q1;

    /* renamed from: r, reason: collision with root package name */
    public final yb4.j f165811r;

    /* renamed from: r1, reason: collision with root package name */
    public final View f165812r1;

    /* renamed from: s, reason: collision with root package name */
    public final l2 f165813s;

    /* renamed from: s1, reason: collision with root package name */
    public final View f165814s1;

    /* renamed from: t, reason: collision with root package name */
    public final i f165815t;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f165816t1;

    /* renamed from: u, reason: collision with root package name */
    public final m f165817u;

    /* renamed from: u1, reason: collision with root package name */
    public boolean f165818u1;

    /* renamed from: v, reason: collision with root package name */
    public final k f165819v;

    /* renamed from: v1, reason: collision with root package name */
    public String f165820v1;

    /* renamed from: w, reason: collision with root package name */
    public final c4 f165821w;

    /* renamed from: w1, reason: collision with root package name */
    public String f165822w1;

    /* renamed from: x, reason: collision with root package name */
    public final ki3.s f165823x;

    /* renamed from: x0, reason: collision with root package name */
    public final i3 f165824x0;

    /* renamed from: x1, reason: collision with root package name */
    public final ArrayList f165825x1;

    /* renamed from: y, reason: collision with root package name */
    public final q f165826y;

    /* renamed from: y0, reason: collision with root package name */
    public final g3 f165827y0;

    /* renamed from: y1, reason: collision with root package name and from kotlin metadata */
    public o currentStyle;

    /* renamed from: z, reason: collision with root package name */
    public final r f165829z;

    /* renamed from: z1, reason: collision with root package name */
    public final g f165830z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f165803m = 60000L;
        this.f165804n = 1080;
        this.f165805o = 1080;
        this.f165806p = 90;
        this.f165809q = "";
        this.C = "";
        this.D = true;
        u0 u0Var = new u0();
        this.G = u0Var;
        g0 g0Var = new g0();
        this.R = g0Var;
        this.f165820v1 = "";
        this.f165822w1 = "";
        this.f165825x1 = new ArrayList();
        this.currentStyle = o.f24218e;
        this.f165830z1 = new g();
        this.B1 = l.f335334d;
        this.C1 = Color.parseColor("#232323");
        Activity activity = (Activity) context;
        if (((ViewGroup) activity.findViewById(R.id.lpx)).getChildCount() == 0) {
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).setAlpha(0.0f);
        }
        zi3.q qVar = zi3.q.f445096c;
        qVar.a();
        qVar.j();
        m2.j("MicroMsg.MultiVideoPluginLayout", "init MultiVideoPluginLayout", null);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c2x, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f165800h = viewInflate;
        View viewFindViewById = findViewById(R.id.jvq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f165812r1 = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        activity.getWindow().setSoftInputMode(48);
        kb4.g.f288272a.c(null);
        View viewFindViewById2 = findViewById(R.id.jup);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = findViewById(R.id.cmy);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        setMultiPreviewPlugin(new k0((MultiEditCropLayout) viewFindViewById2, (MultiEditCropOperationLayout) viewFindViewById3, this));
        getMultiPreviewPlugin().f363161v = u0Var;
        View viewFindViewById4 = findViewById(R.id.d7f);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        i iVar = new i(this, (ImageView) viewFindViewById4, this);
        this.f165815t = iVar;
        v0.c();
        n0 n0Var = new n0(this);
        SparseArray sparseArray = c0.f215315a;
        d dVar = new d(n0Var);
        SparseArray sparseArray2 = c0.f215315a;
        int i16 = lb4.a.f297388a;
        sparseArray2.put(108, dVar);
        c0.f215316b.put("pag_panel", new lb4.b());
        View viewFindViewById5 = findViewById(R.id.oyw);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        yb4.j jVar = new yb4.j((TimeEditorItemContainer) viewFindViewById5, this);
        this.f165811r = jVar;
        getMultiPreviewPlugin().L(jVar.f433642f);
        View viewFindViewById6 = findViewById(R.id.kv5);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        l2 l2Var = new l2((FrameLayout) viewFindViewById6, this);
        this.f165813s = l2Var;
        View viewFindViewById7 = findViewById(R.id.bet);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        t tVar = new t((EditorInputView) viewFindViewById7, this);
        EditorInputView editorInputView = tVar.f290267f;
        editorInputView.setEnableClickOutsideConfirm(false);
        m mVar = new m(this, this, editorInputView);
        this.f165817u = mVar;
        k kVar = new k(this, this, false);
        this.f165819v = kVar;
        kVar.A().setBackground(R.drawable.b8v);
        getMultiPreviewPlugin().L(kVar);
        c4 c4Var = new c4(this, this);
        this.f165821w = c4Var;
        View viewFindViewById8 = findViewById(R.id.d8n);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        ki3.s sVar = new ki3.s(viewFindViewById8, this);
        this.f165823x = sVar;
        View viewFindViewById9 = findViewById(R.id.d7v);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        q qVar2 = new q((ImageView) viewFindViewById9, this);
        this.f165826y = qVar2;
        View viewFindViewById10 = findViewById(R.id.f41535gc0);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        x xVar = new x((RecyclerView) viewFindViewById10, this);
        this.K = xVar;
        int iH = is4.a.h(context, R.dimen.f36470br);
        RecyclerView recyclerView = xVar.f363344f;
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = iH;
        recyclerView.setLayoutParams(layoutParams2);
        xVar.f363348m = new o0(this);
        s1 s1Var = new s1(this, this);
        this.L = s1Var;
        View viewFindViewById11 = findViewById(R.id.d7d);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        View viewFindViewById12 = findViewById(R.id.d7u);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        View viewFindViewById13 = findViewById(R.id.d7t);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        r rVar = new r((ViewGroup) viewFindViewById11, (EditorPanelHolder) viewFindViewById12, (EditorPanelHolder) viewFindViewById13, this);
        this.f165829z = rVar;
        getMultiPreviewPlugin().L(rVar);
        View viewFindViewById14 = findViewById(R.id.l4s);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        p3 p3Var = new p3((ImageView) viewFindViewById14, this);
        this.A = p3Var;
        View viewFindViewById15 = findViewById(R.id.f40779d95);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        j jVar2 = new j((ViewGroup) viewFindViewById15, this);
        this.B = jVar2;
        getMultiPreviewPlugin().L(jVar2);
        float f16 = 2;
        float f17 = ((getMultiPreviewPlugin().f363154o.top + getMultiPreviewPlugin().f363154o.bottom) / f16) - (ok.d(context).y / 2);
        m2.j("MicroMsg.ThumbLoadingPlugin", "setTranslateY " + f17, null);
        p3Var.f363257f.setTranslationY(f17);
        f4 f4Var = new f4(this, this);
        this.M = f4Var;
        n nVar = new n(this, this);
        this.P = nVar;
        View viewFindViewById16 = findViewById(R.id.f40776d91);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        p4 p4Var = new p4((EditorPanelHolder) viewFindViewById16, this);
        this.N = p4Var;
        View viewFindViewById17 = findViewById(R.id.f40775d90);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        s sVar2 = new s((EditorPanelHolder) viewFindViewById17, this);
        this.Q = sVar2;
        EditorPanelHolder editorPanelHolder = new EditorPanelHolder(context);
        addView(editorPanelHolder, -1, -1);
        editorPanelHolder.setVisibility(8);
        a4 a4Var = new a4(editorPanelHolder, this);
        this.V = a4Var;
        e1 e1Var = new e1(this, this);
        this.S = e1Var;
        n1 n1Var = new n1(this, this, u0Var, getMultiPreviewPlugin());
        this.T = n1Var;
        this.U = new p1(this, this);
        this.W = new a(this, this, true);
        a3 a3Var = new a3(this, this);
        this.f165807p0 = a3Var;
        q2 q2Var = new q2(this, this);
        this.f165810q1 = q2Var;
        q2Var.z(jVar);
        q2Var.z(nVar);
        i3 i3Var = new i3(this, this);
        this.f165824x0 = i3Var;
        g3 g3Var = new g3(this, this);
        this.f165827y0 = g3Var;
        y2 y2Var = new y2(this, this);
        this.f165802l1 = y2Var;
        q4 q4Var = new q4(this, this);
        this.f165808p1 = q4Var;
        getMultiPreviewPlugin().L(nVar);
        getMultiPreviewPlugin().L(p4Var);
        getMultiPreviewPlugin().L(sVar2);
        getMultiPreviewPlugin().f363149g.setOutsideTouckListener(new p0(this));
        View viewFindViewById18 = findViewById(R.id.jvr);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.f165814s1 = viewFindViewById18;
        getPluginList().add(nVar);
        getPluginList().add(p4Var);
        getPluginList().add(sVar2);
        getPluginList().add(iVar);
        getPluginList().add(jVar);
        getPluginList().add(l2Var);
        getPluginList().add(mVar);
        getPluginList().add(kVar);
        getPluginList().add(c4Var);
        getPluginList().add(sVar);
        getPluginList().add(qVar2);
        getPluginList().add(rVar);
        getPluginList().add(f4Var);
        getPluginList().add(getMultiPreviewPlugin());
        getPluginList().add(xVar);
        getPluginList().add(g0Var);
        getPluginList().add(p3Var);
        getPluginList().add(e1Var);
        getPluginList().add(n1Var);
        getPluginList().add(a4Var);
        getPluginList().add(s1Var);
        getPluginList().add(a3Var);
        getPluginList().add(jVar2);
        getPluginList().add(i3Var);
        getPluginList().add(g3Var);
        getPluginList().add(y2Var);
        getPluginList().add(q4Var);
        getPluginList().add(q2Var);
        int i17 = p.f261970b;
        int i18 = p.f261969a;
        float f18 = i17;
        float f19 = i18;
        float f26 = f18 / f19;
        float f27 = f18 / 2.18f;
        float f28 = (f19 - f27) / f16;
        float f29 = (f18 - f18) / f16;
        m2.j("MicroMsg.MultiVideoPluginLayout", "initSafeArea, displaySize:[" + i18 + ", " + i17 + "], scale:" + f26 + ", safeAreaWidth:" + f27 + ", safeAreaFrameWidth:" + f28 + ", safeAreaHeight:" + f18 + ", safeAreaFrameHeight:" + f29, null);
        if (f26 <= 1.78f) {
            tVar.A(f27, f28);
            jVar.K(f27, f28);
        } else if (f26 >= 2.18f) {
            tVar.z(f27, f28);
            jVar.J(f18, f29);
        } else {
            tVar.A(f27, f28);
            tVar.z(f27, f28);
            jVar.K(f27, f28);
            jVar.J(f18, f29);
        }
    }

    public static void G(MultiVideoPluginLayout multiVideoPluginLayout, boolean z16, boolean z17, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeVideo");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            j16 = -1;
        }
        if (!multiVideoPluginLayout.G.f165662h || multiVideoPluginLayout.f165816t1) {
            if (z16) {
                multiVideoPluginLayout.C(true, z17, j16);
            } else {
                if (j16 != -1) {
                    multiVideoPluginLayout.getMultiPreviewPlugin().M(j16);
                }
                k0 multiPreviewPlugin = multiVideoPluginLayout.getMultiPreviewPlugin();
                VideoCompositionPlayView videoCompositionPlayView = multiPreviewPlugin.f363152m;
                if (videoCompositionPlayView != null) {
                    videoCompositionPlayView.i();
                }
                com.tencent.mm.plugin.vlog.model.c0 c0Var = multiPreviewPlugin.I;
                c0Var.f165502b = 0L;
                c0Var.f165501a = 0;
                multiPreviewPlugin.f363147J = 0L;
                tb4.c0 c0Var2 = multiVideoPluginLayout.getMultiPreviewPlugin().D;
                if (c0Var2 != null) {
                    c0Var2.resume();
                }
            }
        }
        multiVideoPluginLayout.f165810q1.B();
    }

    private final void setupTemplateVideoPlugins(kb4.b bVar) {
        m2.j("MicroMsg.MultiVideoPluginLayout", "setupTemplateVideoPlugins, template:" + bVar, null);
        this.f165802l1.setVisibility(4);
        this.f165827y0.setVisibility(0);
        x xVar = this.K;
        xVar.setVisibility(8);
        this.U.setVisibility(8);
        k kVar = this.f165819v;
        kVar.onPause();
        m2.j("MicroMsg.MultiVideoPluginLayout", "showTemplateEditPlugins", null);
        kVar.setVisibility(8);
        this.f165821w.setVisibility(8);
        this.M.setVisibility(8);
        this.S.setVisibility(8);
        this.T.setVisibility(8);
        xVar.setVisibility(8);
        this.L.setVisibility(8);
        this.f165813s.setVisibility(8);
        this.f165829z.setVisibility(8);
        this.f165817u.setVisibility(8);
        this.f165815t.setVisibility(8);
        this.f165808p1.getClass();
        yb4.j jVar = this.f165811r;
        jVar.f433642f.setVisibility(4);
        jVar.O(true);
        boolean z16 = this.f165816t1;
        this.f165816t1 = true;
        setBackgroundColor(this.C1);
        MultiEditCropOperationLayout multiEditCropOperationLayout = getMultiPreviewPlugin().f363149g;
        o oVar = o.f24220g;
        multiEditCropOperationLayout.setStyle(oVar);
        this.currentStyle = oVar;
        VideoCompositionPlayView videoCompositionPlayView = getMultiPreviewPlugin().f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.setVisibility(0);
        }
        this.G.f165669r = this.f165803m;
        RectF rectF = getMultiPreviewPlugin().f363154o;
        rectF.round(xh3.n.f423883d);
        getMultiPreviewPlugin().O(rectF);
        kotlinx.coroutines.l.d(h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new qb4.e1(this, bVar, z16, null), 2, null);
    }

    public final void A() {
        this.f165824x0.setVisibility(4);
        this.f165808p1.getClass();
        View view = this.f165812r1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f165814s1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMultiPreviewPlugin().f363149g.setStyle(o.f24219f);
        this.K.setVisibility(4);
        if (q0.f335354a[this.B1.ordinal()] == 1) {
            this.U.setVisibility(4);
            this.W.getClass();
        }
    }

    public final void B() {
        VideoCompositionPlayView videoCompositionPlayView = getMultiPreviewPlugin().f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.pause();
        }
        this.M.f363105h.recyclerView.e1();
        tb4.c0 c0Var = getMultiPreviewPlugin().D;
        if (c0Var != null) {
            c0Var.pause();
        }
        this.f165810q1.A();
    }

    public final void C(boolean z16, boolean z17, long j16) throws Resources.NotFoundException {
        u0 u0Var = this.G;
        oh5.l lVarF = u0Var.f165671t.f();
        u0Var.c(u0Var.f165671t.m(), this.f165811r.f433642f.getAllTTSData());
        Number number = (Number) lVarF.f319907d;
        if (number.longValue() != -1) {
            Number number2 = (Number) lVarF.f319908e;
            if (number2.longValue() != -1) {
                u0Var.f165671t.s(number.longValue(), Math.min(number2.longValue(), u0Var.f165671t.g()));
            }
        }
        getMultiPreviewPlugin().J(this.f165819v.B(), z16, z17, j16);
        q2 q2Var = this.f165810q1;
        if (z16) {
            q2Var.B();
        } else {
            q2Var.A();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout.D():void");
    }

    public final void E(long j16) {
        m2.j("MicroMsg.MultiVideoPluginLayout", "reportEdit20741Image, isVideoEnhancementEnable:" + this.D1, null);
        long j17 = this.f165818u1 ? 1L : 4L;
        mb4.i iVar = new mb4.i();
        ArrayList arrayListE = this.f165811r.E();
        MultiMediaEditResultStruct multiMediaEditResultStruct = iVar.f303795a;
        multiMediaEditResultStruct.f56416d = multiMediaEditResultStruct.b("EditId", this.f165822w1, true);
        iVar.f303795a.f56426n = w4.d(getContext());
        MultiMediaEditResultStruct multiMediaEditResultStruct2 = iVar.f303795a;
        multiMediaEditResultStruct2.f56430r = 2;
        multiMediaEditResultStruct2.f56419g = this.G.f165658d.size();
        iVar.f303795a.f56423k = j17;
        iVar.c(arrayListE);
        MultiMediaEditResultStruct multiMediaEditResultStruct3 = iVar.f303795a;
        multiMediaEditResultStruct3.f56422j = j16;
        multiMediaEditResultStruct3.f56425m = this.D1 ? 1L : 0L;
        iVar.a();
    }

    public final void F() {
        i1 i1Var = this.G.f165675x;
        if (i1Var != null) {
            f4 f4Var = this.M;
            int i16 = this.U.f363255i;
            l65.j jVar = i1Var.f165556l;
            f4Var.z(i16, jVar.f296189d, jVar.f296190e);
            getMultiPreviewPlugin().N(jVar.f296189d, jVar.f296190e);
            getMultiPreviewPlugin().M(jVar.f296189d);
        }
    }

    public final void H() {
        m2.j("MicroMsg.MultiVideoPluginLayout", "setupNormalVideoPlugins", null);
        u0 u0Var = this.G;
        u0Var.y();
        getMultiPreviewPlugin().O(u0Var.f165667p);
        this.f165802l1.setVisibility(0);
        this.f165827y0.setVisibility(8);
        K();
        yb4.j jVar = this.f165811r;
        jVar.f433642f.setVisibility(0);
        jVar.O(true);
        this.M.f363105h.D = false;
        this.f165816t1 = false;
        u0Var.f165669r = this.f165803m;
        kotlinx.coroutines.l.d(h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new d1(this, null), 2, null);
    }

    public final void I() {
        ArrayList arrayList;
        m2.j("MicroMsg.MultiVideoPluginLayout", "showImageEditPlugins", null);
        this.K.setVisibility(0);
        this.L.setVisibility(0);
        this.f165813s.setVisibility(0);
        b bVar = this.F;
        if (bVar != null && (arrayList = bVar.f231933k) != null) {
            arrayList.add(((GalleryItem$MediaItem) this.f165825x1.get(0)).f130043d);
        }
        this.f165821w.setVisibility(8);
        this.M.setVisibility(8);
        this.S.setVisibility(8);
        this.T.setVisibility(8);
        this.f165829z.setVisibility(8);
        this.f165817u.setVisibility(0);
        this.f165815t.setVisibility(0);
        this.f165808p1.getClass();
        boolean zB = v0.b();
        k kVar = this.f165819v;
        if (!zB || this.I) {
            kVar.setVisibility(8);
        } else {
            kVar.setVisibility(0);
        }
    }

    public final void J() {
        View view = this.f165814s1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!this.f165816t1) {
            this.f165808p1.getClass();
        }
        u0 u0Var = this.G;
        if (u0Var.f165662h && !this.f165816t1) {
            this.K.setVisibility(0);
        }
        getMultiPreviewPlugin().f363149g.setStyle(this.currentStyle);
        boolean z16 = u0Var.f165662h;
        f4 f4Var = this.M;
        if (!z16) {
            f4Var.setVisibility(0);
        } else if (v0.b() && !this.I) {
            this.f165819v.setVisibility(0);
        }
        if (q0.f335354a[this.B1.ordinal()] == 1) {
            this.U.setVisibility(0);
            f4Var.setVisibility(0);
            return;
        }
        View view2 = this.f165812r1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void K() {
        m2.j("MicroMsg.MultiVideoPluginLayout", "showVideoEditPlugins", null);
        this.f165819v.setVisibility(0);
        this.f165821w.setVisibility(0);
        this.M.setVisibility(0);
        this.S.setVisibility(0);
        this.T.setVisibility(0);
        this.K.setVisibility(8);
        this.L.setVisibility(8);
        this.f165813s.setVisibility(8);
        this.f165829z.setVisibility(0);
        this.f165817u.setVisibility(0);
        this.f165815t.setVisibility(0);
        this.f165808p1.getClass();
    }

    public final void L() throws JSONException {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        b0 b0Var = b0.f165476a;
        m2.j("MicroMsg.FinderVideoShell", "markPressEditFinish", null);
        if (b0.f165484i <= 0) {
            boolean z16 = x8.f182599a;
            b0.f165484i = SystemClock.elapsedRealtime();
        }
        this.A.A(R.string.k8s, false);
        RecordConfigProvider recordConfigProvider = this.E;
        kotlin.jvm.internal.o.d(recordConfigProvider);
        String str = recordConfigProvider.B;
        this.f165830z1.f437075a.f56409t = 2L;
        D();
        pb4.a.a(pb4.a.f326499a, 101, 1, System.currentTimeMillis() - this.E1, 1, null, null, null, 112, null);
        h1 h1Var = new h1(this, str);
        e eVar = e.f247261c;
        eVar.e(0);
        k kVar = this.f165819v;
        AudioCacheInfo audioCacheInfo = kVar.f335321r;
        Bundle bundle6 = eVar.f247263b;
        if (audioCacheInfo != null) {
            if (audioCacheInfo.f146507s) {
                RecordConfigProvider recordConfigProvider2 = this.E;
                bundle6.putString("ORIGIN_MUSIC_ID", (recordConfigProvider2 == null || (bundle5 = recordConfigProvider2.M) == null) ? null : bundle5.getString("KEY_ORIGIN_MUSIC_ID"));
                RecordConfigProvider recordConfigProvider3 = this.E;
                bundle6.putString("ORIGIN_MUSIC_PATH", (recordConfigProvider3 == null || (bundle4 = recordConfigProvider3.M) == null) ? null : bundle4.getString("KEY_ORIGIN_MUSIC_PATH"));
                RecordConfigProvider recordConfigProvider4 = this.E;
                bundle6.putByteArray("ORIGIN_MUSIC_INFO", (recordConfigProvider4 == null || (bundle3 = recordConfigProvider4.M) == null) ? null : bundle3.getByteArray("KEY_ORIGIN_MUSIC_INFO"));
                RecordConfigProvider recordConfigProvider5 = this.E;
                eVar.e((recordConfigProvider5 == null || (bundle2 = recordConfigProvider5.M) == null) ? false : bundle2.getBoolean("KEY_BGM_IF_ORIGIN") ? 1 : 2);
            } else {
                bundle6.putByteArray("MEDIA_EXTRA_MUSIC", audioCacheInfo.f146495d.toByteArray());
                eVar.e(audioCacheInfo.f146504p);
            }
        }
        RecordConfigProvider recordConfigProvider6 = this.E;
        bundle6.putString("ORIGIN_BGM_URL", (recordConfigProvider6 == null || (bundle = recordConfigProvider6.M) == null) ? null : bundle.getString("KEY_ORIGIN_BGM_URL"));
        bundle6.putBoolean("MEDIA_IS_MUTE", kVar.B() || this.H);
        bundle6.putBoolean("MUSIC_IS_MUTE", !kVar.A().getWithMusic());
        u0 u0Var = this.G;
        if (u0Var.f165662h) {
            if (!(this.f165824x0.f363137h.getSelectedTabPosition() == 1)) {
                y10.n0 n0Var = new y10.n0();
                n0Var.a(this.f165809q);
                n0Var.f428719d = this.f165805o;
                n0Var.f428720e = this.f165804n;
                n0Var.f428721f = 100;
                f fVar = new f(n0Var);
                String[] strArr = new String[u0Var.f165658d.size()];
                Boolean bool = Boolean.TRUE;
                h hVar = h.f437076a;
                CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, str, "", 0L, bool, hVar.l());
                eVar.d(true, hVar.l());
                E(1L);
                z(fVar, strArr, captureDataManager$CaptureVideoNormalModel, 0);
                return;
            }
        }
        B();
        AudioCacheInfo audioCacheInfo2 = kVar.f335321r;
        if (audioCacheInfo2 != null) {
            ii3.h1.f270361b.c(audioCacheInfo2, new f1(this, h1Var));
        } else {
            y(null, h1Var);
        }
    }

    public final o getCurrentStyle() {
        return this.currentStyle;
    }

    public final k0 getMultiPreviewPlugin() {
        k0 k0Var = this.multiPreviewPlugin;
        if (k0Var != null) {
            return k0Var;
        }
        kotlin.jvm.internal.o.o("multiPreviewPlugin");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0171  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(uh3.y r8, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout.k(uh3.y, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }

    @Override // ui3.z
    public void l(ui3.y status, Bundle bundle) throws JSONException, Resources.NotFoundException {
        GalleryItem$MediaItem galleryItem$MediaItem;
        int i16;
        mj3.d dVar;
        EmojiInfo emojiInfo;
        p1 p1Var;
        a aVar;
        int i17;
        String string;
        ra5.y yVarH;
        String string2;
        kotlin.jvm.internal.o.g(status, "status");
        ui3.y yVar = ui3.y.f373209d;
        m2.j("MicroMsg.MultiVideoPluginLayout", "statusChange " + status + "  param:" + bundle, null);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 20) {
            if (bundle != null) {
                bundle.getInt("EDIT_FILTER_INDEX_INT", -1);
                bundle.getFloat("EDIT_FILTER_COLOR_WEIGHT_FLOAT", 0.0f);
                bundle.getString("EDIT_FILTER_COLOR_PATH_STRING");
                com.tencent.mm.plugin.vlog.model.h1 h1Var = getMultiPreviewPlugin().f363153n;
                return;
            }
            return;
        }
        if (iOrdinal == 32) {
            onBackPress();
            return;
        }
        m mVar = this.f165817u;
        if (iOrdinal == 45) {
            if (bundle != null) {
                B();
                mVar.z(bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT"), bundle.getInt("PARAM_EDIT_TEXT_COLOR"), bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT"), bundle.getString("PARAM_EDIT_TEXT_FONT"));
                return;
            }
            return;
        }
        u0 u0Var = this.G;
        n nVar = this.P;
        q2 q2Var = this.f165810q1;
        k kVar = this.f165819v;
        if (iOrdinal == 56) {
            A();
            if (u0Var.f165661g.size() == 1) {
                u0Var.e(0);
                p4 p4Var = this.N;
                i1 i1Var = u0Var.f165675x;
                kotlin.jvm.internal.o.d(i1Var);
                p4.A(p4Var, i1Var, false, 0L, 6, null);
            } else {
                u0Var.e(-1);
                com.tencent.mm.plugin.vlog.model.h1 h1Var2 = u0Var.f165671t;
                nVar.A(h1Var2);
                u0Var.a(h1Var2, false);
                nVar.D(u0Var.f165671t, this.f165803m);
            }
            getMultiPreviewPlugin().I(kVar.B());
            q2Var.B();
            return;
        }
        x xVar = this.K;
        if (iOrdinal == 75) {
            A();
            xVar.setVisibility(4);
            return;
        }
        f4 f4Var = this.M;
        if (iOrdinal == 48) {
            A();
            f4Var.setVisibility(4);
            return;
        }
        if (iOrdinal != 49) {
            yb4.j jVar = this.f165811r;
            switch (iOrdinal) {
                case 35:
                case 36:
                case 37:
                    if (status == ui3.y.F) {
                        B();
                    }
                    A();
                    break;
                case 38:
                    if (bundle != null) {
                        getMultiPreviewPlugin().M(bundle.getInt("EDIT_CROP_VIDEO_CURRENT_TIME_INT"));
                        break;
                    }
                    break;
                case 39:
                    this.f165815t.B();
                    break;
                case 40:
                    if (bundle != null) {
                        kj3.a aVar2 = jVar.f433643g;
                        CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                        int i18 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                        int i19 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                        String string3 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                        kotlin.jvm.internal.o.d(string3);
                        a0 a0Var = new a0(charSequence, i18, i19, string3, 0, null, 48, null);
                        a0Var.f290589e = this.D;
                        yb4.j jVar2 = this.f165811r;
                        i1 i1Var2 = u0Var.f165675x;
                        String str = this.C;
                        k0 multiPreviewPlugin = getMultiPreviewPlugin();
                        multiPreviewPlugin.A();
                        VideoCompositionPlayView videoCompositionPlayView = multiPreviewPlugin.f363152m;
                        kotlin.jvm.internal.o.d(videoCompositionPlayView);
                        jVar2.z(a0Var, i1Var2, str, videoCompositionPlayView.getPosition());
                        if (this.D) {
                            if (aVar2 != null) {
                                G(this, false, false, 0L, 7, null);
                                break;
                            } else {
                                jVar.f433643g = a0Var;
                                z.p(jVar.f289929d, ui3.y.f373206a2, null, 2, null);
                                break;
                            }
                        }
                    }
                    break;
                case 41:
                    mVar.f290130h.performClick();
                    break;
                default:
                    switch (iOrdinal) {
                        case 51:
                            B();
                            A();
                            break;
                        case 52:
                            post(new j1(this));
                            J();
                            kj3.a aVar3 = jVar.f433643g;
                            if (aVar3 != null) {
                                jVar.Q(aVar3);
                                break;
                            }
                            break;
                        case 53:
                            if (bundle != null) {
                                Boolean.valueOf(bundle.getBoolean("PARAM_EDIT_ORIGIN_VOICE_MUTE_BOOLEAN")).booleanValue();
                                G(this, true, true, 0L, 4, null);
                                break;
                            }
                            break;
                        default:
                            switch (iOrdinal) {
                                case 60:
                                    B();
                                    break;
                                case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                                    boolean z16 = bundle != null ? bundle.getBoolean("PARAM_1_BOOLEAN", false) : false;
                                    if (z16 || (!z16 && q2Var.f363286m)) {
                                        G(this, false, false, 0L, 7, null);
                                        break;
                                    }
                                case 62:
                                    b bVar = this.F;
                                    if (bVar != null) {
                                        RecordConfigProvider recordConfigProvider = this.E;
                                        if (bVar.f231927e - bVar.f231926d <= (recordConfigProvider != null ? recordConfigProvider.f146471w : 10000) + 250) {
                                            jVar.f433642f.setEnableTouch(true);
                                            h.f437076a.n("KEY_EXIT_CROP_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
                                            break;
                                        } else {
                                            Context context = getContext();
                                            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                                            ((Activity) context).setResult(3000);
                                            Context context2 = getContext();
                                            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                                            ((Activity) context2).finish();
                                            break;
                                        }
                                    }
                                    break;
                                case 63:
                                    kVar.z();
                                    jVar.f433642f.setEnableTouch(true);
                                    h.f437076a.n("KEY_EXIT_CROP_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
                                    break;
                                default:
                                    p4 p4Var2 = this.N;
                                    r rVar = this.f165829z;
                                    switch (iOrdinal) {
                                        case 65:
                                            L();
                                            break;
                                        case 66:
                                            if ((bundle == null || bundle.getBoolean("PARAM_VIDEO_NEED_CROP")) ? false : true) {
                                                kVar.z();
                                            }
                                            this.A.z();
                                            Context context3 = getContext();
                                            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
                                            ((ViewGroup) ((Activity) context3).getWindow().getDecorView().findViewById(android.R.id.content)).setAlpha(1.0f);
                                            if (!(p4Var2.f363261f.getVisibility() == 0)) {
                                                J();
                                            }
                                            this.f165824x0.z(true);
                                            b0 b0Var = b0.f165476a;
                                            m2.j("MicroMsg.FinderVideoShell", "markFirstFrameShow", null);
                                            if (b0.f165483h <= 0) {
                                                boolean z17 = x8.f182599a;
                                                b0.f165483h = SystemClock.elapsedRealtime();
                                                break;
                                            }
                                            break;
                                        case 67:
                                            if (bundle != null) {
                                                int i26 = bundle.getInt("PARAM_DELETE_VIEW_TYPE_INT");
                                                jk3.j jVar3 = jk3.j.f280647d;
                                                if (i26 == 4) {
                                                    kVar.C();
                                                } else if (i26 == 6) {
                                                    rVar.B(0);
                                                } else if (i26 == 7) {
                                                    rVar.B(1);
                                                }
                                            }
                                            G(this, true, false, 0L, 6, null);
                                            break;
                                        default:
                                            l2 l2Var = this.f165813s;
                                            switch (iOrdinal) {
                                                case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                                                case u.CTRL_INDEX /* 78 */:
                                                    break;
                                                case 79:
                                                    J();
                                                    xVar.setVisibility(0);
                                                    l2Var.reset();
                                                    break;
                                                case 80:
                                                    l2Var.D();
                                                    break;
                                                case 81:
                                                    l2Var.A();
                                                    break;
                                                case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                                                    l2Var.reset();
                                                    if (bundle != null) {
                                                        l2Var.B(bundle.getInt("EDIT_PHOTO_DOODLE_PENCIL_INDEX_INT"));
                                                        break;
                                                    }
                                                    break;
                                                case 83:
                                                    l2Var.E();
                                                    break;
                                                default:
                                                    p1 p1Var2 = this.U;
                                                    a aVar4 = this.W;
                                                    switch (iOrdinal) {
                                                        case 98:
                                                            if (bundle != null && (galleryItem$MediaItem = (GalleryItem$MediaItem) bundle.getParcelable("PARAM_VLOG_MULTI_IMAGE_SELECT_VALUE")) != null) {
                                                                this.R.a("start", "select first image");
                                                                this.L.reset();
                                                                l2Var.reset();
                                                                l2Var.f363174f.post(new g2(new qb4.i1(this, galleryItem$MediaItem)));
                                                                break;
                                                            }
                                                            break;
                                                        case 99:
                                                            if (bundle != null && (i16 = bundle.getInt("EDIT_VLOG_SELECT_TRACK", -1)) >= 0) {
                                                                this.B1 = l.f335335e;
                                                                i1 i1Var3 = (i1) ph5.n0.Y(u0Var.f165671t.m(), i16);
                                                                if (i1Var3 != null && p1Var2.f363255i != i16) {
                                                                    A();
                                                                    u0Var.f165675x = i1Var3;
                                                                    long jMax = Math.max(u0Var.f165671t.j(), i1Var3.f165556l.f296189d);
                                                                    getMultiPreviewPlugin().N(jMax, Math.min(u0Var.f165671t.h(), i1Var3.f165556l.f296190e));
                                                                    getMultiPreviewPlugin().M(jMax);
                                                                    p1Var2.f363255i = i16;
                                                                    p1Var2.setVisibility(0);
                                                                    aVar4.f443369g = i16;
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 100:
                                                            this.D = true;
                                                            if (bundle != null) {
                                                                if (!bundle.getBoolean("EDIT_VLOG_TRACK_CROP_CHANGE")) {
                                                                    J();
                                                                    getMultiPreviewPlugin().E = 0L;
                                                                    getMultiPreviewPlugin().getClass();
                                                                    boolean z18 = bundle.getBoolean("EDIT_VLOG_TRACK_CROP_CONFIRM");
                                                                    int i27 = bundle.getInt("EDIT_TRACK_DURATION_CUT_COUNT");
                                                                    int i28 = bundle.getInt("EDIT_TRACK_DURATION_SCROLL_COUNT");
                                                                    long j16 = bundle.getLong("EDIT_VLOG_TRACK_CROP_START");
                                                                    long j17 = bundle.getLong("EDIT_VLOG_TRAKC_CROP_END");
                                                                    i1 i1Var4 = u0Var.f165675x;
                                                                    long j18 = i1Var4 != null ? i1Var4.f165556l.f296189d : 0L;
                                                                    u0Var.j(z18, j16, j17, i27, i28, this.B1 == l.f335334d);
                                                                    jVar.f433642f.setSegmentOffset(0L);
                                                                    G(this, true, false, j18, 2, null);
                                                                    if (this.B1 == l.f335335e) {
                                                                        F();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    u0Var.f165671t.s(bundle.getLong("EDIT_VLOG_TRACK_CROP_START"), bundle.getLong("EDIT_VLOG_TRAKC_CROP_END"));
                                                                    getMultiPreviewPlugin().I(kVar.B());
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 101:
                                                            if (bundle != null) {
                                                                J();
                                                                if (bundle.getBoolean("EDIT_VLOG_TRACK_CROP_CONFIRM")) {
                                                                    com.tencent.mm.plugin.vlog.model.h1 h1Var3 = u0Var.f165671t;
                                                                    nVar.C(h1Var3, false);
                                                                    u0Var.a(h1Var3, true);
                                                                } else {
                                                                    com.tencent.mm.plugin.vlog.model.h1 h1Var4 = u0Var.f165671t;
                                                                    nVar.C(h1Var4, true);
                                                                    u0Var.a(h1Var4, true);
                                                                }
                                                                getMultiPreviewPlugin().I(kVar.B());
                                                                q2Var.B();
                                                                q2Var.f363286m = q2Var.f363285i;
                                                                break;
                                                            }
                                                            break;
                                                        case 102:
                                                        case 103:
                                                            if (bundle != null) {
                                                                int i29 = bundle.getInt("EDIT_COMPOSITION_TRACK_INDEX");
                                                                boolean z19 = bundle.getBoolean("EDIT_COMPOSITION_LEFT");
                                                                this.G.g(i29, bundle.getLong("EDIT_VLOG_TRACK_CROP_START"), bundle.getLong("EDIT_VLOG_TRAKC_CROP_END"));
                                                                i1 i1Var5 = (i1) u0Var.f165671t.f165526c.get(i29);
                                                                C(false, false, z19 ? i1Var5.f165556l.f296189d : i1Var5.f165556l.f296190e);
                                                                break;
                                                            }
                                                            break;
                                                        case 104:
                                                            if (bundle != null) {
                                                                int i36 = bundle.getInt("EDIT_VLOG_SELECT_TRACK", -1);
                                                                i1 i1Var6 = (i1) ph5.n0.Y(u0Var.f165671t.m(), i36);
                                                                if (i1Var6 != null) {
                                                                    k0 multiPreviewPlugin2 = getMultiPreviewPlugin();
                                                                    l65.j jVar4 = i1Var6.f165556l;
                                                                    multiPreviewPlugin2.E = jVar4.f296189d;
                                                                    f4Var.setVisibility(4);
                                                                    jVar.f433642f.setSegmentOffset(jVar4.f296189d);
                                                                    long j19 = ((Number) u0Var.f165671t.f().f319908e).longValue() != -1 ? jVar4.f296191f + ((long) ((r8 - jVar4.f296189d) * jVar4.f296193h)) : Database.DictDefaultMatchValue;
                                                                    u0Var.e(i36);
                                                                    p4Var2.z().setEnableLengthEdit(!u0Var.p());
                                                                    p4 p4Var3 = this.N;
                                                                    i1 i1Var7 = u0Var.f165675x;
                                                                    kotlin.jvm.internal.o.d(i1Var7);
                                                                    p4.A(p4Var3, i1Var7, false, j19, 2, null);
                                                                    getMultiPreviewPlugin().I(kVar.B());
                                                                    q2Var.B();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 105:
                                                            A();
                                                            boolean z26 = !u0Var.p();
                                                            s sVar = this.Q;
                                                            sVar.z().setEnableLengthEdit(z26);
                                                            kj3.a aVar5 = jVar.f433643g;
                                                            sVar.f422263t = aVar5;
                                                            if (aVar5 != null && (dVar = aVar5.f290587c) != null) {
                                                                getMultiPreviewPlugin().N(dVar.c(), dVar.b());
                                                            }
                                                            sVar.A(u0Var.f165671t);
                                                            G(this, false, false, 0L, 7, null);
                                                            break;
                                                        case 106:
                                                            J();
                                                            kj3.a aVar6 = jVar.f433643g;
                                                            kj3.y yVar2 = aVar6 instanceof kj3.y ? (kj3.y) aVar6 : null;
                                                            if (yVar2 != null) {
                                                                EffectManager effectManager = kb4.g.f288277f;
                                                                kotlin.jvm.internal.o.d(effectManager);
                                                                ra5.y yVarL = effectManager.l(yVar2.f290693h);
                                                                if (yVarL != null) {
                                                                    yVarL.b(yVar2.f290587c.c(), yVar2.f290587c.b());
                                                                }
                                                            }
                                                            jVar.N(false);
                                                            if (bundle != null) {
                                                                G(this, true, false, bundle.getLong("PARAM_1_LONG"), 2, null);
                                                                break;
                                                            }
                                                            break;
                                                        case 107:
                                                            k0 multiPreviewPlugin3 = getMultiPreviewPlugin();
                                                            i1 i1Var8 = (i1) ph5.n0.Y(u0Var.f165671t.f165526c, aVar4.f443369g);
                                                            multiPreviewPlugin3.E = i1Var8 != null ? i1Var8.f165556l.f296189d : 0L;
                                                            u0Var.e(aVar4.f443369g);
                                                            i1 i1Var9 = u0Var.f165675x;
                                                            kotlin.jvm.internal.o.d(i1Var9);
                                                            this.V.z(i1Var9.f165556l.f296193h);
                                                            this.V.f363026f.setShow(true);
                                                            break;
                                                        case 108:
                                                            if (bundle != null) {
                                                                long j26 = bundle.getLong("EDIT_CROP_VLOG_LENGTH_START_TIME_LONG");
                                                                long j27 = bundle.getLong("EDIT_CROP_VLOG_LENGTH_END_TIME_LONG");
                                                                long j28 = bundle.getLong("EDIT_CROP_VLOG_SEEKTIME_LONG");
                                                                if (bundle.getBoolean("EDIT_CROP_VLOG_ON_UP_BOOLEAN")) {
                                                                    G(this, true, true, 0L, 4, null);
                                                                } else {
                                                                    B();
                                                                    getMultiPreviewPlugin().M(j28);
                                                                }
                                                                getMultiPreviewPlugin().N(j26, j27);
                                                                break;
                                                            }
                                                            break;
                                                        case 109:
                                                            if (bundle != null && (emojiInfo = (EmojiInfo) bundle.getParcelable("PARAM_EDIT_EMOJI_INFO")) != null) {
                                                                yb4.j jVar5 = this.f165811r;
                                                                kj3.j jVar6 = new kj3.j(emojiInfo, null, null, 6, null);
                                                                jVar6.f290589e = this.D;
                                                                yb4.j.A(jVar5, jVar6, u0Var.f165675x, this.C, 0L, 8, null);
                                                                break;
                                                            }
                                                            break;
                                                        case 110:
                                                            if (bundle != null) {
                                                                f4Var.setVisibility(4);
                                                                u0Var.r(bundle.getFloat("EDIT_TRACK_DURATION_SCALE", 1.0f));
                                                                getMultiPreviewPlugin().I(kVar.B());
                                                                break;
                                                            }
                                                            break;
                                                        case 111:
                                                            if (bundle != null) {
                                                                u0Var.r(bundle.getFloat("EDIT_TRACK_DURATION_SCALE", 1.0f));
                                                                J();
                                                                getMultiPreviewPlugin().E = 0L;
                                                                getMultiPreviewPlugin().getClass();
                                                                i1 i1Var10 = u0Var.f165675x;
                                                                long j29 = i1Var10 != null ? i1Var10.f165556l.f296189d : 0L;
                                                                u0Var.j(true, (30 & 2) != 0 ? -1L : 0L, (30 & 4) == 0 ? 0L : -1L, (30 & 8) != 0 ? 0 : 0, (30 & 16) == 0 ? 0 : 0, (30 & 32) != 0);
                                                                G(this, true, false, j29, 2, null);
                                                                F();
                                                                break;
                                                            }
                                                            break;
                                                        case 112:
                                                            if (bundle != null) {
                                                                if (!bundle.getBoolean("EDIT_FILTER_SHOW")) {
                                                                    J();
                                                                    break;
                                                                } else {
                                                                    A();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 113:
                                                            if (bundle != null) {
                                                                kj3.e eVar = bundle.getInt("PARAM_1_INT") == 0 ? kj3.e.f290628m : kj3.e.f290629n;
                                                                byte[] byteArray = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                kotlin.jvm.internal.o.d(byteArray);
                                                                yb4.j.A(this.f165811r, new kj3.d(eVar, byteArray), u0Var.f165675x, this.C, 0L, 8, null);
                                                                break;
                                                            }
                                                            break;
                                                        case 114:
                                                            if (bundle != null && bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                                                rVar.f371975y++;
                                                                B();
                                                                int i37 = bundle.getInt("PARAM_EDIT_TEXT_COLOR", 0);
                                                                int i38 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT", 0);
                                                                String string4 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                                                                byte[] byteArray2 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                kotlin.jvm.internal.o.d(byteArray2);
                                                                mVar.B(byteArray2, i37, i38, string4);
                                                                break;
                                                            }
                                                            break;
                                                        case 115:
                                                            if (bundle != null && bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                                                B();
                                                                A();
                                                                byte[] byteArray3 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                kotlin.jvm.internal.o.d(byteArray3);
                                                                rVar.H(byteArray3);
                                                                break;
                                                            }
                                                            break;
                                                        case 116:
                                                            if (bundle != null) {
                                                                if (bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                                                    int i39 = bundle.getInt("PARAM_EDIT_TEXT_COLOR", 0);
                                                                    int i46 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT", 0);
                                                                    String string5 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                                                                    byte[] byteArray4 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                    kotlin.jvm.internal.o.d(byteArray4);
                                                                    rVar.J(byteArray4, i39, i46, string5);
                                                                }
                                                                if (bundle.getLong("PARAM_1_LONG", -1L) >= 0) {
                                                                    G(this, false, false, bundle.getLong("PARAM_1_LONG"), 3, null);
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 117:
                                                            if (bundle != null) {
                                                                kj3.e eVar2 = bundle.getInt("PARAM_1_INT") == 1 ? kj3.e.f290629n : kj3.e.f290628m;
                                                                jVar.getClass();
                                                                jVar.f433642f.n(eVar2);
                                                                break;
                                                            }
                                                            break;
                                                        case 118:
                                                            G(this, false, false, 0L, 7, null);
                                                            jVar.f433642f.r();
                                                            break;
                                                        case 119:
                                                            this.B1 = l.f335334d;
                                                            J();
                                                            if (!u0Var.f165662h || this.f165816t1) {
                                                                com.tencent.mm.plugin.vlog.model.h1 h1Var5 = u0Var.f165671t;
                                                                getMultiPreviewPlugin().N(h1Var5.j(), h1Var5.h());
                                                                if (q2Var.f363286m) {
                                                                    i17 = 4;
                                                                    p1Var = p1Var2;
                                                                    aVar = aVar4;
                                                                    G(this, false, false, 0L, 7, null);
                                                                } else {
                                                                    p1Var = p1Var2;
                                                                    aVar = aVar4;
                                                                    i17 = 4;
                                                                }
                                                                u0Var.f165675x = null;
                                                                this.M.z(-1, 0L, 0L);
                                                                p1Var.f363255i = -1;
                                                                p1Var.setVisibility(i17);
                                                                aVar.f443369g = -1;
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            switch (iOrdinal) {
                                                                case 127:
                                                                    if (bundle != null && (string = bundle.getString("EDIT_PAG_STICKER_PATH")) != null) {
                                                                        kb4.g gVar = kb4.g.f288272a;
                                                                        EffectManager effectManager2 = kb4.g.f288277f;
                                                                        if (effectManager2 != null) {
                                                                            ra5.k kVar2 = ra5.k.PAGTextEffect;
                                                                            AssetManager assets = getContext().getAssets();
                                                                            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                                                                            yVarH = effectManager2.h(kVar2, assets, string);
                                                                        } else {
                                                                            yVarH = null;
                                                                        }
                                                                        EffectManager effectManager3 = kb4.g.f288277f;
                                                                        if (effectManager3 != null) {
                                                                            effectManager3.c(yVarH);
                                                                        }
                                                                        long j36 = yVarH != null ? yVarH.f343884a : 0L;
                                                                        Size size = new Size(0, 0);
                                                                        String string6 = getContext().getString(R.string.btk);
                                                                        kotlin.jvm.internal.o.f(string6, "getString(...)");
                                                                        kj3.y yVar3 = new kj3.y(string, null, 2, null);
                                                                        yVar3.f290693h = j36;
                                                                        yVar3.f290694i = string6;
                                                                        yVar3.f290589e = this.D;
                                                                        yVar3.f290695j = size.getWidth();
                                                                        yVar3.f290696k = size.getHeight();
                                                                        yVar3.f290700o.set(getMultiPreviewPlugin().f363154o);
                                                                        float fB = is4.a.b(getContext(), 160);
                                                                        yVar3.f290699n = Math.min(Math.min(fB / size.getWidth(), fB / size.getHeight()), 1.0f);
                                                                        yVar3.f290702q = new k1(j36, yVar3, this);
                                                                        yb4.j.A(this.f165811r, yVar3, u0Var.f165675x, this.C, 0L, 8, null);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 128:
                                                                    if (bundle != null) {
                                                                        B();
                                                                        A();
                                                                        CharSequence charSequence2 = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                                                                        if (charSequence2 == null || (string2 = charSequence2.toString()) == null) {
                                                                            string2 = "";
                                                                        }
                                                                        a3 a3Var = this.f165807p0;
                                                                        a3Var.getClass();
                                                                        PagInputView pagInputView = a3Var.f363025f;
                                                                        pagInputView.setup(string2);
                                                                        pagInputView.setShow(true);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 129:
                                                                    if (bundle != null) {
                                                                        String string7 = bundle.getString("EDIT_PAG_CHANGE_TEXT");
                                                                        if (string7 == null) {
                                                                            string7 = "";
                                                                        }
                                                                        kj3.a aVar7 = jVar.f433643g;
                                                                        kj3.y yVar4 = aVar7 instanceof kj3.y ? (kj3.y) aVar7 : null;
                                                                        if (yVar4 != null) {
                                                                            yVar4.f290694i = string7;
                                                                            kb4.g gVar2 = kb4.g.f288272a;
                                                                            EffectManager effectManager4 = kb4.g.f288277f;
                                                                            kotlin.jvm.internal.o.d(effectManager4);
                                                                            effectManager4.l(yVar4.f290693h);
                                                                        }
                                                                        G(this, false, false, 0L, 7, null);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 130:
                                                                    break;
                                                                default:
                                                                    switch (iOrdinal) {
                                                                        case 132:
                                                                            break;
                                                                        case 133:
                                                                            J();
                                                                            break;
                                                                        case 134:
                                                                            kj3.a aVar8 = jVar.f433643g;
                                                                            if (aVar8 != null) {
                                                                                B();
                                                                                this.B.B(aVar8);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 135:
                                                                            if (bundle != null) {
                                                                                long j37 = bundle.getLong("PARAM_1_LONG");
                                                                                kj3.a aVar9 = jVar.f433643g;
                                                                                kj3.y yVar5 = aVar9 instanceof kj3.y ? (kj3.y) aVar9 : null;
                                                                                if (yVar5 != null) {
                                                                                    kb4.g gVar3 = kb4.g.f288272a;
                                                                                    EffectManager effectManager5 = kb4.g.f288277f;
                                                                                    kotlin.jvm.internal.o.d(effectManager5);
                                                                                    ra5.y yVarL2 = effectManager5.l(yVar5.f290693h);
                                                                                    if (yVarL2 != null) {
                                                                                        yVarL2.b(yVar5.f290587c.c(), yVar5.f290587c.b());
                                                                                    }
                                                                                }
                                                                                jVar.P();
                                                                                jVar.N(false);
                                                                                G(this, true, false, j37, 2, null);
                                                                                break;
                                                                            }
                                                                            break;
                                                                        case 136:
                                                                            jVar.N(false);
                                                                            G(this, false, false, 0L, 7, null);
                                                                            break;
                                                                        case 137:
                                                                            jVar.P();
                                                                            jVar.N(false);
                                                                            G(this, true, true, 0L, 4, null);
                                                                            break;
                                                                        case 138:
                                                                            this.f165827y0.z();
                                                                            setupTemplateVideoPlugins(null);
                                                                            break;
                                                                        case 139:
                                                                            if (!u0Var.f165662h) {
                                                                                H();
                                                                                break;
                                                                            } else {
                                                                                setupImageEditPlugins(false);
                                                                                jVar.D(false);
                                                                                break;
                                                                            }
                                                                        case 140:
                                                                            this.f165827y0.z();
                                                                            setupTemplateVideoPlugins(null);
                                                                            break;
                                                                        case 141:
                                                                            boolean z27 = bundle != null ? bundle.getBoolean("PARAM_1_BOOLEAN", false) : false;
                                                                            this.D1 = z27;
                                                                            kb4.g.f288272a.g(u0Var.f165671t, z27);
                                                                            if (z27) {
                                                                                getMultiPreviewPlugin().P();
                                                                            }
                                                                            if (u0Var.f165662h && !this.f165816t1) {
                                                                                xVar.A(xVar.z());
                                                                            }
                                                                            getMultiPreviewPlugin().B();
                                                                            break;
                                                                        case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                                                            kVar.L();
                                                                            break;
                                                                        default:
                                                                            m2.j("MicroMsg.MultiVideoPluginLayout", "unknown key " + status, null);
                                                                            break;
                                                                    }
                                                            }
                                                            A();
                                                            break;
                                                    }
                                            }
                                    }
                            }
                            break;
                    }
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1024 && i17 == -1) {
            getMultiPreviewPlugin().B();
            u0 u0Var = this.G;
            if (u0Var.f165662h) {
                kb4.g.f288272a.e(u0Var.f165658d);
                x xVar = this.K;
                xVar.A(xVar.z());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPress() throws org.json.JSONException {
        /*
            r15 = this;
            boolean r0 = super.onBackPress()
            r1 = 0
            if (r0 != 0) goto L1b
            tb4.k0 r0 = r15.getMultiPreviewPlugin()
            com.tencent.mm.videocomposition.play.VideoCompositionPlayView r0 = r0.f363152m
            if (r0 == 0) goto L12
            r0.stop()
        L12:
            uh3.y r0 = r15.f165801i
            if (r0 == 0) goto L1b
            r2 = 2
            r3 = 0
            uh3.y.a(r0, r1, r3, r2, r3)
        L1b:
            pb4.a r4 = pb4.a.f326499a
            r5 = 101(0x65, float:1.42E-43)
            r6 = 1
            long r2 = java.lang.System.currentTimeMillis()
            long r7 = r15.E1
            long r7 = r2 - r7
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 112(0x70, float:1.57E-43)
            r14 = 0
            pb4.a.a(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14)
            yi3.g r0 = r15.f165830z1
            com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditInfoStruct r0 = r0.f437075a
            r2 = 1
            r0.f56409t = r2
            r15.D()
            com.tencent.mm.plugin.vlog.model.u0 r0 = r15.G
            boolean r0 = r0.f165662h
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L59
            tb4.i3 r0 = r15.f165824x0
            com.google.android.material.tabs.TabLayout r0 = r0.f363137h
            int r0 = r0.getSelectedTabPosition()
            if (r0 != r2) goto L52
            r0 = r2
            goto L53
        L52:
            r0 = r1
        L53:
            if (r0 != 0) goto L59
            r15.E(r3)
            goto L63
        L59:
            qb4.z0 r0 = new qb4.z0
            r0.<init>(r15, r3)
            java.lang.String r3 = "MultiVideoPluginLayout_report"
            ah0.v.K(r3, r2, r0)
        L63:
            gi3.e r0 = gi3.e.f247261c
            yi3.h r3 = yi3.h.f437076a
            com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo r3 = r3.l()
            r0.d(r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout.onBackPress():boolean");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        m2.j("MicroMsg.MultiVideoPluginLayout", "onDetach", null);
        k0 multiPreviewPlugin = getMultiPreviewPlugin();
        VideoCompositionPlayView videoCompositionPlayView = multiPreviewPlugin.f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.g();
            multiPreviewPlugin.f363152m = null;
        }
        View view = this.f165800h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiVideoPluginLayout", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kb4.g.f288272a.d();
        this.f165808p1.f363295o.getClass();
        m2.j("MicroMsg.CompositionLabelRetriever", "cancel get label", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ef  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(fn0.b r21) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout.q(fn0.b):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        m2.j("MicroMsg.MultiVideoPluginLayout", "release", null);
        this.G.dead();
        kb4.g.f288272a.j();
        SparseArray sparseArray = c0.f215315a;
        int i16 = lb4.a.f297388a;
        c0.f215315a.remove(108);
        l65.m.f296207a.a();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void reset() {
        super.reset();
        this.currentStyle = o.f24218e;
        setBackgroundColor(0);
        kb4.g.f288272a.d();
    }

    public final void setCurrentStyle(o oVar) {
        kotlin.jvm.internal.o.g(oVar, "<set-?>");
        this.currentStyle = oVar;
    }

    public final void setMultiPreviewPlugin(k0 k0Var) {
        kotlin.jvm.internal.o.g(k0Var, "<set-?>");
        this.multiPreviewPlugin = k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setupImageEditPlugins(boolean r12) {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setupImageEditPlugins, selectFirst:"
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.MultiVideoPluginLayout"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            com.tencent.mm.plugin.vlog.model.u0 r0 = r11.G
            r0.y()
            tb4.y2 r1 = r11.f165802l1
            r2 = 0
            r1.setVisibility(r2)
            tb4.g3 r1 = r11.f165827y0
            r3 = 8
            r1.setVisibility(r3)
            tb4.k0 r1 = r11.getMultiPreviewPlugin()
            com.tencent.mm.videocomposition.play.VideoCompositionPlayView r1 = r1.f363152m
            if (r1 == 0) goto L32
            r1.stop()
        L32:
            tb4.k0 r1 = r11.getMultiPreviewPlugin()
            com.tencent.mm.videocomposition.play.VideoCompositionPlayView r1 = r1.f363152m
            if (r1 != 0) goto L3b
            goto L3e
        L3b:
            r1.setVisibility(r3)
        L3e:
            yb4.j r1 = r11.f165811r
            com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer r1 = r1.f433642f
            r1.setVisibility(r2)
            r11.f165816t1 = r2
            tb4.k0 r1 = r11.getMultiPreviewPlugin()
            com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropOperationLayout r1 = r1.f363149g
            cj3.o r3 = cj3.o.f24218e
            r1.setStyle(r3)
            r11.currentStyle = r3
            r11.I()
            boolean r1 = com.tencent.mm.plugin.vlog.model.v0.b()
            if (r1 == 0) goto Lab
            boolean r1 = r11.I
            if (r1 != 0) goto Lab
            qb4.k r3 = r11.f165819v
            fn0.b r4 = r11.F
            kotlin.jvm.internal.o.d(r4)
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r5 = r11.E
            r6 = 0
            boolean r7 = r11.H
            boolean r8 = r0.f165662h
            r9 = 4
            r10 = 0
            qb4.k.K(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r0)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.d0 r3 = iw1.d0.clicfg_finder_edit_image_auto_add_music_panel
            oy1.e r1 = (oy1.e) r1
            int r1 = r1.sa(r3, r2)
            r3 = 1
            if (r1 != r3) goto La3
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r1 = iw1.d0.clicfg_finder_edit_image_auto_add_music
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.sa(r1, r3)
            if (r0 != r3) goto L9f
            boolean r0 = com.tencent.mm.plugin.vlog.model.v0.b()
            if (r0 == 0) goto L9f
            r0 = r3
            goto La0
        L9f:
            r0 = r2
        La0:
            if (r0 == 0) goto La3
            goto La4
        La3:
            r3 = r2
        La4:
            if (r3 == 0) goto Lab
            qb4.k r0 = r11.f165819v
            r0.L()
        Lab:
            tb4.x r0 = r11.K
            if (r12 == 0) goto Lb0
            goto Lb4
        Lb0:
            int r2 = r0.z()
        Lb4:
            r0.A(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout.setupImageEditPlugins(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(java.lang.String r17, di5.q r18) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout.y(java.lang.String, di5.q):void");
    }

    public final void z(f fVar, String[] strArr, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, int i16) {
        h0 h0Var = new h0();
        Object obj = this.G.f165658d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        h0Var.f292782d = obj;
        if (this.D1) {
            kb4.g gVar = kb4.g.f288272a;
            HashMap map = kb4.g.f288278g;
            if (map.containsKey(obj)) {
                String str = (String) map.get(h0Var.f292782d);
                if (str == null) {
                    str = "";
                }
                if (w6.k(str)) {
                    m2.j("MicroMsg.MultiVideoPluginLayout", "generateCropImage enable enhancement, use enhancement result image path:".concat(str), null);
                    h0Var.f292782d = str;
                }
            }
        }
        this.f165813s.C((String) h0Var.f292782d, new w0(h0Var, i16, this, fVar, strArr, captureDataManager$CaptureVideoNormalModel));
    }
}
