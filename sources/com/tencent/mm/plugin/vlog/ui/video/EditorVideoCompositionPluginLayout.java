package com.tencent.mm.plugin.vlog.ui.video;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsVideoPublishLogStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryQuitPublishStruct;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout;
import com.tencent.mm.plugin.sns.statistics.p0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import fn0.b;
import hi3.p;
import ho4.j0;
import io4.e;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc4.f0;
import jc4.g;
import jc4.h;
import jc4.i;
import jc4.j;
import jc4.k;
import jc4.s;
import jc4.u;
import jc4.x;
import ki3.a0;
import ki3.b0;
import ki3.c1;
import ki3.d0;
import ki3.e1;
import ki3.o1;
import kj3.l;
import kj3.n;
import kj3.v;
import kj3.z;
import kk3.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import l65.m;
import r90.u4;
import rd5.t0;
import sy3.h0;
import uh3.y;
import yi3.d;
import yi3.f;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u00a2\u0006\u0004\b2\u00103J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016R\"\u0010\u0013\u001a\u00020\f8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010)\u001a\u00020$8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010-\u001a\u0004\u0018\u00010*8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010,\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/video/EditorVideoCompositionPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BaseEditVideoPluginLayout;", "Lui3/z;", "Landroid/view/View;", "getPlayerView", "", "visibility", "Loh5/f0;", "setPluginVisibility", "", "getMuteOrigin", "getVideoControlLayoutId", "Ljc4/x;", "D", "Ljc4/x;", "getMediaModel", "()Ljc4/x;", "setMediaModel", "(Ljc4/x;)V", "mediaModel", "Ljc4/g;", ExifInterface.LONGITUDE_EAST, "Ljc4/g;", "getPreviewNewPlugin", "()Ljc4/g;", "setPreviewNewPlugin", "(Ljc4/g;)V", "previewNewPlugin", "Lkotlinx/coroutines/q2;", "G", "Lkotlinx/coroutines/q2;", "getPreviewJob", "()Lkotlinx/coroutines/q2;", "setPreviewJob", "(Lkotlinx/coroutines/q2;)V", "previewJob", "Lki3/b0;", "I", "Lki3/b0;", "getJumpSecondCutPlugin", "()Lki3/b0;", "jumpSecondCutPlugin", "Lkk3/o0;", "getLaunchType", "()Lkk3/o0;", "launchType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class EditorVideoCompositionPluginLayout extends BaseEditVideoPluginLayout {
    public static final /* synthetic */ int Q = 0;

    /* renamed from: D, reason: from kotlin metadata */
    public x mediaModel;

    /* renamed from: E */
    public g previewNewPlugin;
    public final f0 F;

    /* renamed from: G, reason: from kotlin metadata */
    public q2 previewJob;
    public final d0 H;

    /* renamed from: I, reason: from kotlin metadata */
    public final b0 jumpSecondCutPlugin;

    /* renamed from: J */
    public boolean f166043J;
    public final a0 K;
    public Integer L;
    public String M;
    public final c1 N;
    public boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorVideoCompositionPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.mediaModel = new x();
        kb4.g.f288272a.c(null);
        f0 f0Var = new f0(context, this);
        this.F = f0Var;
        d0 d0Var = new d0(this, this);
        this.H = d0Var;
        b0 b0Var = new b0(this, this);
        this.jumpSecondCutPlugin = b0Var;
        a0 a0Var = new a0(this, this, new h(this), new i(this));
        this.K = a0Var;
        c1 c1Var = new c1(this, this, new j(this), new k(this));
        this.N = c1Var;
        getPluginList().add(f0Var);
        getPluginList().add(d0Var);
        getPluginList().add(b0Var);
        getPluginList().add(a0Var);
        getPluginList().add(c1Var);
        x xVar = this.mediaModel;
        int i16 = p.f261969a;
        xVar.d(p.f261969a, p.f261970b);
    }

    private final o0 getLaunchType() {
        return o0.f290963e.a(this.L, D());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object y(com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout.y(com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void A() {
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        j0 j0Var = ((MMRecordUI) context).f146419n;
        if (j0Var != null && ((e) j0Var).f271784c) {
            return;
        }
        getPreviewNewPlugin().d(true);
    }

    public void B(ArrayList editItems, ArrayList editData) {
        o.g(editItems, "editItems");
        o.g(editData, "editData");
    }

    public final void C() {
        if (ei3.i.f221635a.a(getLaunchType())) {
            this.N.f289983p = true;
        }
        this.P = true;
    }

    public final boolean D() {
        b captureInfo = getCaptureInfo();
        if (captureInfo != null) {
            return captureInfo.f231925c;
        }
        return false;
    }

    public final b0 getJumpSecondCutPlugin() {
        return this.jumpSecondCutPlugin;
    }

    public final x getMediaModel() {
        return this.mediaModel;
    }

    /* renamed from: getMuteOrigin */
    public boolean getR() {
        return getAddMusicPlugin().c();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public View getPlayerView() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        VideoCompositionPlayView videoCompositionPlayView = new VideoCompositionPlayView(context);
        m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "videoPlayView :" + videoCompositionPlayView, null);
        setPreviewPlugin(new o1(null, this, null));
        TextView textView = (TextView) findViewById(R.id.oyh);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        setPreviewNewPlugin(new g(videoCompositionPlayView, this, textView, context2));
        getPluginList().add(getPreviewNewPlugin());
        return videoCompositionPlayView;
    }

    public final q2 getPreviewJob() {
        return this.previewJob;
    }

    public final g getPreviewNewPlugin() {
        g gVar = this.previewNewPlugin;
        if (gVar != null) {
            return gVar;
        }
        o.o("previewNewPlugin");
        throw null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public int getVideoControlLayoutId() {
        ei3.g.f221633a = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_videoeditor_videocontrol_v2_enable, true);
        return ei3.g.f221633a ? R.layout.d3d : R.layout.d3c;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) throws Resources.NotFoundException {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        boolean z16 = ei3.g.f221633a && configProvider.M.getBoolean("key_show_entrance_jump_secondcut");
        this.f166043J = configProvider.M.getBoolean("key_edit_video_remux_show_progress", false);
        this.L = Integer.valueOf(configProvider.F);
        this.N.f289984q = configProvider.F;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_videoeditor_videocontrol_v2_enable, true);
        ei3.g.f221633a = zNa;
        boolean z17 = zNa && ei3.i.f221635a.a(getLaunchType());
        b0 b0Var = this.jumpSecondCutPlugin;
        a0 a0Var = this.K;
        if (z17) {
            ImageView imageView = a0Var.f289933h;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            b0Var.setVisibility(8);
        } else if (z16) {
            b0Var.setVisibility(0);
            ImageView imageView2 = a0Var.f289933h;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } else {
            b0Var.setVisibility(8);
            ImageView imageView3 = a0Var.f289933h;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        if (z16) {
            f fVar = f.f437074a;
            Context context = getContext();
            o.f(context, "getContext(...)");
            fVar.c(context, o0.f290966h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0264  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, ui3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(ui3.y r30, android.os.Bundle r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout.l(ui3.y, android.os.Bundle):void");
    }

    @Override // ki3.r2
    public void o() {
        if (this.isAttached) {
            getPreviewNewPlugin().d(true);
            getAddMusicPlugin().o();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        if (!super.onBackPress()) {
            m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "onBackPress", null);
            m.f296207a.a();
            yi3.h hVar = yi3.h.f437076a;
            hVar.n("KEY_AFTER_EDIT_INT", 0);
            hVar.h();
            Iterator<T> it = getItemContainerPlugin().f290329d.getAllItemViews().iterator();
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n nVar = (n) it.next();
                if (nVar instanceof l) {
                    i16++;
                } else if (nVar instanceof kj3.b0) {
                    i17++;
                } else if (nVar instanceof z) {
                    yi3.h.f437082g.f58033n = 1L;
                } else if (!(nVar instanceof v) && (nVar instanceof kj3.c0)) {
                    yi3.h.f437082g.f58040u = 1L;
                }
            }
            yi3.h.f437082g.f58037r = getMoreMenuPlugin().f290029m ? 1L : 0L;
            StoryQuitPublishStruct storyQuitPublishStruct = yi3.h.f437082g;
            storyQuitPublishStruct.f58030k = i16;
            storyQuitPublishStruct.f58031l = i17;
            b captureInfo = getCaptureInfo();
            if (captureInfo != null && captureInfo.f231925c) {
                ((t0) t0.f344539d).g(new s(this));
            }
            g previewNewPlugin = getPreviewNewPlugin();
            eo.e eVar = previewNewPlugin.f279191h;
            if (eVar != null) {
                eVar.a();
            }
            VideoCompositionPlayView videoCompositionPlayView = previewNewPlugin.f279187d;
            if (videoCompositionPlayView != null) {
                videoCompositionPlayView.stop();
            }
            y navigator = getNavigator();
            if (navigator != null) {
                y.a(navigator, 0, null, 2, null);
            }
        }
        return true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "configChange", null);
        View playerView = getPlayerView();
        o.e(playerView, "null cannot be cast to non-null type com.tencent.mm.videocomposition.play.VideoCompositionPlayView");
        if (((VideoCompositionPlayView) playerView).isPlaying()) {
            return;
        }
        m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "configChange video is no play", null);
        this.mediaModel.d(getWidth(), getHeight());
        View playerView2 = getPlayerView();
        o.e(playerView2, "null cannot be cast to non-null type com.tencent.mm.videocomposition.play.VideoCompositionPlayView");
        ((VideoCompositionPlayView) playerView2).e();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        z();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) {
        VideoCaptureReportInfo videoCaptureReportInfo;
        VideoCaptureReportInfo videoCaptureReportInfo2;
        Bundle bundle;
        m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "loadCurrentPage info " + bVar, null);
        super.q(bVar);
        if (ei3.i.f221635a.a(getLaunchType())) {
            this.jumpSecondCutPlugin.setVisibility(8);
        }
        g previewNewPlugin = getPreviewNewPlugin();
        x mediaModel = this.mediaModel;
        previewNewPlugin.getClass();
        o.g(mediaModel, "mediaModel");
        previewNewPlugin.f279197q = mediaModel;
        gi3.e.f247261c.f247263b.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "setupMediaData start:" + jCurrentTimeMillis, null);
        b captureInfo = getCaptureInfo();
        o.d(captureInfo);
        List listC = ph5.b0.c(captureInfo.d());
        List listC2 = ph5.b0.c(2);
        boolean z16 = true;
        Integer[] numArr = new Integer[1];
        b captureInfo2 = getCaptureInfo();
        numArr[0] = Integer.valueOf((captureInfo2 == null || !captureInfo2.f231925c) ? 0 : 1);
        q2 q2Var = this.previewJob;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.previewJob = kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new u(this, listC, listC2, numArr, null), 2, null);
        m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "setupMediaData end cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        yi3.j jVar = yi3.j.f437087a;
        RecordConfigProvider configProvider = getConfigProvider();
        jVar.v((configProvider == null || (bundle = configProvider.M) == null) ? 0 : bundle.getInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 0));
        if (bVar != null) {
            kk3.f.f290927c = 0;
            if (bVar.a()) {
                kk3.f.f290927c++;
            }
            if (bVar.b()) {
                kk3.f.f290927c++;
            }
            SystemClock.elapsedRealtime();
            e1 bgPlugin = getBgPlugin();
            b captureInfo3 = getCaptureInfo();
            o.d(captureInfo3);
            bgPlugin.a(captureInfo3, getConfigProvider());
            RecordConfigProvider configProvider2 = getConfigProvider();
            o.d(configProvider2);
            this.F.d(bVar, configProvider2);
            SystemClock.elapsedRealtime();
            mi3.l cropVideoPlugin = getCropVideoPlugin();
            b captureInfo4 = getCaptureInfo();
            o.d(captureInfo4);
            RecordConfigProvider configProvider3 = getConfigProvider();
            o.d(configProvider3);
            cropVideoPlugin.getClass();
            cropVideoPlugin.f305538o = captureInfo4;
            cropVideoPlugin.f305539p = configProvider3;
            b captureInfo5 = getCaptureInfo();
            RecordConfigProvider configProvider4 = getConfigProvider();
            d0 d0Var = this.H;
            d0Var.f289996f = captureInfo5;
            d0Var.f289997g = configProvider4;
            SystemClock.elapsedRealtime();
            Bundle bundle2 = bVar.f231936n;
            if (bundle2 != null) {
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList("AUDIO_CACHE_INFO_LIST_KEY");
                Bundle bundle3 = bVar.f231936n;
                o.d(bundle3);
                int i16 = bundle3.getInt("AUDIO_CACHE_INFO_INDEX_KEY", 0);
                if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                    ti3.e addMusicPlugin = getAddMusicPlugin();
                    addMusicPlugin.getClass();
                    addMusicPlugin.b().addAudioListForAudioCache(i16, parcelableArrayList);
                }
            }
            yi3.h hVar = yi3.h.f437076a;
            hVar.n("KEY_MEDIA_TYPE_INT", 2);
            hVar.n("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", Integer.valueOf(bVar.f231927e));
            hVar.n("KEY_ENTER_EDIT_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
            hVar.n("KEY_EDIT_PUBLISHID_INT", Long.valueOf(System.currentTimeMillis()));
            RecordConfigProvider configProvider5 = getConfigProvider();
            String str = (configProvider5 == null || (videoCaptureReportInfo2 = configProvider5.I) == null) ? null : videoCaptureReportInfo2.f146486q;
            if (str == null) {
                str = "";
            }
            hVar.n("KEY_CHAT_USERNAME", str);
            RecordConfigProvider configProvider6 = getConfigProvider();
            hVar.n("KEY_ROOM_SIZE", Integer.valueOf((configProvider6 == null || (videoCaptureReportInfo = configProvider6.I) == null) ? 0 : videoCaptureReportInfo.f146487r));
            hVar.n("KEY_EDIT_SESSION_ID", Long.valueOf(System.currentTimeMillis()));
            Object objB = hVar.l().b("KEY_EDIT_SESSION_ID", 0L);
            o.f(objB, "getReportValue(...)");
            d.f437065d = ((Number) objB).longValue();
            String str2 = yi3.e.f437071d;
            String str3 = str2.length() > 0 ? str2 : null;
            if (str3 != null) {
                hVar.n("KEY_CAMERA_ENTER_SESSION_ID", str3);
            }
            d dVar = d.f437062a;
            String filePath = bVar.f231923a;
            o.g(filePath, "filePath");
            d.f437066e = dVar.c(filePath);
            yi3.h.f437079d.f57952h = System.currentTimeMillis();
            StoryDoPublishStruct storyDoPublishStruct = yi3.h.f437079d;
            ArrayList arrayList = bVar.f231933k;
            storyDoPublishStruct.f57969y = !(arrayList == null || arrayList.isEmpty()) ? 1L : 2L;
            yi3.h.f437079d.f57970z = bVar.f231933k.size();
            StoryQuitPublishStruct storyQuitPublishStruct = yi3.h.f437082g;
            ArrayList arrayList2 = bVar.f231933k;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                z16 = false;
            }
            storyQuitPublishStruct.f58038s = z16 ? 2L : 1L;
            yi3.h.f437082g.f58039t = bVar.f231933k.size();
            if (bVar.f231925c) {
                jVar.r(bVar.f231923a);
                jVar.s(bVar.f231928f);
            } else {
                jVar.p(bVar.f231923a);
            }
            jVar.g(getConfigProvider());
            b captureInfo6 = getCaptureInfo();
            o.d(captureInfo6);
            if (captureInfo6.f231925c) {
                return;
            }
            RecordConfigProvider configProvider7 = getConfigProvider();
            if ((configProvider7 != null ? configProvider7.F : 0) > 0) {
                hVar.n("KEY_MEDIA_SOURCE_INT", 0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        ei3.g.f221633a = false;
    }

    public final void setMediaModel(x xVar) {
        o.g(xVar, "<set-?>");
        this.mediaModel = xVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public void setPluginVisibility(int i16) {
        super.setPluginVisibility(i16);
        d0 d0Var = this.H;
        ViewGroup viewGroup = d0Var.f289998h;
        if (i16 != 0) {
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
        } else {
            if (!d0Var.f289995e || viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(0);
        }
    }

    public final void setPreviewJob(q2 q2Var) {
        this.previewJob = q2Var;
    }

    public final void setPreviewNewPlugin(g gVar) {
        o.g(gVar, "<set-?>");
        this.previewNewPlugin = gVar;
    }

    @Override // ki3.r2
    public void w() {
        if (this.isAttached) {
            getPreviewNewPlugin().d(getR());
            getAddMusicPlugin().w();
        }
    }

    public void z() {
        m2.j("MicroMsg.EditorVideoCompositionPluginLayout", "afterDetach", null);
        RecordConfigProvider configProvider = getConfigProvider();
        boolean z16 = false;
        if (configProvider != null && configProvider.F == 2) {
            z16 = true;
        }
        if (z16) {
            yi3.h.f437076a.a("MEDIA_EDIT_PAGE_STAYTIME_LONG", getBrowserTimeMs());
            lp1.g.f299044a.j("SnsPublishProcess", "mediaEditPageStaytime_", Long.valueOf(getBrowserTimeMs()), jp1.u.f281697e);
            u4 u4Var = (u4) n0.c(u4.class);
            long browserTimeMs = getBrowserTimeMs();
            h0 h0Var = (h0) u4Var;
            h0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("updateEditPlayTime", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApi");
            vc5.g.c(h0Var.f359605d, "updateEditTime >> time: " + browserTimeMs);
            p0 p0Var = p0.f155223a;
            SnsMethodCalculate.markStartTimeMs("updateMediaEditPageCnt", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            SnsVideoPublishLogStruct snsVideoPublishLogStruct = p0.f155225c;
            long j16 = snsVideoPublishLogStruct.f57876g;
            snsVideoPublishLogStruct.f57876g = 1 + j16;
            m2.j("MicroMsg.SnsVideoPublishReporter", "updateMediaEditPageCnt >> sessionId: " + p0.f155225c.f57873d + ", lastCnt: " + j16 + ", currentCnt: " + p0.f155225c.f57876g, null);
            SnsMethodCalculate.markEndTimeMs("updateMediaEditPageCnt", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            SnsMethodCalculate.markStartTimeMs("updateMediaEditPlayTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            SnsVideoPublishLogStruct snsVideoPublishLogStruct2 = p0.f155225c;
            long j17 = snsVideoPublishLogStruct2.f57877h;
            snsVideoPublishLogStruct2.f57877h = j17 + browserTimeMs;
            m2.j("MicroMsg.SnsVideoPublishReporter", "updateMediaEditPlayTime >>  sessionId: " + p0.f155225c.f57873d + ", time: " + browserTimeMs + ", lastPlayTime: " + j17 + ", currentTime: " + p0.f155225c.f57877h, null);
            SnsMethodCalculate.markEndTimeMs("updateMediaEditPlayTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            SnsMethodCalculate.markStartTimeMs("setFromMediaEdit", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            m2.j("MicroMsg.SnsVideoPublishReporter", "setFromMediaEdit >> sessionId: ".concat(p0.f155224b), null);
            p0.f155226d = true;
            SnsMethodCalculate.markEndTimeMs("setFromMediaEdit", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            SnsMethodCalculate.markEndTimeMs("updateEditPlayTime", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPublishReportApi");
        }
        q2 q2Var = this.previewJob;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }
}
