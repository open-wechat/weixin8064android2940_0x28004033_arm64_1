package com.tencent.mm.plugin.vlog.ui.timelineeditor.scene;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterPluginLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.InsectRelativeLayout;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import dc4.a1;
import dc4.d1;
import dc4.j0;
import dc4.l0;
import dc4.p;
import dc4.u;
import fn0.b;
import is4.a;
import java.util.ArrayList;
import kb4.g;
import ki3.i;
import ki3.m;
import ki3.q;
import ki3.t;
import kk3.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kv4.e;
import l65.j;
import l65.w;
import lv4.d0;
import qb4.k;
import tb4.a4;
import tb4.e1;
import tb4.f4;
import tb4.p1;
import tb4.q2;
import tb4.q4;
import ub4.r;
import uh3.y;
import vc4.c;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u00107\u001a\u000206\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u00a2\u0006\u0004\b:\u0010;J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0004R$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u001a8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010*\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00105\u001a\u00020.8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104\u00a8\u0006<"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorBaseVideoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AutoRegisterPluginLayout;", "", "seekStart", "Loh5/f0;", "setSingleTrackPlayRange", "Lkv4/e;", "getCurrentTrackPlayRange", "Ll65/j;", "getCurrentTrack", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "m", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "getConfigProvider", "()Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "setConfigProvider", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "configProvider", "Lfn0/b;", "o", "Lfn0/b;", "getCaptureInfo", "()Lfn0/b;", "setCaptureInfo", "(Lfn0/b;)V", "captureInfo", "Landroid/view/ViewGroup;", "p", "Landroid/view/ViewGroup;", "getPluginLayout", "()Landroid/view/ViewGroup;", "pluginLayout", "", "s", "Ljava/lang/String;", "getEditId", "()Ljava/lang/String;", "setEditId", "(Ljava/lang/String;)V", "editId", "t", "Z", "isMediaMute", "()Z", "setMediaMute", "(Z)V", "", "u", "J", "getMaxCropVideoDurationMs", "()J", "setMaxCropVideoDurationMs", "(J)V", "maxCropVideoDurationMs", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class TimelineEditorBaseVideoPluginLayout extends AutoRegisterPluginLayout {

    /* renamed from: i */
    public k f166017i;

    /* renamed from: m, reason: from kotlin metadata */
    public RecordConfigProvider configProvider;

    /* renamed from: n */
    public y f166019n;

    /* renamed from: o, reason: from kotlin metadata */
    public b captureInfo;

    /* renamed from: p, reason: from kotlin metadata */
    public final ViewGroup pluginLayout;

    /* renamed from: q */
    public final ViewGroup f166022q;

    /* renamed from: r */
    public final ViewGroup f166023r;

    /* renamed from: s, reason: from kotlin metadata */
    public String editId;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isMediaMute;

    /* renamed from: u, reason: from kotlin metadata */
    public long maxCropVideoDurationMs;

    /* renamed from: v */
    public long f166027v;

    /* renamed from: w */
    public boolean f166028w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineEditorBaseVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.editId = "";
        this.maxCropVideoDurationMs = 60000L;
        m2.j(C(), "create TimelineEditorVideoPluginLayout instance[" + hashCode() + ']', null);
        Activity activity = (Activity) context;
        if (((ViewGroup) activity.findViewById(R.id.lpx)).getChildCount() == 0) {
            ((ViewGroup) activity.getWindow().getDecorView().findViewById(android.R.id.content)).setAlpha(0.0f);
        }
        LayoutInflater.from(context).inflate(R.layout.d0u, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.kxs);
        ((InsectRelativeLayout) viewFindViewById).setDiscardKeyboard(true);
        o.f(viewFindViewById, "also(...)");
        this.pluginLayout = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.o85);
        o.f(viewFindViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
        this.f166022q = viewGroup;
        View viewFindViewById3 = findViewById(R.id.o87);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f166023r = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = viewGroup.findViewById(R.id.o89);
        if (viewFindViewById4 != null) {
            c.f380935a.f(viewFindViewById4);
        }
    }

    public static /* synthetic */ void F(TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout, Long l16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeVideo");
        }
        if ((i16 & 1) != 0) {
            l16 = null;
        }
        timelineEditorBaseVideoPluginLayout.E(l16);
    }

    private final e getCurrentTrackPlayRange() {
        int i16;
        u uVar;
        w wVar;
        p1 p1Var = (p1) j(p1.class);
        if (p1Var == null || (i16 = p1Var.f363255i) < 0 || (uVar = (u) j(u.class)) == null || (wVar = uVar.f210088h) == null) {
            return null;
        }
        ArrayList arrayList = wVar.f296265l;
        j jVar = (j) arrayList.get(i16);
        long j16 = jVar.f296189d;
        long j17 = jVar.f296190e;
        e eVar = new e(j16, j17);
        if (jVar.f296202q.a()) {
            eVar = new e(j16 - (jVar.f296202q.f296218c / 2), j17);
        }
        int i17 = i16 + 1;
        if (i17 >= arrayList.size()) {
            return eVar;
        }
        j jVar2 = (j) arrayList.get(i17);
        return jVar2.f296202q.a() ? new e(eVar.f294318a, eVar.f294319b + (jVar2.f296202q.f296218c / 2)) : eVar;
    }

    public final void setSingleTrackPlayRange(boolean z16) {
        l0 l0Var;
        e currentTrackPlayRange = getCurrentTrackPlayRange();
        if (currentTrackPlayRange != null) {
            l0 l0Var2 = (l0) j(l0.class);
            long j16 = currentTrackPlayRange.f294318a;
            if (l0Var2 != null) {
                l0Var2.B(j16, currentTrackPlayRange.f294319b);
            }
            if (!z16 || (l0Var = (l0) j(l0.class)) == null) {
                return;
            }
            l0Var.A(j16);
        }
    }

    public void A() {
        Bundle bundle;
        View viewFindViewById = findViewById(R.id.oy6);
        o.f(viewFindViewById, "findViewById(...)");
        l0 l0Var = new l0((VideoCompositionPlayView) viewFindViewById, this);
        kv4.b bVar = new kv4.b();
        RecordConfigProvider recordConfigProvider = this.configProvider;
        long j16 = 60000;
        if (recordConfigProvider != null) {
            j16 = recordConfigProvider.M.getLong("video_max_duration", 60000L);
            m2.j("MicroMsg.TimelineEditorModelParser", "getMaxDurationMs by parse:" + j16, null);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getMaxDurationMs by default:60000", null);
        }
        this.maxCropVideoDurationMs = j16;
        RecordConfigProvider recordConfigProvider2 = this.configProvider;
        long j17 = 0;
        if (recordConfigProvider2 != null) {
            j17 = recordConfigProvider2.M.getLong("video_track_max_duration", 0L);
            m2.j("MicroMsg.TimelineEditorModelParser", "getMaxTrackDurationMs by parse:" + j17, null);
        } else {
            m2.j("MicroMsg.TimelineEditorModelParser", "getMaxDurationMs by default:0", null);
        }
        this.f166027v = j17;
        int iB = a.B(a3.f181960a) / 2;
        d0 d0Var = (d0) bVar.a();
        d0Var.f300898n = iB;
        d0Var.onChanged();
        int iK = a.k(a3.f181960a) / 2;
        d0 d0Var2 = (d0) bVar.a();
        d0Var2.f300899o = iK;
        d0Var2.onChanged();
        new u(this, bVar);
        Context context = getContext();
        o.f(context, "getContext(...)");
        d1.A(new d1(context, this), null, 1, null);
        View viewFindViewById2 = findViewById(R.id.d7f);
        o.f(viewFindViewById2, "findViewById(...)");
        new i(this, (ImageView) viewFindViewById2, this);
        View viewFindViewById3 = findViewById(R.id.bet);
        o.f(viewFindViewById3, "findViewById(...)");
        EditorInputView editorInputView = new t((EditorInputView) viewFindViewById3, this).f290267f;
        editorInputView.setEnableClickOutsideConfirm(true);
        new m(this, this, editorInputView);
        new e1(this, this);
        k kVar = new k(this, this, G());
        kVar.f335324u = true;
        kVar.A().setBackground(R.drawable.b8v);
        l0Var.f210035i = kVar;
        this.f166017i = kVar;
        View viewFindViewById4 = findViewById(R.id.o84);
        o.f(viewFindViewById4, "findViewById(...)");
        new q((ImageView) viewFindViewById4, this);
        new j0(this, this);
        p pVar = new p(this, this);
        l0Var.z(pVar);
        new q2(this, this).z(pVar);
        l0Var.z(new f4(this, this));
        new p1(this, this);
        View viewFindViewById5 = findViewById(R.id.d92);
        o.f(viewFindViewById5, "findViewById(...)");
        new a4((EditorPanelHolder) viewFindViewById5, this);
        View viewFindViewById6 = findViewById(R.id.d91);
        o.f(viewFindViewById6, "findViewById(...)");
        l0Var.z(new a1((EditorPanelHolder) viewFindViewById6, this));
        boolean z16 = false;
        new zb4.a(this, this, false);
        View viewFindViewById7 = findViewById(R.id.d7d);
        o.f(viewFindViewById7, "findViewById(...)");
        View viewFindViewById8 = findViewById(R.id.d7u);
        o.f(viewFindViewById8, "findViewById(...)");
        View viewFindViewById9 = findViewById(R.id.d7t);
        o.f(viewFindViewById9, "findViewById(...)");
        l0Var.z(new r((ViewGroup) viewFindViewById7, (EditorPanelHolder) viewFindViewById8, (EditorPanelHolder) viewFindViewById9, this));
        View viewFindViewById10 = findViewById(R.id.d95);
        o.f(viewFindViewById10, "findViewById(...)");
        l0Var.z(new wb4.j((ViewGroup) viewFindViewById10, this));
        new q4(this, this);
        RecordConfigProvider recordConfigProvider3 = this.configProvider;
        if (recordConfigProvider3 != null && (bundle = recordConfigProvider3.M) != null) {
            z16 = bundle.getBoolean("KEY_FINDER_POST_OPEN_AIGC_DRAFT_PREVIEW_ONLY");
        }
        this.f166028w = z16;
    }

    public void B(y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        Bundle bundle = configProvider.M;
        if (bundle != null) {
            bundle.getBoolean("KEY_DISABLE_VIDEO_ENHANCEMENT", false);
            q4 q4Var = (q4) j(q4.class);
            if (q4Var != null) {
                q4Var.f363291h.setVisibility(8);
            }
        }
    }

    public String C() {
        return "MicroMsg.TimelineEditorVideoPluginLayout";
    }

    public final void D() {
        q2 q2Var = (q2) j(q2.class);
        if (q2Var != null) {
            q2Var.A();
        }
        l0 l0Var = (l0) j(l0.class);
        if (l0Var != null) {
            l0Var.f210032f.pause();
        }
        k kVar = (k) j(k.class);
        if (kVar != null) {
            kVar.D();
        }
    }

    public final void E(Long l16) {
        l0 l0Var;
        q2 q2Var = (q2) j(q2.class);
        if (q2Var != null) {
            q2Var.B();
        }
        l0 l0Var2 = (l0) j(l0.class);
        if (l0Var2 != null) {
            l0Var2.f210032f.i();
        }
        k kVar = (k) j(k.class);
        if (kVar != null) {
            kVar.G();
        }
        if (l16 == null || (l0Var = (l0) j(l0.class)) == null) {
            return;
        }
        l0Var.A(l16.longValue());
    }

    public final boolean G() {
        Bundle bundle;
        RecordConfigProvider recordConfigProvider = this.configProvider;
        if (recordConfigProvider == null || (bundle = recordConfigProvider.M) == null) {
            return false;
        }
        return bundle.getBoolean("key_use_music_panel_v2");
    }

    public final void H() {
        ViewGroup viewGroup = this.pluginLayout;
        viewGroup.setVisibility(0);
        viewGroup.animate().cancel();
        viewGroup.animate().alpha(1.0f).setDuration(100L).start();
    }

    public final b getCaptureInfo() {
        return this.captureInfo;
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final j getCurrentTrack() {
        int i16;
        u uVar;
        w wVar;
        p1 p1Var = (p1) j(p1.class);
        if (p1Var == null || (i16 = p1Var.f363255i) < 0 || (uVar = (u) j(u.class)) == null || (wVar = uVar.f210088h) == null) {
            return null;
        }
        return (j) wVar.f296265l.get(i16);
    }

    public final String getEditId() {
        return this.editId;
    }

    public final long getMaxCropVideoDurationMs() {
        return this.maxCropVideoDurationMs;
    }

    public final ViewGroup getPluginLayout() {
        return this.pluginLayout;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) throws Resources.NotFoundException {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        this.configProvider = configProvider;
        this.f166019n = navigator;
        Bundle bundle = configProvider.M;
        if (bundle != null) {
            bundle.setClassLoader(GalleryItem$MediaItem.class.getClassLoader());
        }
        c0.f290904a.c(configProvider);
        m2.j("MicroMsg.TimelineEditorFirstEnterOperate", "checkResUpdate", null);
        zi3.q qVar = zi3.q.f445096c;
        qVar.a();
        qVar.j();
        A();
        k kVar = (k) j(k.class);
        if (kVar != null) {
            kVar.f335315i.setImageDrawable(kVar.f335312f.getContext().getResources().getDrawable(R.raw.popvideo_post_selected_origin));
        }
        m mVar = (m) j(m.class);
        if (mVar != null) {
            mVar.A(Integer.valueOf(R.drawable.jk), null);
        }
        B(navigator, configProvider);
        super.k(navigator, configProvider);
    }

    /* JADX WARN: Removed duplicated region for block: B:846:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:922:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:942:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    @Override // ui3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(ui3.y r38, android.os.Bundle r39) {
        /*
            Method dump skipped, instructions count: 2038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout.l(ui3.y, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0059  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttach() {
        /*
            r8 = this;
            super.onAttach()
            java.util.ArrayList r0 = r8.getPluginList()
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L65
            java.lang.Object r1 = r0.next()
            ki3.r2 r1 = (ki3.r2) r1
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r2 = r8.configProvider
            r3 = 0
            if (r2 == 0) goto L59
            com.tencent.mm.component.api.jumper.UICustomParam r2 = r2.f146463o
            if (r2 == 0) goto L59
            java.util.Map r2 = r2.f61692h
            if (r2 == 0) goto L59
            java.lang.String r4 = r1.name()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "nameTranslate "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            r6 = 0
            java.lang.String r7 = "MicroMsg.TimelineEditorPluginUtil"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r6)
            java.lang.Class<qb4.k> r5 = qb4.k.class
            java.lang.String r5 = r5.getName()
            boolean r5 = kotlin.jvm.internal.o.b(r4, r5)
            if (r5 == 0) goto L4a
            java.lang.String r4 = "plugin_music"
        L4a:
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r2 = r2.get(r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L59
            boolean r2 = r2.booleanValue()
            goto L5a
        L59:
            r2 = r3
        L5a:
            r2 = r2 ^ 1
            if (r2 == 0) goto L5f
            goto L61
        L5f:
            r3 = 8
        L61:
            r1.setVisibility(r3)
            goto Lb
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout.onAttach():void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        if (super.onBackPress()) {
            return true;
        }
        if (!this.f166028w) {
            y yVar = this.f166019n;
            if (yVar == null) {
                return true;
            }
            y.a(yVar, 0, null, 2, null);
            return true;
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        VideoCompositionPlayView videoCompositionPlayView;
        super.onDetach();
        l0 l0Var = (l0) j(l0.class);
        if (l0Var != null && (videoCompositionPlayView = l0Var.f210032f) != null) {
            videoCompositionPlayView.stop();
        }
        l0 l0Var2 = (l0) j(l0.class);
        VideoCompositionPlayView videoCompositionPlayView2 = l0Var2 != null ? l0Var2.f210032f : null;
        if (videoCompositionPlayView2 == null) {
            return;
        }
        videoCompositionPlayView2.setAlpha(0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0346  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(fn0.b r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 977
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout.q(fn0.b):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        g.f288272a.j();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void reset() {
        super.reset();
        this.f166023r.setVisibility(0);
        this.f166022q.setVisibility(0);
    }

    public final void setCaptureInfo(b bVar) {
        this.captureInfo = bVar;
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.configProvider = recordConfigProvider;
    }

    public final void setEditId(String str) {
        o.g(str, "<set-?>");
        this.editId = str;
    }

    public final void setMaxCropVideoDurationMs(long j16) {
        this.maxCropVideoDurationMs = j16;
    }

    public final void setMediaMute(boolean z16) {
        this.isMediaMute = z16;
    }

    public final void z() {
        ViewGroup viewGroup = this.pluginLayout;
        viewGroup.animate().cancel();
        viewGroup.animate().alpha(0.0f).setDuration(100L).withEndAction(new hc4.a(this)).start();
    }
}
