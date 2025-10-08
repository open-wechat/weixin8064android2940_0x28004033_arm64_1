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
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import cj3.o;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostPagePreviewStruct;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditResultStruct;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.LyricsInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.model.b0;
import com.tencent.mm.plugin.vlog.model.c0;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.u0;
import com.tencent.mm.plugin.vlog.model.v0;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropLayout;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropOperationLayout;
import com.tencent.mm.plugin.vlog.ui.widget.PagInputView;
import com.tencent.mm.plugin.vlog.ui.widget.PhotoMaskView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.wcdb.core.Database;
import fn0.b;
import gc4.h;
import gi3.e;
import hi3.p;
import ii3.h1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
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
import lt2.f;
import mj3.d;
import qb4.d0;
import qb4.e0;
import qb4.i0;
import qb4.k;
import qb4.l;
import qb4.l0;
import qb4.m0;
import qb4.u;
import tb4.a3;
import tb4.a4;
import tb4.c4;
import tb4.d2;
import tb4.e1;
import tb4.f4;
import tb4.g1;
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
import wq4.i34;
import xb4.s;
import y10.n0;
import yi3.g;
import zb4.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016R\"\u0010\u0012\u001a\u00020\u000b8\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "Ltb4/z;", "Lkb4/b;", "template", "Loh5/f0;", "setupTemplateVideoPlugins", "", "selectFirst", "setupImageEditPlugins", "Ltb4/k0;", "K", "Ltb4/k0;", "getMultiPreviewPlugin", "()Ltb4/k0;", "setMultiPreviewPlugin", "(Ltb4/k0;)V", "multiPreviewPlugin", "Lcj3/o;", "F1", "Lcj3/o;", "getCurrentStyle", "()Lcj3/o;", "setCurrentStyle", "(Lcj3/o;)V", "currentStyle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class MultiVideoFullScreenPluginLayout extends BasePluginLayout implements z, tb4.z {
    public static final /* synthetic */ int M1 = 0;
    public final t A;
    public boolean A1;
    public final p3 B;
    public boolean B1;
    public final j C;
    public String C1;
    public String D;
    public String D1;
    public boolean E;
    public final ArrayList E1;
    public RecordConfigProvider F;

    /* renamed from: F1, reason: from kotlin metadata */
    public o currentStyle;
    public b G;
    public final g G1;
    public final u0 H;
    public boolean H1;
    public boolean I;
    public l I1;

    /* renamed from: J, reason: collision with root package name */
    public boolean f165767J;
    public final int J1;

    /* renamed from: K, reason: from kotlin metadata */
    public k0 multiPreviewPlugin;
    public boolean K1;
    public final x L;
    public long L1;
    public s1 M;
    public final f4 N;
    public final p4 P;
    public final n Q;
    public final s R;
    public final g0 S;
    public e1 T;
    public n1 U;
    public final p1 V;
    public final a4 W;

    /* renamed from: h, reason: collision with root package name */
    public final View f165768h;

    /* renamed from: i, reason: collision with root package name */
    public y f165769i;

    /* renamed from: l1, reason: collision with root package name */
    public final g3 f165770l1;

    /* renamed from: m, reason: collision with root package name */
    public long f165771m;

    /* renamed from: n, reason: collision with root package name */
    public int f165772n;

    /* renamed from: o, reason: collision with root package name */
    public int f165773o;

    /* renamed from: p, reason: collision with root package name */
    public int f165774p;

    /* renamed from: p0, reason: collision with root package name */
    public final a f165775p0;

    /* renamed from: p1, reason: collision with root package name */
    public final y2 f165776p1;

    /* renamed from: q, reason: collision with root package name */
    public String f165777q;

    /* renamed from: q1, reason: collision with root package name */
    public final q4 f165778q1;

    /* renamed from: r, reason: collision with root package name */
    public final yb4.j f165779r;

    /* renamed from: r1, reason: collision with root package name */
    public final q2 f165780r1;

    /* renamed from: s, reason: collision with root package name */
    public final l2 f165781s;

    /* renamed from: s1, reason: collision with root package name */
    public final d2 f165782s1;

    /* renamed from: t, reason: collision with root package name */
    public i f165783t;

    /* renamed from: t1, reason: collision with root package name */
    public View f165784t1;

    /* renamed from: u, reason: collision with root package name */
    public m f165785u;

    /* renamed from: u1, reason: collision with root package name */
    public final View f165786u1;

    /* renamed from: v, reason: collision with root package name */
    public c4 f165787v;

    /* renamed from: v1, reason: collision with root package name */
    public final View f165788v1;

    /* renamed from: w, reason: collision with root package name */
    public k f165789w;

    /* renamed from: w1, reason: collision with root package name */
    public final PhotoMaskView f165790w1;

    /* renamed from: x, reason: collision with root package name */
    public r f165791x;

    /* renamed from: x0, reason: collision with root package name */
    public final a3 f165792x0;

    /* renamed from: x1, reason: collision with root package name */
    public boolean f165793x1;

    /* renamed from: y, reason: collision with root package name */
    public g1 f165794y;

    /* renamed from: y0, reason: collision with root package name */
    public final i3 f165795y0;

    /* renamed from: y1, reason: collision with root package name */
    public final ViewStub f165796y1;

    /* renamed from: z, reason: collision with root package name */
    public final q f165797z;

    /* renamed from: z1, reason: collision with root package name */
    public boolean f165798z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiVideoFullScreenPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f165771m = 60000L;
        this.f165772n = 1080;
        this.f165773o = 1080;
        this.f165774p = 90;
        this.f165777q = "";
        this.D = "";
        this.E = true;
        u0 u0Var = new u0();
        this.H = u0Var;
        g0 g0Var = new g0();
        this.S = g0Var;
        this.C1 = "";
        this.D1 = "";
        this.E1 = new ArrayList();
        this.currentStyle = o.f24218e;
        this.G1 = new g();
        this.I1 = l.f335334d;
        this.J1 = Color.parseColor("#232323");
        e0 e0Var = new e0(this);
        Activity activity = (Activity) context;
        if (((ViewGroup) activity.findViewById(R.id.lpx)).getChildCount() == 0) {
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).setAlpha(0.0f);
        }
        zi3.q qVar = zi3.q.f445096c;
        qVar.a();
        qVar.j();
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "init MultiVideoPluginLayout", null);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c2w, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f165768h = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.jvq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R.id.jvp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f165796y1 = (ViewStub) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.d8b);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f165788v1 = viewFindViewById3;
        kb4.g.f288272a.c(null);
        View viewFindViewById4 = findViewById(R.id.jup);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.cmy);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        setMultiPreviewPlugin(new k0((MultiEditCropLayout) viewFindViewById4, (MultiEditCropOperationLayout) viewFindViewById5, this));
        getMultiPreviewPlugin().f363161v = u0Var;
        View viewFindViewById6 = findViewById(R.id.oyw);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        yb4.j jVar = new yb4.j((TimeEditorItemContainer) viewFindViewById6, this);
        this.f165779r = jVar;
        getMultiPreviewPlugin().L(jVar.f433642f);
        View viewFindViewById7 = findViewById(R.id.kv5);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        l2 l2Var = new l2((FrameLayout) viewFindViewById7, this);
        this.f165781s = l2Var;
        View viewFindViewById8 = findViewById(R.id.bet);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        t tVar = new t((EditorInputView) viewFindViewById8, this);
        this.A = tVar;
        tVar.f290267f.setEnableClickOutsideConfirm(false);
        View viewFindViewById9 = findViewById(R.id.d7v);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        q qVar2 = new q((ImageView) viewFindViewById9, this);
        this.f165797z = qVar2;
        View viewFindViewById10 = findViewById(R.id.f41535gc0);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        x xVar = new x((RecyclerView) viewFindViewById10, this);
        this.L = xVar;
        xVar.f363348m = new qb4.m(this);
        View viewFindViewById11 = findViewById(R.id.l4s);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        p3 p3Var = new p3((ImageView) viewFindViewById11, this);
        this.B = p3Var;
        View viewFindViewById12 = findViewById(R.id.f40779d95);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        j jVar2 = new j((ViewGroup) viewFindViewById12, this);
        this.C = jVar2;
        getMultiPreviewPlugin().L(jVar2);
        f4 f4Var = new f4(this, this);
        this.N = f4Var;
        f4Var.f363105h.setSortCallback(e0Var);
        getMultiPreviewPlugin().L(f4Var);
        n nVar = new n(this, this);
        this.Q = nVar;
        View viewFindViewById13 = findViewById(R.id.f40776d91);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        p4 p4Var = new p4((EditorPanelHolder) viewFindViewById13, this);
        this.P = p4Var;
        View viewFindViewById14 = findViewById(R.id.f40775d90);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        s sVar = new s((EditorPanelHolder) viewFindViewById14, this);
        this.R = sVar;
        EditorPanelHolder editorPanelHolder = new EditorPanelHolder(context);
        addView(editorPanelHolder, -1, -1);
        editorPanelHolder.setVisibility(8);
        a4 a4Var = new a4(editorPanelHolder, this);
        this.W = a4Var;
        this.V = new p1(this, this);
        this.f165775p0 = new a(this, this, true);
        a3 a3Var = new a3(this, this);
        this.f165792x0 = a3Var;
        q2 q2Var = new q2(this, this);
        this.f165780r1 = q2Var;
        q2Var.z(jVar);
        q2Var.z(nVar);
        i3 i3Var = new i3(this, this);
        this.f165795y0 = i3Var;
        g3 g3Var = new g3(this, this);
        this.f165770l1 = g3Var;
        y2 y2Var = new y2(this, this);
        this.f165776p1 = y2Var;
        q4 q4Var = new q4(this, this);
        this.f165778q1 = q4Var;
        d2 d2Var = new d2(this, this);
        this.f165782s1 = d2Var;
        getMultiPreviewPlugin().L(d2Var);
        Intent intent = activity.getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        gc4.l lVar = new gc4.l(this, intent);
        lVar.z(new h(this));
        lVar.z(new gc4.j(this));
        getPluginList().add(lVar);
        getMultiPreviewPlugin().L(nVar);
        getMultiPreviewPlugin().L(p4Var);
        getMultiPreviewPlugin().L(sVar);
        getMultiPreviewPlugin().f363149g.setOutsideTouckListener(new qb4.n(this));
        View viewFindViewById15 = findViewById(R.id.jvq);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f165784t1 = viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.jvr);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.f165786u1 = viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.kv_);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.f165790w1 = (PhotoMaskView) viewFindViewById17;
        getPluginList().add(nVar);
        getPluginList().add(p4Var);
        getPluginList().add(sVar);
        getPluginList().add(jVar);
        getPluginList().add(l2Var);
        getPluginList().add(qVar2);
        getPluginList().add(f4Var);
        getPluginList().add(getMultiPreviewPlugin());
        getPluginList().add(xVar);
        getPluginList().add(g0Var);
        getPluginList().add(p3Var);
        getPluginList().add(a4Var);
        getPluginList().add(a3Var);
        getPluginList().add(jVar2);
        getPluginList().add(i3Var);
        getPluginList().add(g3Var);
        getPluginList().add(y2Var);
        getPluginList().add(q4Var);
        getPluginList().add(q2Var);
        getPluginList().add(d2Var);
        int i16 = p.f261970b;
        int i17 = p.f261969a;
        float f16 = i16;
        float f17 = i17;
        float f18 = f16 / f17;
        float f19 = f16 / 2.18f;
        float f26 = 2;
        float f27 = (f17 - f19) / f26;
        float f28 = (f16 - f16) / f26;
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "initSafeArea, displaySize:[" + i17 + ", " + i16 + "], scale:" + f18 + ", safeAreaWidth:" + f19 + ", safeAreaFrameWidth:" + f27 + ", safeAreaHeight:" + f16 + ", safeAreaFrameHeight:" + f28, null);
        if (f18 <= 1.78f) {
            tVar.A(f19, f27);
            jVar.K(f19, f27);
        } else if (f18 >= 2.18f) {
            tVar.z(f19, f27);
            jVar.J(f16, f28);
        } else {
            tVar.A(f19, f27);
            tVar.z(f19, f27);
            jVar.K(f19, f27);
            jVar.J(f16, f28);
        }
    }

    public static /* synthetic */ void E(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, boolean z16, boolean z17, long j16, int i16, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recreateVideo");
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            j16 = -1;
        }
        multiVideoFullScreenPluginLayout.D(z16, z17, j16);
    }

    public static void J(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, boolean z16, boolean z17, long j16, int i16, Object obj) {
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
        if (!multiVideoFullScreenPluginLayout.H.f165662h || multiVideoFullScreenPluginLayout.f165798z1) {
            if (z16) {
                multiVideoFullScreenPluginLayout.D(true, z17, j16);
            } else {
                if (j16 != -1) {
                    multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().M(j16);
                }
                k0 multiPreviewPlugin = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin();
                VideoCompositionPlayView videoCompositionPlayView = multiPreviewPlugin.f363152m;
                if (videoCompositionPlayView != null) {
                    videoCompositionPlayView.i();
                }
                c0 c0Var = multiPreviewPlugin.I;
                c0Var.f165502b = 0L;
                c0Var.f165501a = 0;
                multiPreviewPlugin.f363147J = 0L;
                tb4.c0 c0Var2 = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().D;
                if (c0Var2 != null) {
                    c0Var2.resume();
                }
            }
            multiVideoFullScreenPluginLayout.f165780r1.B();
        }
    }

    private final void setupTemplateVideoPlugins(kb4.b bVar) {
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "setupTemplateVideoPlugins, template:" + bVar, null);
        this.f165776p1.setVisibility(4);
        this.f165770l1.setVisibility(0);
        x xVar = this.L;
        xVar.setVisibility(8);
        this.V.setVisibility(8);
        k kVar = this.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        kVar.onPause();
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "showTemplateEditPlugins", null);
        k kVar2 = this.f165789w;
        if (kVar2 == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        kVar2.setVisibility(8);
        c4 c4Var = this.f165787v;
        if (c4Var == null) {
            kotlin.jvm.internal.o.o("cropVideoPlugin");
            throw null;
        }
        c4Var.setVisibility(8);
        this.N.setVisibility(8);
        e1 e1Var = this.T;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("editCropPlugin");
            throw null;
        }
        e1Var.setVisibility(8);
        n1 n1Var = this.U;
        if (n1Var == null) {
            kotlin.jvm.internal.o.o("editMagicPlugin");
            throw null;
        }
        n1Var.setVisibility(8);
        xVar.setVisibility(8);
        s1 s1Var = this.M;
        if (s1Var == null) {
            kotlin.jvm.internal.o.o("editPencilPlugin");
            throw null;
        }
        s1Var.setVisibility(8);
        this.f165781s.setVisibility(8);
        r rVar = this.f165791x;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("captionPlugin");
            throw null;
        }
        rVar.setVisibility(8);
        m mVar = this.f165785u;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("addTextPlugin");
            throw null;
        }
        mVar.setVisibility(8);
        i iVar = this.f165783t;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("addEmojiPlugin");
            throw null;
        }
        iVar.setVisibility(8);
        this.f165778q1.getClass();
        yb4.j jVar = this.f165779r;
        jVar.f433642f.setVisibility(4);
        jVar.O(true);
        boolean z16 = this.f165798z1;
        this.f165798z1 = true;
        setBackgroundColor(this.J1);
        MultiEditCropOperationLayout multiEditCropOperationLayout = getMultiPreviewPlugin().f363149g;
        o oVar = o.f24220g;
        multiEditCropOperationLayout.setStyle(oVar);
        this.currentStyle = oVar;
        VideoCompositionPlayView videoCompositionPlayView = getMultiPreviewPlugin().f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.setVisibility(0);
        }
        this.H.f165669r = this.f165771m;
        RectF rectF = getMultiPreviewPlugin().f363154o;
        rectF.round(xh3.n.f423883d);
        getMultiPreviewPlugin().O(rectF);
        kotlinx.coroutines.l.d(h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new d0(this, bVar, z16, null), 2, null);
    }

    public final void A(f fVar, String[] strArr, ArrayList arrayList, ArrayList arrayList2, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, int i16) {
        h0 h0Var = new h0();
        Object obj = this.H.f165658d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        h0Var.f292782d = obj;
        if (this.K1) {
            kb4.g gVar = kb4.g.f288272a;
            HashMap map = kb4.g.f288278g;
            if (map.containsKey(obj)) {
                String str = (String) map.get(h0Var.f292782d);
                if (str == null) {
                    str = "";
                }
                if (w6.k(str)) {
                    m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "generateCropImage enable enhancement, use enhancement result image path:".concat(str), null);
                    h0Var.f292782d = str;
                }
            }
        }
        this.f165781s.C((String) h0Var.f292782d, new u(h0Var, i16, this, fVar, strArr, arrayList, arrayList2, captureDataManager$CaptureVideoNormalModel));
    }

    public final void B() {
        this.f165795y0.setVisibility(8);
        this.f165778q1.getClass();
        View view = this.f165784t1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f165786u1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "hideOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMultiPreviewPlugin().f363149g.setStyle(o.f24219f);
        this.L.setVisibility(4);
        if (qb4.o.f335345a[this.I1.ordinal()] == 1) {
            this.V.setVisibility(8);
            this.f165775p0.getClass();
        }
    }

    public final void C() {
        if (!this.H.f165662h || this.f165798z1) {
            VideoCompositionPlayView videoCompositionPlayView = getMultiPreviewPlugin().f363152m;
            if (videoCompositionPlayView != null) {
                videoCompositionPlayView.pause();
            }
            this.N.f363105h.recyclerView.e1();
            tb4.c0 c0Var = getMultiPreviewPlugin().D;
            if (c0Var != null) {
                c0Var.pause();
            }
            this.f165780r1.A();
        }
    }

    public final void D(boolean z16, boolean z17, long j16) throws Resources.NotFoundException {
        u0 u0Var = this.H;
        oh5.l lVarF = u0Var.f165671t.f();
        u0Var.c(u0Var.f165671t.m(), this.f165779r.f433642f.getAllTTSData());
        Number number = (Number) lVarF.f319907d;
        if (number.longValue() != -1) {
            Number number2 = (Number) lVarF.f319908e;
            if (number2.longValue() != -1) {
                u0Var.f165671t.s(number.longValue(), Math.min(number2.longValue(), u0Var.f165671t.g()));
            }
        }
        k0 multiPreviewPlugin = getMultiPreviewPlugin();
        k kVar = this.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        multiPreviewPlugin.J(kVar.B(), z16, z17, j16);
        q2 q2Var = this.f165780r1;
        if (z16) {
            q2Var.B();
        } else {
            q2Var.A();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout.F():void");
    }

    public final void G(long j16) {
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "reportEdit20741Image, isVideoEnhancementEnable:" + this.K1, null);
        long j17 = this.A1 ? 1L : 4L;
        mb4.i iVar = new mb4.i();
        ArrayList arrayListE = this.f165779r.E();
        MultiMediaEditResultStruct multiMediaEditResultStruct = iVar.f303795a;
        multiMediaEditResultStruct.f56416d = multiMediaEditResultStruct.b("EditId", this.D1, true);
        iVar.f303795a.f56426n = w4.d(getContext());
        MultiMediaEditResultStruct multiMediaEditResultStruct2 = iVar.f303795a;
        multiMediaEditResultStruct2.f56430r = 2;
        multiMediaEditResultStruct2.f56419g = this.H.f165658d.size();
        iVar.f303795a.f56423k = j17;
        iVar.c(arrayListE);
        MultiMediaEditResultStruct multiMediaEditResultStruct3 = iVar.f303795a;
        multiMediaEditResultStruct3.f56422j = j16;
        multiMediaEditResultStruct3.f56425m = this.K1 ? 1L : 0L;
        y(multiMediaEditResultStruct3);
        iVar.a();
    }

    public final void H(boolean z16) {
        long j16;
        FinderPostPagePreviewStruct finderPostPagePreviewStruct = pb4.b.f326500a;
        FinderPostPagePreviewStruct finderPostPagePreviewStruct2 = pb4.b.f326500a;
        finderPostPagePreviewStruct2.f54704d = finderPostPagePreviewStruct2.b("PostId", this.C1, true);
        finderPostPagePreviewStruct2.f54705e = finderPostPagePreviewStruct2.b("EditId", this.D1, true);
        int i16 = 0;
        finderPostPagePreviewStruct2.f54706f = 0;
        u0 u0Var = this.H;
        if (u0Var.f165662h) {
            ArrayList arrayList = this.E1;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if ((((GalleryItem$MediaItem) it.next()) instanceof GalleryItem$ImageMediaItem) && (i16 = i16 + 1) < 0) {
                        ph5.c0.o();
                        throw null;
                    }
                }
            }
            j16 = i16;
        } else {
            j16 = 0;
        }
        finderPostPagePreviewStruct2.f54707g = j16;
        finderPostPagePreviewStruct2.f54708h = u0Var.f165662h ? 0L : u0Var.f165671t.g();
        finderPostPagePreviewStruct2.f54709i = z16 ? 2L : 1L;
        finderPostPagePreviewStruct2.f54710j = 1L;
        finderPostPagePreviewStruct2.k();
    }

    public final void I() {
        i1 i1Var = this.H.f165675x;
        if (i1Var != null) {
            f4 f4Var = this.N;
            int i16 = this.V.f363255i;
            l65.j jVar = i1Var.f165556l;
            f4Var.z(i16, jVar.f296189d, jVar.f296190e);
            getMultiPreviewPlugin().N(jVar.f296189d, jVar.f296190e);
            getMultiPreviewPlugin().M(jVar.f296189d);
        }
    }

    public final void K() {
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "setupNormalVideoPlugins", null);
        k0 multiPreviewPlugin = getMultiPreviewPlugin();
        u0 u0Var = this.H;
        multiPreviewPlugin.O(u0Var.f165667p);
        this.f165776p1.setVisibility(0);
        this.f165770l1.setVisibility(8);
        N();
        yb4.j jVar = this.f165779r;
        jVar.f433642f.setVisibility(0);
        jVar.O(true);
        this.N.f363105h.D = false;
        this.f165798z1 = false;
        u0Var.f165669r = this.f165771m;
        kotlinx.coroutines.l.d(h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new qb4.c0(this, null), 2, null);
    }

    public final void L() {
        ArrayList arrayList;
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "showImageEditPlugins", null);
        this.L.setVisibility(0);
        s1 s1Var = this.M;
        if (s1Var == null) {
            kotlin.jvm.internal.o.o("editPencilPlugin");
            throw null;
        }
        s1Var.setVisibility(0);
        this.f165781s.setVisibility(0);
        b bVar = this.G;
        if (bVar != null && (arrayList = bVar.f231933k) != null) {
            arrayList.add(((GalleryItem$MediaItem) this.E1.get(0)).f130043d);
        }
        k kVar = this.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        kVar.setVisibility(8);
        c4 c4Var = this.f165787v;
        if (c4Var == null) {
            kotlin.jvm.internal.o.o("cropVideoPlugin");
            throw null;
        }
        c4Var.setVisibility(8);
        this.N.setVisibility(8);
        e1 e1Var = this.T;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("editCropPlugin");
            throw null;
        }
        e1Var.setVisibility(8);
        n1 n1Var = this.U;
        if (n1Var == null) {
            kotlin.jvm.internal.o.o("editMagicPlugin");
            throw null;
        }
        n1Var.setVisibility(8);
        r rVar = this.f165791x;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("captionPlugin");
            throw null;
        }
        rVar.setVisibility(8);
        m mVar = this.f165785u;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("addTextPlugin");
            throw null;
        }
        mVar.setVisibility(0);
        i iVar = this.f165783t;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("addEmojiPlugin");
            throw null;
        }
        iVar.setVisibility(0);
        this.f165778q1.getClass();
        if (!v0.b() || this.f165767J) {
            k kVar2 = this.f165789w;
            if (kVar2 != null) {
                kVar2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
        }
        k kVar3 = this.f165789w;
        if (kVar3 != null) {
            kVar3.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
    }

    public final void M() {
        if (this.B1) {
            return;
        }
        View view = this.f165788v1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        u0 u0Var = this.H;
        if (u0Var.f165662h && !this.f165798z1) {
            this.L.setVisibility(0);
        }
        boolean z16 = u0Var.f165662h;
        f4 f4Var = this.N;
        if (!z16) {
            f4Var.setVisibility(0);
        } else if (v0.b() && !this.f165767J) {
            k kVar = this.f165789w;
            if (kVar == null) {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
            kVar.setVisibility(0);
        }
        if (qb4.o.f335345a[this.I1.ordinal()] == 1) {
            this.V.setVisibility(0);
            f4Var.setVisibility(0);
            return;
        }
        getMultiPreviewPlugin().f363149g.setStyle(this.currentStyle);
        View view2 = this.f165786u1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f165784t1;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "showOperation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f165798z1) {
            return;
        }
        this.f165778q1.getClass();
    }

    public final void N() {
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "showVideoEditPlugins", null);
        k kVar = this.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        kVar.setVisibility(0);
        c4 c4Var = this.f165787v;
        if (c4Var == null) {
            kotlin.jvm.internal.o.o("cropVideoPlugin");
            throw null;
        }
        c4Var.setVisibility(0);
        this.N.setVisibility(0);
        e1 e1Var = this.T;
        if (e1Var == null) {
            kotlin.jvm.internal.o.o("editCropPlugin");
            throw null;
        }
        e1Var.setVisibility(0);
        n1 n1Var = this.U;
        if (n1Var == null) {
            kotlin.jvm.internal.o.o("editMagicPlugin");
            throw null;
        }
        n1Var.setVisibility(0);
        this.L.setVisibility(8);
        s1 s1Var = this.M;
        if (s1Var == null) {
            kotlin.jvm.internal.o.o("editPencilPlugin");
            throw null;
        }
        s1Var.setVisibility(8);
        this.f165781s.setVisibility(8);
        r rVar = this.f165791x;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("captionPlugin");
            throw null;
        }
        rVar.setVisibility(0);
        m mVar = this.f165785u;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("addTextPlugin");
            throw null;
        }
        mVar.setVisibility(0);
        i iVar = this.f165783t;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("addEmojiPlugin");
            throw null;
        }
        iVar.setVisibility(0);
        this.f165778q1.getClass();
    }

    public final void O() throws Throwable {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        b0 b0Var = b0.f165476a;
        m2.j("MicroMsg.FinderVideoShell", "markPressEditFinish", null);
        if (b0.f165484i <= 0) {
            boolean z16 = x8.f182599a;
            b0.f165484i = SystemClock.elapsedRealtime();
        }
        this.B.A(R.string.k8s, false);
        RecordConfigProvider recordConfigProvider = this.F;
        kotlin.jvm.internal.o.d(recordConfigProvider);
        String str = recordConfigProvider.B;
        this.G1.f437075a.f56409t = 2L;
        F();
        pb4.a.a(pb4.a.f326499a, 101, 1, System.currentTimeMillis() - this.L1, 1, null, null, null, 112, null);
        qb4.k0 k0Var = new qb4.k0(this, str);
        e eVar = e.f247261c;
        int i16 = eVar.f247263b.getInt("SOUND_TRACK_TYPE", 0);
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "startMux: currentSoundTrackType=" + i16, null);
        if (i16 <= 0) {
            eVar.e(0);
        }
        k kVar = this.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        AudioCacheInfo audioCacheInfo = kVar.f335321r;
        Bundle bundle5 = eVar.f247263b;
        if (audioCacheInfo != null) {
            if (audioCacheInfo.f146507s) {
                b bVar = this.G;
                bundle5.putString("ORIGIN_MUSIC_ID", (bVar == null || (bundle4 = bVar.f231936n) == null) ? null : bundle4.getString("KEY_ORIGIN_MUSIC_ID"));
                b bVar2 = this.G;
                bundle5.putString("ORIGIN_MUSIC_PATH", (bVar2 == null || (bundle3 = bVar2.f231936n) == null) ? null : bundle3.getString("KEY_ORIGIN_MUSIC_PATH"));
                b bVar3 = this.G;
                bundle5.putByteArray("ORIGIN_MUSIC_INFO", (bVar3 == null || (bundle2 = bVar3.f231936n) == null) ? null : bundle2.getByteArray("KEY_ORIGIN_MUSIC_INFO"));
            } else if (audioCacheInfo.f146513y == null) {
                bundle5.putByteArray("MEDIA_EXTRA_MUSIC", audioCacheInfo.f146495d.toByteArray());
            }
            m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "startMux: soundTrackType=" + audioCacheInfo.f146504p, null);
            eVar.e(audioCacheInfo.f146504p);
        }
        b bVar4 = this.G;
        bundle5.putString("ORIGIN_BGM_URL", (bVar4 == null || (bundle = bVar4.f231936n) == null) ? null : bundle.getString("KEY_ORIGIN_BGM_URL"));
        k kVar2 = this.f165789w;
        if (kVar2 == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        bundle5.putBoolean("MEDIA_IS_MUTE", kVar2.B() || this.I);
        if (this.f165789w == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        bundle5.putBoolean("MUSIC_IS_MUTE", !r6.A().getWithMusic());
        u0 u0Var = this.H;
        if (u0Var.f165662h) {
            if (!(this.f165795y0.f363137h.getSelectedTabPosition() == 1)) {
                n0 n0Var = new n0();
                n0Var.a(this.f165777q);
                n0Var.f428719d = this.f165773o;
                n0Var.f428720e = this.f165772n;
                n0Var.f428721f = 100;
                f fVar = new f(n0Var);
                String[] strArr = new String[u0Var.f165658d.size()];
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Boolean bool = Boolean.TRUE;
                yi3.h hVar = yi3.h.f437076a;
                CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, str, "", 0L, bool, hVar.l());
                k kVar3 = this.f165789w;
                if (kVar3 == null) {
                    kotlin.jvm.internal.o.o("addMusicPlugin");
                    throw null;
                }
                AudioCacheInfo audioCacheInfo2 = kVar3.f335321r;
                if ((audioCacheInfo2 != null ? audioCacheInfo2.f146513y : null) != null) {
                    h1 h1Var = h1.f270361b;
                    kotlin.jvm.internal.o.d(audioCacheInfo2);
                    h1Var.c(audioCacheInfo2, new qb4.g0(this, fVar, strArr, arrayList, arrayList2, captureDataManager$CaptureVideoNormalModel));
                    return;
                } else {
                    eVar.d(true, hVar.l());
                    G(1L);
                    A(fVar, strArr, arrayList, arrayList2, captureDataManager$CaptureVideoNormalModel, 0);
                    return;
                }
            }
        }
        C();
        k kVar4 = this.f165789w;
        if (kVar4 == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        AudioCacheInfo audioCacheInfo3 = kVar4.f335321r;
        if (audioCacheInfo3 != null) {
            h1.f270361b.c(audioCacheInfo3, new i0(this, k0Var));
        } else {
            z(null, k0Var);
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

    /* JADX WARN: Removed duplicated region for block: B:143:0x047f  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(uh3.y r25, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout.k(uh3.y, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ui3.z
    public void l(ui3.y status, Bundle bundle) throws Throwable {
        ui3.y yVar;
        String str;
        GalleryItem$MediaItem galleryItem$MediaItem;
        int i16;
        d dVar;
        EmojiInfo emojiInfo;
        p1 p1Var;
        a aVar;
        String string;
        ra5.y yVarH;
        String string2;
        kotlin.jvm.internal.o.g(status, "status");
        ui3.y yVar2 = ui3.y.f373209d;
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "statusChange " + status + "  param:" + bundle, null);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 20) {
            yVar = status;
            if (bundle != null) {
                bundle.getInt("EDIT_FILTER_INDEX_INT", -1);
                bundle.getFloat("EDIT_FILTER_COLOR_WEIGHT_FLOAT", 0.0f);
                bundle.getString("EDIT_FILTER_COLOR_PATH_STRING");
                com.tencent.mm.plugin.vlog.model.h1 h1Var = getMultiPreviewPlugin().f363153n;
            }
        } else if (iOrdinal == 32) {
            yVar = status;
            onBackPress();
        } else if (iOrdinal != 45) {
            d2 d2Var = this.f165782s1;
            if (iOrdinal != 69) {
                x xVar = this.L;
                if (iOrdinal != 75) {
                    String str2 = "";
                    yb4.j jVar = this.f165779r;
                    if (iOrdinal != 55) {
                        n nVar = this.Q;
                        q2 q2Var = this.f165780r1;
                        u0 u0Var = this.H;
                        if (iOrdinal != 56) {
                            switch (iOrdinal) {
                                case 35:
                                case 36:
                                case 37:
                                    if (status == ui3.y.F) {
                                        C();
                                    }
                                    B();
                                    yVar = status;
                                    break;
                                case 38:
                                    if (bundle != null) {
                                        getMultiPreviewPlugin().M(bundle.getInt("EDIT_CROP_VIDEO_CURRENT_TIME_INT"));
                                    }
                                    yVar = status;
                                    break;
                                case 39:
                                    i iVar = this.f165783t;
                                    if (iVar == null) {
                                        kotlin.jvm.internal.o.o("addEmojiPlugin");
                                        throw null;
                                    }
                                    iVar.B();
                                    yVar = status;
                                    break;
                                case 40:
                                    if (bundle != null) {
                                        jVar.getClass();
                                        CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                                        int i17 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                                        int i18 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                                        String string3 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                                        kotlin.jvm.internal.o.d(string3);
                                        a0 a0Var = new a0(charSequence, i17, i18, string3, 0, null, 48, null);
                                        a0Var.f290589e = this.E;
                                        yb4.j jVar2 = this.f165779r;
                                        i1 i1Var = u0Var.f165675x;
                                        String str3 = this.D;
                                        k0 multiPreviewPlugin = getMultiPreviewPlugin();
                                        multiPreviewPlugin.A();
                                        VideoCompositionPlayView videoCompositionPlayView = multiPreviewPlugin.f363152m;
                                        kotlin.jvm.internal.o.d(videoCompositionPlayView);
                                        jVar2.z(a0Var, i1Var, str3, videoCompositionPlayView.getPosition());
                                        J(this, false, false, 0L, 7, null);
                                    }
                                    yVar = status;
                                    break;
                                case 41:
                                    m mVar = this.f165785u;
                                    if (mVar == null) {
                                        kotlin.jvm.internal.o.o("addTextPlugin");
                                        throw null;
                                    }
                                    mVar.f290130h.performClick();
                                    yVar = status;
                                    break;
                                default:
                                    f4 f4Var = this.N;
                                    switch (iOrdinal) {
                                        case 48:
                                            B();
                                            f4Var.setVisibility(4);
                                            yVar = status;
                                            break;
                                        case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                                            yVar = status;
                                            break;
                                        case 50:
                                            C();
                                            yVar = status;
                                            break;
                                        case 51:
                                            C();
                                            B();
                                            yVar = status;
                                            break;
                                        case 52:
                                            M();
                                            kj3.a aVar2 = jVar.f433643g;
                                            if (aVar2 != null) {
                                                jVar.Q(aVar2);
                                            }
                                            yVar = status;
                                            break;
                                        case 53:
                                            if (bundle != null) {
                                                Boolean.valueOf(bundle.getBoolean("PARAM_EDIT_ORIGIN_VOICE_MUTE_BOOLEAN")).booleanValue();
                                                J(this, true, true, 0L, 4, null);
                                            }
                                            yVar = status;
                                            break;
                                        default:
                                            switch (iOrdinal) {
                                                case 60:
                                                    C();
                                                    yVar = status;
                                                    break;
                                                case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                                                    boolean z16 = bundle != null ? bundle.getBoolean("PARAM_1_BOOLEAN", false) : false;
                                                    if (z16 || (!z16 && q2Var.f363286m)) {
                                                        J(this, false, false, 0L, 7, null);
                                                    }
                                                    yVar = status;
                                                    break;
                                                case 62:
                                                    b bVar = this.G;
                                                    if (bVar != null) {
                                                        RecordConfigProvider recordConfigProvider = this.F;
                                                        if (bVar.f231927e - bVar.f231926d > (recordConfigProvider != null ? recordConfigProvider.f146471w : 10000) + 250) {
                                                            Context context = getContext();
                                                            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                                                            ((Activity) context).setResult(3000);
                                                            Context context2 = getContext();
                                                            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                                                            ((Activity) context2).finish();
                                                            return;
                                                        }
                                                        jVar.f433642f.setEnableTouch(true);
                                                        yi3.h.f437076a.n("KEY_EXIT_CROP_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
                                                    }
                                                    yVar = status;
                                                    break;
                                                case 63:
                                                    k kVar = this.f165789w;
                                                    if (kVar == null) {
                                                        kotlin.jvm.internal.o.o("addMusicPlugin");
                                                        throw null;
                                                    }
                                                    kVar.z();
                                                    jVar.f433642f.setEnableTouch(true);
                                                    yi3.h.f437076a.n("KEY_EXIT_CROP_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
                                                    yVar = status;
                                                    break;
                                                case 64:
                                                    if (d2Var.f363071p) {
                                                        d2Var.A(false);
                                                    } else {
                                                        O();
                                                    }
                                                    yVar = status;
                                                    break;
                                                case 65:
                                                    O();
                                                    yVar = status;
                                                    break;
                                                case 66:
                                                    if ((bundle == null || bundle.getBoolean("PARAM_VIDEO_NEED_CROP")) ? false : true) {
                                                        k kVar2 = this.f165789w;
                                                        if (kVar2 == null) {
                                                            kotlin.jvm.internal.o.o("addMusicPlugin");
                                                            throw null;
                                                        }
                                                        kVar2.z();
                                                    }
                                                    this.B.z();
                                                    Context context3 = getContext();
                                                    kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
                                                    ((ViewGroup) ((Activity) context3).getWindow().getDecorView().findViewById(android.R.id.content)).setAlpha(1.0f);
                                                    if (!(this.P.f363261f.getVisibility() == 0)) {
                                                        M();
                                                    }
                                                    this.f165795y0.z(true);
                                                    d2Var.D();
                                                    b0 b0Var = b0.f165476a;
                                                    m2.j("MicroMsg.FinderVideoShell", "markFirstFrameShow", null);
                                                    if (b0.f165483h <= 0) {
                                                        boolean z17 = x8.f182599a;
                                                        b0.f165483h = SystemClock.elapsedRealtime();
                                                    }
                                                    yVar = status;
                                                    break;
                                                case 67:
                                                    if (bundle != null) {
                                                        int i19 = bundle.getInt("PARAM_DELETE_VIEW_TYPE_INT");
                                                        jk3.j jVar3 = jk3.j.f280647d;
                                                        if (i19 == 4) {
                                                            k kVar3 = this.f165789w;
                                                            if (kVar3 == null) {
                                                                kotlin.jvm.internal.o.o("addMusicPlugin");
                                                                throw null;
                                                            }
                                                            kVar3.C();
                                                        } else if (i19 == 6) {
                                                            r rVar = this.f165791x;
                                                            if (rVar == null) {
                                                                kotlin.jvm.internal.o.o("captionPlugin");
                                                                throw null;
                                                            }
                                                            rVar.B(0);
                                                        } else if (i19 == 7) {
                                                            r rVar2 = this.f165791x;
                                                            if (rVar2 == null) {
                                                                kotlin.jvm.internal.o.o("captionPlugin");
                                                                throw null;
                                                            }
                                                            rVar2.B(1);
                                                        }
                                                    }
                                                    J(this, true, false, 0L, 6, null);
                                                    yVar = status;
                                                    break;
                                                default:
                                                    l2 l2Var = this.f165781s;
                                                    switch (iOrdinal) {
                                                        case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                                                        case m51.u.CTRL_INDEX /* 78 */:
                                                            yVar = status;
                                                            break;
                                                        case 79:
                                                            this.B1 = false;
                                                            M();
                                                            xVar.setVisibility(0);
                                                            l2Var.reset();
                                                            yVar = status;
                                                            break;
                                                        case 80:
                                                            l2Var.D();
                                                            yVar = status;
                                                            break;
                                                        case 81:
                                                            l2Var.A();
                                                            yVar = status;
                                                            break;
                                                        case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                                                            l2Var.reset();
                                                            if (bundle != null) {
                                                                l2Var.B(bundle.getInt("EDIT_PHOTO_DOODLE_PENCIL_INDEX_INT"));
                                                            }
                                                            yVar = status;
                                                            break;
                                                        case 83:
                                                            l2Var.E();
                                                            yVar = status;
                                                            break;
                                                        default:
                                                            p1 p1Var2 = this.V;
                                                            a aVar3 = this.f165775p0;
                                                            switch (iOrdinal) {
                                                                case 98:
                                                                    if (bundle != null && (galleryItem$MediaItem = (GalleryItem$MediaItem) bundle.getParcelable("PARAM_VLOG_MULTI_IMAGE_SELECT_VALUE")) != null) {
                                                                        this.S.a("start", "select first image");
                                                                        s1 s1Var = this.M;
                                                                        if (s1Var == null) {
                                                                            kotlin.jvm.internal.o.o("editPencilPlugin");
                                                                            throw null;
                                                                        }
                                                                        s1Var.reset();
                                                                        l2Var.reset();
                                                                        l2Var.f363174f.post(new g2(new l0(this, galleryItem$MediaItem)));
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 99:
                                                                    if (bundle != null && (i16 = bundle.getInt("EDIT_VLOG_SELECT_TRACK", -1)) >= 0) {
                                                                        this.I1 = l.f335335e;
                                                                        i1 i1Var2 = (i1) ph5.n0.Y(u0Var.f165671t.m(), i16);
                                                                        if (i1Var2 != null && p1Var2.f363255i != i16) {
                                                                            B();
                                                                            u0Var.f165675x = i1Var2;
                                                                            long jMax = Math.max(u0Var.f165671t.j(), i1Var2.f165556l.f296189d);
                                                                            getMultiPreviewPlugin().N(jMax, Math.min(u0Var.f165671t.h(), i1Var2.f165556l.f296190e));
                                                                            getMultiPreviewPlugin().M(jMax);
                                                                            p1Var2.f363255i = i16;
                                                                            p1Var2.setVisibility(0);
                                                                            aVar3.f443369g = i16;
                                                                        }
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 100:
                                                                    this.E = true;
                                                                    if (bundle != null) {
                                                                        if (bundle.getBoolean("EDIT_VLOG_TRACK_CROP_CHANGE")) {
                                                                            u0Var.f165671t.s(bundle.getLong("EDIT_VLOG_TRACK_CROP_START"), bundle.getLong("EDIT_VLOG_TRAKC_CROP_END"));
                                                                            k0 multiPreviewPlugin2 = getMultiPreviewPlugin();
                                                                            k kVar4 = this.f165789w;
                                                                            if (kVar4 == null) {
                                                                                kotlin.jvm.internal.o.o("addMusicPlugin");
                                                                                throw null;
                                                                            }
                                                                            multiPreviewPlugin2.I(kVar4.B());
                                                                        } else {
                                                                            M();
                                                                            getMultiPreviewPlugin().E = 0L;
                                                                            getMultiPreviewPlugin().getClass();
                                                                            boolean z18 = bundle.getBoolean("EDIT_VLOG_TRACK_CROP_CONFIRM");
                                                                            int i26 = bundle.getInt("EDIT_TRACK_DURATION_CUT_COUNT");
                                                                            int i27 = bundle.getInt("EDIT_TRACK_DURATION_SCROLL_COUNT");
                                                                            long j16 = bundle.getLong("EDIT_VLOG_TRACK_CROP_START");
                                                                            long j17 = bundle.getLong("EDIT_VLOG_TRAKC_CROP_END");
                                                                            i1 i1Var3 = u0Var.f165675x;
                                                                            long j18 = i1Var3 != null ? i1Var3.f165556l.f296189d : 0L;
                                                                            this.H.j(z18, j16, j17, i26, i27, this.I1 == l.f335334d);
                                                                            jVar.f433642f.setSegmentOffset(0L);
                                                                            J(this, true, false, j18, 2, null);
                                                                            if (this.I1 == l.f335335e) {
                                                                                I();
                                                                            }
                                                                        }
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 101:
                                                                    if (bundle != null) {
                                                                        M();
                                                                        if (bundle.getBoolean("EDIT_VLOG_TRACK_CROP_CONFIRM")) {
                                                                            com.tencent.mm.plugin.vlog.model.h1 h1Var2 = u0Var.f165671t;
                                                                            nVar.C(h1Var2, false);
                                                                            u0Var.a(h1Var2, true);
                                                                        } else {
                                                                            com.tencent.mm.plugin.vlog.model.h1 h1Var3 = u0Var.f165671t;
                                                                            nVar.C(h1Var3, true);
                                                                            u0Var.a(h1Var3, true);
                                                                        }
                                                                        k0 multiPreviewPlugin3 = getMultiPreviewPlugin();
                                                                        k kVar5 = this.f165789w;
                                                                        if (kVar5 == null) {
                                                                            kotlin.jvm.internal.o.o("addMusicPlugin");
                                                                            throw null;
                                                                        }
                                                                        multiPreviewPlugin3.I(kVar5.B());
                                                                        q2Var.B();
                                                                        q2Var.f363286m = q2Var.f363285i;
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 102:
                                                                case 103:
                                                                    if (bundle != null) {
                                                                        int i28 = bundle.getInt("EDIT_COMPOSITION_TRACK_INDEX");
                                                                        boolean z19 = bundle.getBoolean("EDIT_COMPOSITION_LEFT");
                                                                        this.H.g(i28, bundle.getLong("EDIT_VLOG_TRACK_CROP_START"), bundle.getLong("EDIT_VLOG_TRAKC_CROP_END"));
                                                                        i1 i1Var4 = (i1) u0Var.f165671t.f165526c.get(i28);
                                                                        E(this, false, false, z19 ? i1Var4.f165556l.f296189d : i1Var4.f165556l.f296190e, 2, null);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 104:
                                                                    if (bundle != null) {
                                                                        int i29 = bundle.getInt("EDIT_VLOG_SELECT_TRACK", -1);
                                                                        i1 i1Var5 = (i1) ph5.n0.Y(u0Var.f165671t.m(), i29);
                                                                        if (i1Var5 != null) {
                                                                            k0 multiPreviewPlugin4 = getMultiPreviewPlugin();
                                                                            l65.j jVar4 = i1Var5.f165556l;
                                                                            multiPreviewPlugin4.E = jVar4.f296189d;
                                                                            f4Var.setVisibility(4);
                                                                            jVar.f433642f.setSegmentOffset(jVar4.f296189d);
                                                                            long j19 = ((Number) u0Var.f165671t.f().f319908e).longValue() != -1 ? jVar4.f296191f + ((long) ((r3 - jVar4.f296189d) * jVar4.f296193h)) : Database.DictDefaultMatchValue;
                                                                            u0Var.e(i29);
                                                                            this.P.z().setEnableLengthEdit(!u0Var.p());
                                                                            p4 p4Var = this.P;
                                                                            i1 i1Var6 = u0Var.f165675x;
                                                                            kotlin.jvm.internal.o.d(i1Var6);
                                                                            p4.A(p4Var, i1Var6, false, j19, 2, null);
                                                                            k0 multiPreviewPlugin5 = getMultiPreviewPlugin();
                                                                            k kVar6 = this.f165789w;
                                                                            if (kVar6 == null) {
                                                                                kotlin.jvm.internal.o.o("addMusicPlugin");
                                                                                throw null;
                                                                            }
                                                                            multiPreviewPlugin5.I(kVar6.B());
                                                                            q2Var.B();
                                                                        }
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 105:
                                                                    B();
                                                                    boolean z26 = !u0Var.p();
                                                                    s sVar = this.R;
                                                                    sVar.z().setEnableLengthEdit(z26);
                                                                    kj3.a aVar4 = jVar.f433643g;
                                                                    sVar.f422263t = aVar4;
                                                                    if (aVar4 != null && (dVar = aVar4.f290587c) != null) {
                                                                        getMultiPreviewPlugin().N(dVar.c(), dVar.b());
                                                                    }
                                                                    sVar.A(u0Var.f165671t);
                                                                    J(this, false, false, 0L, 7, null);
                                                                    yVar = status;
                                                                    break;
                                                                case 106:
                                                                    M();
                                                                    kj3.a aVar5 = jVar.f433643g;
                                                                    kj3.y yVar3 = aVar5 instanceof kj3.y ? (kj3.y) aVar5 : null;
                                                                    if (yVar3 != null) {
                                                                        kb4.g gVar = kb4.g.f288272a;
                                                                        EffectManager effectManager = kb4.g.f288277f;
                                                                        kotlin.jvm.internal.o.d(effectManager);
                                                                        ra5.y yVarL = effectManager.l(yVar3.f290693h);
                                                                        if (yVarL != null) {
                                                                            yVarL.b(yVar3.f290587c.c(), yVar3.f290587c.b());
                                                                        }
                                                                    }
                                                                    jVar.N(false);
                                                                    if (bundle != null) {
                                                                        J(this, true, false, bundle.getLong("PARAM_1_LONG"), 2, null);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 107:
                                                                    k0 multiPreviewPlugin6 = getMultiPreviewPlugin();
                                                                    i1 i1Var7 = (i1) ph5.n0.Y(u0Var.f165671t.f165526c, aVar3.f443369g);
                                                                    multiPreviewPlugin6.E = i1Var7 != null ? i1Var7.f165556l.f296189d : 0L;
                                                                    u0Var.e(aVar3.f443369g);
                                                                    i1 i1Var8 = u0Var.f165675x;
                                                                    kotlin.jvm.internal.o.d(i1Var8);
                                                                    this.W.z(i1Var8.f165556l.f296193h);
                                                                    this.W.f363026f.setShow(true);
                                                                    yVar = status;
                                                                    break;
                                                                case 108:
                                                                    if (bundle != null) {
                                                                        long j26 = bundle.getLong("EDIT_CROP_VLOG_LENGTH_START_TIME_LONG");
                                                                        long j27 = bundle.getLong("EDIT_CROP_VLOG_LENGTH_END_TIME_LONG");
                                                                        long j28 = bundle.getLong("EDIT_CROP_VLOG_SEEKTIME_LONG");
                                                                        if (bundle.getBoolean("EDIT_CROP_VLOG_ON_UP_BOOLEAN")) {
                                                                            J(this, true, true, 0L, 4, null);
                                                                        } else {
                                                                            C();
                                                                            getMultiPreviewPlugin().M(j28);
                                                                        }
                                                                        getMultiPreviewPlugin().N(j26, j27);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 109:
                                                                    if (bundle != null && (emojiInfo = (EmojiInfo) bundle.getParcelable("PARAM_EDIT_EMOJI_INFO")) != null) {
                                                                        yb4.j jVar5 = this.f165779r;
                                                                        kj3.j jVar6 = new kj3.j(emojiInfo, null, null, 6, null);
                                                                        jVar6.f290589e = this.E;
                                                                        yb4.j.A(jVar5, jVar6, u0Var.f165675x, this.D, 0L, 8, null);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 110:
                                                                    if (bundle != null) {
                                                                        f4Var.setVisibility(4);
                                                                        u0Var.r(bundle.getFloat("EDIT_TRACK_DURATION_SCALE", 1.0f));
                                                                        k0 multiPreviewPlugin7 = getMultiPreviewPlugin();
                                                                        k kVar7 = this.f165789w;
                                                                        if (kVar7 == null) {
                                                                            kotlin.jvm.internal.o.o("addMusicPlugin");
                                                                            throw null;
                                                                        }
                                                                        multiPreviewPlugin7.I(kVar7.B());
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 111:
                                                                    if (bundle != null) {
                                                                        u0Var.r(bundle.getFloat("EDIT_TRACK_DURATION_SCALE", 1.0f));
                                                                        M();
                                                                        getMultiPreviewPlugin().E = 0L;
                                                                        getMultiPreviewPlugin().getClass();
                                                                        i1 i1Var9 = u0Var.f165675x;
                                                                        long j29 = i1Var9 != null ? i1Var9.f165556l.f296189d : 0L;
                                                                        this.H.j(true, (30 & 2) != 0 ? -1L : 0L, (30 & 4) == 0 ? 0L : -1L, (30 & 8) != 0 ? 0 : 0, (30 & 16) == 0 ? 0 : 0, (30 & 32) != 0);
                                                                        J(this, true, false, j29, 2, null);
                                                                        I();
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 112:
                                                                    if (bundle != null) {
                                                                        if (bundle.getBoolean("EDIT_FILTER_SHOW")) {
                                                                            B();
                                                                        } else {
                                                                            M();
                                                                        }
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 113:
                                                                    if (bundle != null) {
                                                                        kj3.e eVar = bundle.getInt("PARAM_1_INT") == 0 ? kj3.e.f290628m : kj3.e.f290629n;
                                                                        byte[] byteArray = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                        kotlin.jvm.internal.o.d(byteArray);
                                                                        yb4.j.A(this.f165779r, new kj3.d(eVar, byteArray), u0Var.f165675x, this.D, 0L, 8, null);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 114:
                                                                    if (bundle != null && bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                                                        r rVar3 = this.f165791x;
                                                                        if (rVar3 == null) {
                                                                            kotlin.jvm.internal.o.o("captionPlugin");
                                                                            throw null;
                                                                        }
                                                                        rVar3.f371975y++;
                                                                        C();
                                                                        int i36 = bundle.getInt("PARAM_EDIT_TEXT_COLOR", 0);
                                                                        int i37 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT", 0);
                                                                        String string4 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                                                                        m mVar2 = this.f165785u;
                                                                        if (mVar2 == null) {
                                                                            kotlin.jvm.internal.o.o("addTextPlugin");
                                                                            throw null;
                                                                        }
                                                                        byte[] byteArray2 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                        kotlin.jvm.internal.o.d(byteArray2);
                                                                        mVar2.B(byteArray2, i36, i37, string4);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 115:
                                                                    if (bundle != null && bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                                                        C();
                                                                        B();
                                                                        r rVar4 = this.f165791x;
                                                                        if (rVar4 == null) {
                                                                            kotlin.jvm.internal.o.o("captionPlugin");
                                                                            throw null;
                                                                        }
                                                                        byte[] byteArray3 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                        kotlin.jvm.internal.o.d(byteArray3);
                                                                        rVar4.H(byteArray3);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 116:
                                                                    if (bundle != null) {
                                                                        if (bundle.getByteArray("PARAM_1_BYTEARRAY") != null) {
                                                                            int i38 = bundle.getInt("PARAM_EDIT_TEXT_COLOR", 0);
                                                                            int i39 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT", 0);
                                                                            String string5 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                                                                            r rVar5 = this.f165791x;
                                                                            if (rVar5 == null) {
                                                                                kotlin.jvm.internal.o.o("captionPlugin");
                                                                                throw null;
                                                                            }
                                                                            byte[] byteArray4 = bundle.getByteArray("PARAM_1_BYTEARRAY");
                                                                            kotlin.jvm.internal.o.d(byteArray4);
                                                                            rVar5.J(byteArray4, i38, i39, string5);
                                                                        }
                                                                        if (bundle.getLong("PARAM_1_LONG", -1L) >= 0) {
                                                                            J(this, false, false, bundle.getLong("PARAM_1_LONG"), 3, null);
                                                                        }
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 117:
                                                                    if (bundle != null) {
                                                                        kj3.e eVar2 = bundle.getInt("PARAM_1_INT") == 1 ? kj3.e.f290629n : kj3.e.f290628m;
                                                                        jVar.getClass();
                                                                        jVar.f433642f.n(eVar2);
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                case 118:
                                                                    J(this, false, false, 0L, 7, null);
                                                                    jVar.f433642f.r();
                                                                    yVar = status;
                                                                    break;
                                                                case 119:
                                                                    this.I1 = l.f335334d;
                                                                    M();
                                                                    if (!u0Var.f165662h || this.f165798z1) {
                                                                        com.tencent.mm.plugin.vlog.model.h1 h1Var4 = u0Var.f165671t;
                                                                        getMultiPreviewPlugin().N(h1Var4.j(), h1Var4.h());
                                                                        if (q2Var.f363286m) {
                                                                            p1Var = p1Var2;
                                                                            aVar = aVar3;
                                                                            J(this, false, false, 0L, 7, null);
                                                                        } else {
                                                                            p1Var = p1Var2;
                                                                            aVar = aVar3;
                                                                        }
                                                                        u0Var.f165675x = null;
                                                                        this.N.z(-1, 0L, 0L);
                                                                        p1Var.f363255i = -1;
                                                                        p1Var.setVisibility(8);
                                                                        aVar.f443369g = -1;
                                                                    }
                                                                    yVar = status;
                                                                    break;
                                                                default:
                                                                    switch (iOrdinal) {
                                                                        case 127:
                                                                            if (bundle != null && (string = bundle.getString("EDIT_PAG_STICKER_PATH")) != null) {
                                                                                kb4.g gVar2 = kb4.g.f288272a;
                                                                                EffectManager effectManager2 = kb4.g.f288277f;
                                                                                if (effectManager2 != null) {
                                                                                    ra5.k kVar8 = ra5.k.PAGTextEffect;
                                                                                    AssetManager assets = getContext().getAssets();
                                                                                    kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                                                                                    yVarH = effectManager2.h(kVar8, assets, string);
                                                                                } else {
                                                                                    yVarH = null;
                                                                                }
                                                                                EffectManager effectManager3 = kb4.g.f288277f;
                                                                                if (effectManager3 != null) {
                                                                                    effectManager3.c(yVarH);
                                                                                }
                                                                                long jA = yVarH != null ? yVarH.a() : 0L;
                                                                                Size size = new Size(0, 0);
                                                                                String string6 = getContext().getString(R.string.btk);
                                                                                kotlin.jvm.internal.o.f(string6, "getString(...)");
                                                                                kj3.y yVar4 = new kj3.y(string, null, 2, null);
                                                                                yVar4.l(jA);
                                                                                yVar4.o(string6);
                                                                                yVar4.h(this.E);
                                                                                yVar4.p(size.getWidth());
                                                                                yVar4.m(size.getHeight());
                                                                                yVar4.i().set(getMultiPreviewPlugin().E());
                                                                                float fB = is4.a.b(getContext(), 160);
                                                                                yVar4.n(Math.min(Math.min(fB / size.getWidth(), fB / size.getHeight()), 1.0f));
                                                                                yVar4.k(new m0(jA, yVar4, this));
                                                                                yb4.j.A(this.f165779r, yVar4, u0Var.d(), this.D, 0L, 8, null);
                                                                            }
                                                                            yVar = status;
                                                                            break;
                                                                        case 128:
                                                                            if (bundle != null) {
                                                                                C();
                                                                                B();
                                                                                CharSequence charSequence2 = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                                                                                String str4 = (charSequence2 == null || (string2 = charSequence2.toString()) == null) ? str2 : string2;
                                                                                a3 a3Var = this.f165792x0;
                                                                                a3Var.getClass();
                                                                                PagInputView pagInputView = a3Var.f363025f;
                                                                                pagInputView.setup(str4);
                                                                                pagInputView.setShow(true);
                                                                            }
                                                                            yVar = status;
                                                                            break;
                                                                        case 129:
                                                                            if (bundle != null) {
                                                                                String string7 = bundle.getString("EDIT_PAG_CHANGE_TEXT");
                                                                                String str5 = string7 == null ? str2 : string7;
                                                                                kj3.a aVar6 = jVar.f433643g;
                                                                                kj3.y yVar5 = aVar6 instanceof kj3.y ? (kj3.y) aVar6 : null;
                                                                                if (yVar5 != null) {
                                                                                    yVar5.f290694i = str5;
                                                                                    EffectManager effectManagerB = kb4.g.f288272a.b();
                                                                                    kotlin.jvm.internal.o.d(effectManagerB);
                                                                                    effectManagerB.l(yVar5.j());
                                                                                }
                                                                                J(this, false, false, 0L, 7, null);
                                                                            }
                                                                            yVar = status;
                                                                            break;
                                                                        default:
                                                                            switch (iOrdinal) {
                                                                                case 132:
                                                                                    break;
                                                                                case 133:
                                                                                    M();
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 134:
                                                                                    kj3.a aVar7 = jVar.f433643g;
                                                                                    if (aVar7 != null) {
                                                                                        C();
                                                                                        this.C.B(aVar7);
                                                                                    }
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 135:
                                                                                    if (bundle != null) {
                                                                                        long j36 = bundle.getLong("PARAM_1_LONG");
                                                                                        kj3.a aVar8 = jVar.f433643g;
                                                                                        kj3.y yVar6 = aVar8 instanceof kj3.y ? (kj3.y) aVar8 : null;
                                                                                        if (yVar6 != null) {
                                                                                            EffectManager effectManagerB2 = kb4.g.f288272a.b();
                                                                                            kotlin.jvm.internal.o.d(effectManagerB2);
                                                                                            ra5.y yVarL2 = effectManagerB2.l(yVar6.j());
                                                                                            if (yVarL2 != null) {
                                                                                                yVarL2.b(yVar6.d().c(), yVar6.d().b());
                                                                                            }
                                                                                        }
                                                                                        jVar.P();
                                                                                        jVar.N(false);
                                                                                        J(this, true, false, j36, 2, null);
                                                                                    }
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 136:
                                                                                    jVar.N(false);
                                                                                    J(this, false, false, 0L, 7, null);
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 137:
                                                                                    jVar.P();
                                                                                    jVar.N(false);
                                                                                    J(this, true, true, 0L, 4, null);
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 138:
                                                                                    this.f165770l1.z();
                                                                                    setupTemplateVideoPlugins(null);
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 139:
                                                                                    if (u0Var.f165662h) {
                                                                                        setupImageEditPlugins(false);
                                                                                        jVar.D(false);
                                                                                    } else {
                                                                                        K();
                                                                                    }
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 140:
                                                                                    this.f165770l1.z();
                                                                                    setupTemplateVideoPlugins(null);
                                                                                    yVar = status;
                                                                                    break;
                                                                                case 141:
                                                                                    boolean z27 = bundle != null ? bundle.getBoolean("PARAM_1_BOOLEAN", false) : false;
                                                                                    this.K1 = z27;
                                                                                    kb4.g.f288272a.g(u0Var.f165671t, z27);
                                                                                    if (z27) {
                                                                                        getMultiPreviewPlugin().P();
                                                                                    }
                                                                                    if (u0Var.f165662h && !this.f165798z1) {
                                                                                        xVar.A(xVar.z());
                                                                                    }
                                                                                    getMultiPreviewPlugin().B();
                                                                                    yVar = status;
                                                                                    break;
                                                                                case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                                                                    k kVar9 = this.f165789w;
                                                                                    if (kVar9 == null) {
                                                                                        kotlin.jvm.internal.o.o("addMusicPlugin");
                                                                                        throw null;
                                                                                    }
                                                                                    kVar9.L();
                                                                                    yVar = status;
                                                                                    break;
                                                                                default:
                                                                                    StringBuilder sb6 = new StringBuilder("unknown key ");
                                                                                    yVar = status;
                                                                                    sb6.append(yVar);
                                                                                    m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", sb6.toString(), null);
                                                                                    break;
                                                                            }
                                                                        case 130:
                                                                            B();
                                                                            yVar = status;
                                                                            break;
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                        } else {
                            yVar = status;
                            B();
                            if (u0Var.f165661g.size() == 1) {
                                u0Var.e(0);
                                p4 p4Var2 = this.P;
                                i1 i1Var10 = u0Var.f165675x;
                                kotlin.jvm.internal.o.d(i1Var10);
                                p4.A(p4Var2, i1Var10, false, 0L, 6, null);
                            } else {
                                u0Var.e(-1);
                                com.tencent.mm.plugin.vlog.model.h1 h1Var5 = u0Var.f165671t;
                                nVar.A(h1Var5);
                                u0Var.a(h1Var5, false);
                                nVar.D(u0Var.f165671t, this.f165771m);
                            }
                            k0 multiPreviewPlugin8 = getMultiPreviewPlugin();
                            k kVar10 = this.f165789w;
                            if (kVar10 == null) {
                                kotlin.jvm.internal.o.o("addMusicPlugin");
                                throw null;
                            }
                            multiPreviewPlugin8.I(kVar10.B());
                            q2Var.B();
                        }
                    } else {
                        yVar = status;
                        if (bundle != null) {
                            boolean z28 = bundle.getBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN");
                            LyricsInfo lyricsInfo = (LyricsInfo) bundle.getParcelable("EDIT_SELECT_MUSIC_LYRICS_LIST");
                            ArrayList arrayList = new ArrayList();
                            if (lyricsInfo != null) {
                                Iterator it = lyricsInfo.f146515d.iterator();
                                while (it.hasNext()) {
                                    byte[] bArr = (byte[]) it.next();
                                    i34 i34Var = new i34();
                                    if (bArr == null) {
                                        str = str2;
                                    } else {
                                        try {
                                            i34Var.parseFrom(bArr);
                                            str = str2;
                                        } catch (Exception e16) {
                                            str = str2;
                                            m2.m("safeParser", str, e16);
                                        }
                                    }
                                    arrayList.add(i34Var);
                                    str2 = str;
                                }
                            }
                            if (z28) {
                                k kVar11 = this.f165789w;
                                if (kVar11 == null) {
                                    kotlin.jvm.internal.o.o("addMusicPlugin");
                                    throw null;
                                }
                                kj3.t tVar = new kj3.t(arrayList, kVar11.f335321r != null ? r0.f146505q : 0L);
                                jk3.j jVar7 = jk3.j.f280650g;
                                jVar.getClass();
                                jVar.f433642f.o(jVar7);
                                yb4.j.A(this.f165779r, tVar, null, null, 0L, 12, null);
                            } else {
                                jk3.j jVar8 = jk3.j.f280650g;
                                jVar.getClass();
                                jVar.f433642f.o(jVar8);
                            }
                        }
                    }
                } else {
                    yVar = status;
                    this.B1 = true;
                    B();
                    xVar.setVisibility(4);
                }
            } else {
                yVar = status;
                if (bundle != null) {
                    int i46 = bundle.getInt("PARAM_1_INT");
                    q4 q4Var = this.f165778q1;
                    y2 y2Var = this.f165776p1;
                    if (i46 == 1) {
                        y2Var.setVisibility(0);
                        q4Var.getClass();
                        getMultiPreviewPlugin().F();
                        d2Var.B(true);
                        d2Var.f363081z = false;
                    } else if (i46 == 2) {
                        y2Var.setVisibility(4);
                        q4Var.getClass();
                        getMultiPreviewPlugin().G();
                        H(true);
                    } else if (i46 == 3) {
                        d2Var.B(false);
                        d2Var.f363081z = false;
                    } else if (i46 == 4) {
                        d2Var.B(false);
                        d2Var.f363081z = true;
                    }
                }
            }
        } else {
            yVar = status;
            if (bundle != null) {
                C();
                CharSequence charSequence3 = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                int i47 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                int i48 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                String string8 = bundle.getString("PARAM_EDIT_TEXT_FONT");
                m mVar3 = this.f165785u;
                if (mVar3 == null) {
                    kotlin.jvm.internal.o.o("addTextPlugin");
                    throw null;
                }
                mVar3.z(charSequence3, i47, i48, string8);
            }
        }
        gc4.l lVar = (gc4.l) j(gc4.l.class);
        if (lVar != null) {
            lVar.l(yVar, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1024 && i17 == -1) {
            getMultiPreviewPlugin().B();
            u0 u0Var = this.H;
            if (u0Var.f165662h) {
                kb4.g.f288272a.e(u0Var.f165658d);
                x xVar = this.L;
                xVar.A(xVar.z());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPress() throws org.json.JSONException {
        /*
            r15 = this;
            boolean r0 = super.onBackPress()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            tb4.k0 r0 = r15.getMultiPreviewPlugin()
            com.tencent.mm.videocomposition.play.VideoCompositionPlayView r0 = r0.f363152m
            if (r0 == 0) goto L13
            r0.stop()
        L13:
            uh3.y r0 = r15.f165769i
            r2 = 0
            if (r0 == 0) goto L1d
            r3 = 2
            r4 = 0
            uh3.y.a(r0, r2, r4, r3, r4)
        L1d:
            yi3.g r0 = r15.G1
            com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditInfoStruct r0 = r0.f437075a
            r3 = 1
            r0.f56409t = r3
            r15.F()
            com.tencent.mm.plugin.vlog.model.u0 r0 = r15.H
            boolean r0 = r0.f165662h
            r3 = 0
            if (r0 == 0) goto L43
            tb4.i3 r0 = r15.f165795y0
            com.google.android.material.tabs.TabLayout r0 = r0.f363137h
            int r0 = r0.getSelectedTabPosition()
            if (r0 != r1) goto L3c
            r0 = r1
            goto L3d
        L3c:
            r0 = r2
        L3d:
            if (r0 != 0) goto L43
            r15.G(r3)
            goto L4d
        L43:
            qb4.y r0 = new qb4.y
            r0.<init>(r15, r3)
            java.lang.String r3 = "MultiVideoPluginLayout_report"
            ah0.v.K(r3, r1, r0)
        L4d:
            pb4.a r4 = pb4.a.f326499a
            r5 = 101(0x65, float:1.42E-43)
            r6 = 1
            long r7 = java.lang.System.currentTimeMillis()
            long r9 = r15.L1
            long r7 = r7 - r9
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 112(0x70, float:1.57E-43)
            r14 = 0
            pb4.a.a(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14)
            gi3.e r0 = gi3.e.f247261c
            yi3.h r3 = yi3.h.f437076a
            com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo r3 = r3.l()
            r0.d(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout.onBackPress():boolean");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "onDetach", null);
        k0 multiPreviewPlugin = getMultiPreviewPlugin();
        VideoCompositionPlayView videoCompositionPlayView = multiPreviewPlugin.f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.g();
            multiPreviewPlugin.f363152m = null;
        }
        View view = this.f165768h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiVideoFullScreenPluginLayout", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kb4.g.f288272a.d();
        this.f165778q1.f363295o.getClass();
        m2.j("MicroMsg.CompositionLabelRetriever", "cancel get label", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d7  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(fn0.b r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout.q(fn0.b):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "release", null);
        this.H.dead();
        kb4.g.f288272a.j();
        SparseArray sparseArray = dq.c0.f215315a;
        int i16 = lb4.a.f297388a;
        dq.c0.f215315a.remove(108);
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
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
            java.lang.String r1 = "MicroMsg.MultiVideoFullScreenPluginLayout"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            tb4.y2 r0 = r11.f165776p1
            r1 = 0
            r0.setVisibility(r1)
            tb4.g3 r0 = r11.f165770l1
            r3 = 8
            r0.setVisibility(r3)
            tb4.k0 r0 = r11.getMultiPreviewPlugin()
            com.tencent.mm.videocomposition.play.VideoCompositionPlayView r0 = r0.f363152m
            if (r0 == 0) goto L2d
            r0.stop()
        L2d:
            tb4.k0 r0 = r11.getMultiPreviewPlugin()
            com.tencent.mm.videocomposition.play.VideoCompositionPlayView r0 = r0.f363152m
            if (r0 != 0) goto L36
            goto L39
        L36:
            r0.setVisibility(r3)
        L39:
            yb4.j r0 = r11.f165779r
            com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer r0 = r0.f433642f
            r0.setVisibility(r1)
            r11.f165798z1 = r1
            tb4.k0 r0 = r11.getMultiPreviewPlugin()
            com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropOperationLayout r0 = r0.f363149g
            cj3.o r3 = cj3.o.f24218e
            r0.setStyle(r3)
            r11.currentStyle = r3
            r11.L()
            boolean r0 = com.tencent.mm.plugin.vlog.model.v0.b()
            if (r0 == 0) goto Lb7
            boolean r0 = r11.f165767J
            if (r0 != 0) goto Lb7
            qb4.k r3 = r11.f165789w
            java.lang.String r0 = "addMusicPlugin"
            if (r3 == 0) goto Lb3
            fn0.b r4 = r11.G
            kotlin.jvm.internal.o.d(r4)
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r5 = r11.F
            r6 = 0
            boolean r7 = r11.I
            com.tencent.mm.plugin.vlog.model.u0 r8 = r11.H
            boolean r8 = r8.f165662h
            r9 = 4
            r10 = 0
            qb4.k.K(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Class<iw1.e0> r3 = iw1.e0.class
            bv4.m r4 = bv4.n0.c(r3)
            iw1.e0 r4 = (iw1.e0) r4
            iw1.d0 r5 = iw1.d0.clicfg_finder_edit_image_auto_add_music_panel
            oy1.e r4 = (oy1.e) r4
            int r4 = r4.sa(r5, r1)
            r5 = 1
            if (r4 != r5) goto La4
            bv4.m r3 = bv4.n0.c(r3)
            iw1.e0 r3 = (iw1.e0) r3
            iw1.d0 r4 = iw1.d0.clicfg_finder_edit_image_auto_add_music
            oy1.e r3 = (oy1.e) r3
            int r3 = r3.sa(r4, r5)
            if (r3 != r5) goto La0
            boolean r3 = com.tencent.mm.plugin.vlog.model.v0.b()
            if (r3 == 0) goto La0
            r3 = r5
            goto La1
        La0:
            r3 = r1
        La1:
            if (r3 == 0) goto La4
            goto La5
        La4:
            r5 = r1
        La5:
            if (r5 == 0) goto Lb7
            qb4.k r3 = r11.f165789w
            if (r3 == 0) goto Laf
            r3.L()
            goto Lb7
        Laf:
            kotlin.jvm.internal.o.o(r0)
            throw r2
        Lb3:
            kotlin.jvm.internal.o.o(r0)
            throw r2
        Lb7:
            tb4.x r0 = r11.L
            if (r12 == 0) goto Lbc
            goto Lc0
        Lbc:
            int r1 = r0.z()
        Lc0:
            r0.A(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout.setupImageEditPlugins(boolean):void");
    }

    public final void y(MultiMediaEditResultStruct multiMediaEditResultStruct) {
        k kVar = this.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        AudioCacheInfo audioCacheInfo = kVar.f335321r;
        if (audioCacheInfo != null) {
            multiMediaEditResultStruct.f56433u = audioCacheInfo.f146504p;
            FinderObject finderObject = audioCacheInfo.f146513y;
            if (finderObject != null) {
                multiMediaEditResultStruct.f56432t = multiMediaEditResultStruct.b("MusicFeedid", x8.q0(finderObject.getId()), true);
            } else {
                multiMediaEditResultStruct.f56431s = audioCacheInfo.f146496e;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(java.lang.String r17, di5.q r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout.z(java.lang.String, di5.q):void");
    }
}
