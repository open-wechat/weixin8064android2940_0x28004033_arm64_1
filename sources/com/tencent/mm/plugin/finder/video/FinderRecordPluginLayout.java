package com.tencent.mm.plugin.finder.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import bv4.n0;
import cn2.b0;
import cn2.c0;
import cn2.e;
import cn2.e0;
import cn2.g0;
import cn2.t;
import cn2.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderRecordProfileReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderShowInWXProfileStruct;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditInfoStruct;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.plugin.view.RecordTypeSelectView;
import com.tencent.mm.plugin.finder.video.plugin.view.SubRecordBeautyView;
import com.tencent.mm.plugin.finder.video.plugin.view.SubRecordFinishView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import dn2.b;
import dz0.a7;
import e80.x0;
import f50.j;
import g70.f;
import gb0.z0;
import gc4.l;
import hb0.m0;
import iw1.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ki3.r3;
import ki3.w3;
import ki3.y3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m00.k0;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import pm0.a;
import pm0.c;
import pp4.u;
import rd5.t0;
import rg0.j1;
import rj2.p;
import tw4.e1;
import uh3.y;
import ui3.z;
import v63.d;
import wm4.k4;
import wm4.o4;
import xm2.d5;
import xm2.la;
import xm2.q4;
import xm2.r4;
import xm2.s4;
import xm2.t4;
import xm2.u4;
import xm2.v4;
import xm2.w4;
import xm2.x;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0005\u001a\u00020\u0004H\u0002R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderRecordPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "Lf50/j;", "", "getMaxMegaVideoDuration", "Landroid/view/View;", "x", "Loh5/g;", "getHeaderParentView", "()Landroid/view/View;", "headerParentView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderRecordPluginLayout extends BasePluginLayout implements z, j {
    public static final /* synthetic */ int K = 0;
    public y A;
    public RecordConfigProvider B;
    public d C;
    public final e0 D;
    public long E;
    public long F;
    public boolean G;
    public boolean H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public String f122849J;

    /* renamed from: h, reason: collision with root package name */
    public final CameraPreviewGLSurfaceView f122850h;

    /* renamed from: i, reason: collision with root package name */
    public final r3 f122851i;

    /* renamed from: m, reason: collision with root package name */
    public final w f122852m;

    /* renamed from: n, reason: collision with root package name */
    public final y3 f122853n;

    /* renamed from: o, reason: collision with root package name */
    public final w3 f122854o;

    /* renamed from: p, reason: collision with root package name */
    public final t f122855p;

    /* renamed from: q, reason: collision with root package name */
    public final b f122856q;

    /* renamed from: r, reason: collision with root package name */
    public final c0 f122857r;

    /* renamed from: s, reason: collision with root package name */
    public final b0 f122858s;

    /* renamed from: t, reason: collision with root package name */
    public final e f122859t;

    /* renamed from: u, reason: collision with root package name */
    public final g0 f122860u;

    /* renamed from: v, reason: collision with root package name */
    public final la f122861v;

    /* renamed from: w, reason: collision with root package name */
    public final View f122862w;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public final g headerParentView;

    /* renamed from: y, reason: collision with root package name */
    public x f122864y;

    /* renamed from: z, reason: collision with root package name */
    public dn0.j f122865z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRecordPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.headerParentView = h.a(new r4(this));
        this.C = new d(context, 2);
        e0 e0Var = new e0(this);
        this.D = e0Var;
        this.G = true;
        this.f122849J = "";
        LayoutInflater.from(context).inflate(R.layout.f45137b80, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.ntp);
        o.f(viewFindViewById, "findViewById(...)");
        y3 y3Var = new y3((ImageView) viewFindViewById, this);
        this.f122853n = y3Var;
        View viewFindViewById2 = findViewById(R.id.bzo);
        o.f(viewFindViewById2, "findViewById(...)");
        w wVar = new w((WeImageView) viewFindViewById2, this, findViewById(R.id.f40427bz3));
        this.f122852m = wVar;
        w3 w3Var = new w3(this, this);
        this.f122854o = w3Var;
        View viewFindViewById3 = findViewById(R.id.lpn);
        o.f(viewFindViewById3, "findViewById(...)");
        r3 r3Var = new r3((RelativeLayout) viewFindViewById3, this);
        this.f122851i = r3Var;
        View viewFindViewById4 = findViewById(R.id.fwr);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f122850h = (CameraPreviewGLSurfaceView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.lpw);
        o.f(viewFindViewById5, "findViewById(...)");
        b bVar = new b((RecordTypeSelectView) viewFindViewById5, this);
        this.f122856q = bVar;
        g0 g0Var = new g0(this, this);
        this.f122860u = g0Var;
        e eVar = new e(this, this);
        this.f122859t = eVar;
        ((ArrayList) eVar.f25443r).add(g0Var);
        this.f122861v = new la(this, this);
        View viewFindViewById6 = findViewById(R.id.ctg);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f122858s = new b0(viewFindViewById6, this);
        r3Var.f290238v = new q4(this);
        r3Var.f290241y = false;
        View viewFindViewById7 = findViewById(R.id.g17);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f122862w = viewFindViewById7;
        SubRecordFinishView subRecordFinishView = new SubRecordFinishView(context, null);
        subRecordFinishView.setVisibility(4);
        ((FrameLayout) findViewById(R.id.m3x)).addView(subRecordFinishView, new FrameLayout.LayoutParams(-1, -1));
        this.f122857r = new c0(subRecordFinishView, this);
        SubRecordBeautyView subRecordBeautyView = new SubRecordBeautyView(context, null);
        ((FrameLayout) findViewById(R.id.m3x)).addView(subRecordBeautyView, new FrameLayout.LayoutParams(-1, -1));
        t tVar = new t(this, subRecordBeautyView, this);
        this.f122855p = tVar;
        Intent intent = ((Activity) context).getIntent();
        o.f(intent, "getIntent(...)");
        l lVar = new l(this, intent);
        lVar.z(new fn2.z(this));
        getPluginList().add(lVar);
        getPluginList().add(r3Var);
        getPluginList().add(wVar);
        getPluginList().add(y3Var);
        getPluginList().add(w3Var);
        getPluginList().add(bVar);
        getPluginList().add(e0Var);
        getPluginList().add(eVar);
        getPluginList().add(g0Var);
        getPluginList().add(tVar);
        d dVar = this.C;
        if (dVar != null) {
            dVar.f379358g = this;
        }
        if (dVar != null) {
            dVar.enable();
        }
    }

    private final View getHeaderParentView() {
        Object value = ((n) this.headerParentView).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final long getMaxMegaVideoDuration() {
        return (((a7) ((k0) n0.c(k0.class))).aa() == 1 ? ((p) ((w00.e) n0.c(w00.e.class))).Ca() : ((a7) ((k0) n0.c(k0.class))).Fa()) * 1000;
    }

    public final void A() {
        VideoTransPara videoTransPara;
        RecordConfigProvider recordConfigProvider = this.B;
        if (recordConfigProvider == null || (videoTransPara = recordConfigProvider.f146462n) == null) {
            return;
        }
        videoTransPara.f66754e = (videoTransPara.f66753d * 16) / 9;
        m2.j("Finder.FinderRecordPluginLayout", "onResume init SightRecordConfig,fix record size:" + videoTransPara.f66753d + 'x' + videoTransPara.f66754e, null);
        ei3.t.f221688a.c(videoTransPara, 0, false);
    }

    public final void B(boolean z16) {
        String string;
        Bundle bundle;
        MultiMediaEditInfoStruct multiMediaEditInfoStruct = new MultiMediaEditInfoStruct();
        RecordConfigProvider recordConfigProvider = this.B;
        if (recordConfigProvider == null || (bundle = recordConfigProvider.M) == null || (string = bundle.getString("post_id")) == null) {
            string = "";
        }
        multiMediaEditInfoStruct.f56393d = multiMediaEditInfoStruct.b("PostId", string, true);
        multiMediaEditInfoStruct.f56394e = multiMediaEditInfoStruct.b("EditId", this.f122849J, true);
        multiMediaEditInfoStruct.f56409t = z16 ? 2L : 1L;
        multiMediaEditInfoStruct.D = 99L;
        multiMediaEditInfoStruct.C = multiMediaEditInfoStruct.b("BeautyInfo", this.f122855p.f25490r.I, true);
        multiMediaEditInfoStruct.k();
    }

    public final void C(boolean z16) {
        k4 k4Var;
        o4 o4Var;
        a aVar;
        int i16;
        lf0.g gVar;
        FinderRecordProfileReportStruct finderRecordProfileReportStruct = new FinderRecordProfileReportStruct();
        finderRecordProfileReportStruct.f54847n = z16 ? 2 : 1;
        dn0.j jVar = this.f122865z;
        if (jVar != null && (gVar = jVar.f215062u) != null) {
            finderRecordProfileReportStruct.f54837d = gVar.optLong("CameraOpenCost");
            finderRecordProfileReportStruct.f54840g = gVar.optLong("REPORT_CREATE_RECORDER");
            finderRecordProfileReportStruct.f54838e = gVar.optLong("CameraFirstFrameCost");
            finderRecordProfileReportStruct.f54839f = gVar.optBoolean("isUseCamera2") ? 2 : 1;
            finderRecordProfileReportStruct.f54841h = gVar.optLong("HighRecordStopWaitTime");
        }
        x xVar = this.f122864y;
        c previewRenderer = xVar != null ? xVar.getPreviewRenderer() : null;
        xi3.b bVar = previewRenderer instanceof xi3.b ? (xi3.b) previewRenderer : null;
        if (bVar != null && (aVar = bVar.f328724p) != null) {
            long j16 = aVar.f328706d;
            int iB = 0;
            if (j16 > 0 && (i16 = aVar.f328704b) != 0) {
                long j17 = aVar.f328707e - j16;
                if (j17 > 0) {
                    iB = fi5.d.b((i16 * 1000.0f) / j17);
                }
            }
            finderRecordProfileReportStruct.f54842i = iB;
            int i17 = aVar.f328704b;
            finderRecordProfileReportStruct.f54843j = i17 == 0 ? 0L : aVar.f328703a / i17;
        }
        if (bVar != null && (k4Var = bVar.f424026v) != null && (o4Var = k4Var.G) != null) {
            finderRecordProfileReportStruct.f54844k = o4Var.f393877a;
            int i18 = o4Var.f393879c;
            finderRecordProfileReportStruct.f54845l = i18 == 0 ? 0L : o4Var.f393878b / i18;
            int i19 = o4Var.f393881e;
            finderRecordProfileReportStruct.f54843j = i19 != 0 ? o4Var.f393880d / i19 : 0L;
            finderRecordProfileReportStruct.f54846m = o4Var.f393882f;
        }
        finderRecordProfileReportStruct.k();
    }

    public final void D(boolean z16) {
        x xVar = this.f122864y;
        if (xVar != null) {
            xVar.f221621i = !z16;
        }
        dn0.j jVar = this.f122865z;
        if (jVar != null) {
            jVar.e();
        }
        r3 r3Var = this.f122851i;
        if (z16) {
            r3Var.a();
        } else {
            r3Var.i(new d5(this));
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) throws Throwable {
        String string;
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        this.B = configProvider;
        this.f122864y = new x(configProvider, this.f122850h);
        A();
        int iD = is4.a.d(getContext(), R.color.a9z);
        ImageView imageView = this.f122853n.f290324d;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_camera_switch, iD));
        this.A = navigator;
        this.B = configProvider;
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((f) jVar).getClass();
        boolean zA = u.a((Activity) context, "android.permission.RECORD_AUDIO", 80, "", "");
        m2.j("MicroMsg.RecordPluginLayout", "checkAudioPermission " + zA + " !", null);
        x xVar = this.f122864y;
        if (xVar != null) {
            xVar.f221621i = !zA;
        }
        o.d(xVar);
        dn0.j jVar2 = new dn0.j(xVar);
        this.f122865z = jVar2;
        if (configProvider.F == 11) {
            long j16 = ((z0) ((m0) n0.c(m0.class))).fa().f66758i * 1000;
            if (j16 >= 1000) {
                dn0.j jVar3 = this.f122865z;
                if (jVar3 != null) {
                    jVar3.f(j16);
                }
            } else {
                dn0.j jVar4 = this.f122865z;
                if (jVar4 != null) {
                    jVar4.f(1000L);
                }
            }
        } else {
            jVar2.f(1000L);
        }
        this.f122851i.b(configProvider);
        Bundle bundle = configProvider.M;
        String string2 = bundle != null ? bundle.getString("KEY_ORIGIN_MUSIC_PATH") : null;
        if (x8.K0(string2)) {
            this.f122859t.d(configProvider, false, false);
            this.f122860u.b(true);
            this.f122860u.setVisibility(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_finder_record_enable_add_audio, 0) == 1 ? 0 : 8);
        } else {
            Bundle bundle2 = configProvider.M;
            if (bundle2 == null || (string = bundle2.getString("KEY_ORIGIN_MUSIC_NAME")) == null) {
                string = "";
            }
            x0 x0VarA = MultiMediaVideoChecker.f147146a.a(string2 != null ? string2 : "");
            if (x0VarA == null || x0VarA.f219713d == 0) {
                m2.e("Finder.FinderRecordPluginLayout", "follow music error, path:" + string2 + ", length:" + w6.l(string2), null);
                onBackPress();
                return;
            }
            AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146496e = (int) System.currentTimeMillis();
            Bundle bundle3 = configProvider.M;
            audioCacheInfo.f146504p = bundle3 != null ? bundle3.getBoolean("KEY_BGM_IF_ORIGIN") : false ? 1 : 2;
            audioCacheInfo.f146501m = true;
            audioCacheInfo.f146507s = true;
            audioCacheInfo.f146500i = string2;
            audioCacheInfo.f146508t = string;
            audioCacheInfo.f146505q = (int) x0VarA.f219713d;
            e eVar = this.f122859t;
            List listC = ph5.b0.c(audioCacheInfo);
            eVar.getClass();
            eVar.f25436h = listC;
            this.G = false;
            this.f122851i.v(R.string.ht_);
            ((t0) t0.f344539d).B(new s4(this));
            this.f122859t.d(configProvider, false, false);
            this.f122859t.a();
            this.f122860u.b(true);
            this.f122860u.setVisibility(0);
        }
        this.f122859t.f25440o = false;
        w3 w3Var = this.f122854o;
        w3Var.getClass();
        w3Var.f290306e.setFocusColor(configProvider.f146463o.f61700s);
        w wVar = this.f122852m;
        wVar.getClass();
        wVar.f290266f = configProvider.F;
        t tVar = this.f122855p;
        tVar.getClass();
        boolean z16 = configProvider.Q.f178381e;
        tVar.f25482g = z16;
        if (z16) {
            View view = tVar.f25480e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin", "initConfig", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin", "initConfig", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tVar.h(tVar.f25483h ? tVar.f25484i : tVar.f25485m);
        } else {
            View view2 = tVar.f25480e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin", "initConfig", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin", "initConfig", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.D.getClass();
        m2.j("Finder.FinderRecordPluginLayout", "configProvider:" + configProvider + ", config:" + ei3.t.f221688a.d(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x08f9  */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // ui3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(ui3.y r33, android.os.Bundle r34) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout.l(ui3.y, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 304 && i17 == 0) {
            q(null);
        } else if (i16 == 304 && i17 == -1) {
            onBackPress();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        if (super.onBackPress()) {
            return true;
        }
        z.p(this, ui3.y.I2, null, 2, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        m2.j("Finder.FinderRecordPluginLayout", "onDetach", null);
        dn0.j jVar = this.f122865z;
        if (jVar != null) {
            jVar.k();
        }
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        if (i16 < 0) {
            return;
        }
        this.f122853n.b((i16 == 90 || i16 == 270) ? i16 == 270 ? 90.0f : -90.0f : i16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() throws JSONException {
        super.onPause();
        m2.j("Finder.FinderRecordPluginLayout", "onPause", null);
        dn0.j jVar = this.f122865z;
        if (jVar != null) {
            jVar.k();
        }
        d dVar = this.C;
        if (dVar != null) {
            dVar.disable();
        }
        yi3.h.f437076a.d(15);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        m2.j("MicroMsg.RecordPluginLayout", "onRequestPermissionsResult requestCode:" + i16 + " permissions:" + permissions + " grantResults:" + grantResults, null);
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (i16 == 80) {
            if (grantResults[0] == 0) {
                D(true);
            } else {
                e1.B(getContext(), is4.a.r(getContext(), R.string.hss), is4.a.r(getContext(), R.string.hsu), is4.a.r(getContext(), R.string.hst), is4.a.r(getContext(), R.string.hsr), false, new t4(this), new u4(this));
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        super.onResume();
        if (this.H) {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((f) jVar).getClass();
            D(u.h((Activity) context, "android.permission.RECORD_AUDIO"));
        }
        A();
        d dVar = this.C;
        if (dVar != null) {
            dVar.enable();
        }
        dn0.j jVar2 = this.f122865z;
        if (jVar2 != null) {
            boolean z16 = jVar2.f215047f;
            t tVar = this.f122855p;
            tVar.f25483h = z16;
            if (tVar.f25482g) {
                tVar.h(z16 ? tVar.f25484i : tVar.f25485m);
            }
            jVar2.h(this.G, Float.valueOf(1.7777778f), v4.f425231d);
        }
        r3 r3Var = this.f122851i;
        r3Var.f290225f.setVisibility(0);
        if (r3Var.f290241y) {
            r3Var.f290223d.bringToFront();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        Rect rect;
        super.onSizeChanged(i16, i17, i18, i19);
        View viewFindViewById = findViewById(R.id.g17);
        View viewFindViewById2 = findViewById(R.id.lpw);
        View viewFindViewById3 = findViewById(R.id.g16);
        View viewFindViewById4 = findViewById(R.id.fwr);
        View viewFindViewById5 = findViewById(R.id.lpn);
        int iC = nk.c(getContext());
        if (getContext() instanceof Activity) {
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            rect = oj.m((Activity) context);
        } else {
            rect = new Rect();
        }
        Rect rect2 = rect;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = viewFindViewById3.getLayoutParams();
        o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        ViewGroup.LayoutParams layoutParams5 = viewFindViewById2.getLayoutParams();
        o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        viewFindViewById4.getViewTreeObserver().addOnGlobalLayoutListener(new nn2.a(viewFindViewById4, i17, this, iC, layoutParams2, (RelativeLayout.LayoutParams) layoutParams5, layoutParams4, viewFindViewById3, rect2, viewFindViewById2, viewFindViewById, viewFindViewById5));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(fn0.b bVar) {
        super.q(bVar);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.b().j());
        sb6.append('_');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        this.f122849J = sb6.toString();
        l lVar = (l) j(l.class);
        if (lVar != null) {
            gc4.h hVar = (gc4.h) lVar.A("21875");
            if (hVar != null) {
                String strB = fc4.b.b(this.B);
                FinderShowInWXProfileStruct finderShowInWXProfileStruct = (FinderShowInWXProfileStruct) hVar.f237277d;
                if (finderShowInWXProfileStruct != null) {
                    finderShowInWXProfileStruct.f54988e = finderShowInWXProfileStruct.b("findercontextid", strB, true);
                }
            }
            gc4.h hVar2 = (gc4.h) lVar.A("21875");
            if (hVar2 != null) {
                String strC = fc4.b.c(this.B);
                FinderShowInWXProfileStruct finderShowInWXProfileStruct2 = (FinderShowInWXProfileStruct) hVar2.f237277d;
                if (finderShowInWXProfileStruct2 != null) {
                    finderShowInWXProfileStruct2.s(strC);
                }
            }
        }
        setBackgroundColor(Color.parseColor("#000000"));
        b bVar2 = this.f122856q;
        bVar2.setVisibility(4);
        if (bVar2.f215088g) {
            this.f122858s.setVisibility(0);
            this.f122857r.setVisibility(0);
        } else {
            bVar2.setVisibility(0);
            this.f122855p.setVisibility(0);
            this.D.a();
        }
        this.I = System.currentTimeMillis();
        pb4.a.a(pb4.a.f326499a, 99, 0, 0L, 0, null, null, null, 124, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        m2.j("Finder.FinderRecordPluginLayout", "release", null);
        dn0.j jVar = this.f122865z;
        if (jVar != null) {
            jVar.d();
        }
        d dVar = this.C;
        if (dVar != null) {
            dVar.disable();
        }
        d dVar2 = this.C;
        if (dVar2 != null) {
            dVar2.f379358g = null;
        }
        this.C = null;
        RecordConfigProvider recordConfigProvider = this.B;
        boolean z16 = false;
        if (recordConfigProvider != null && !recordConfigProvider.f146473y) {
            z16 = true;
        }
        if (z16) {
            ((t0) t0.f344539d).a(new w4(this));
        }
    }

    public final Bundle y(ArrayList arrayList) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelableArrayList("media_list", arrayList);
        RecordConfigProvider recordConfigProvider = this.B;
        bundle2.putString("post_id", (recordConfigProvider == null || (bundle = recordConfigProvider.M) == null) ? null : bundle.getString("post_id"));
        bundle2.putLong("video_max_duration", getMaxMegaVideoDuration());
        bundle2.putLong("video_track_max_duration", getMaxMegaVideoDuration());
        ((a7) ((k0) n0.c(k0.class))).getClass();
        a20 a20Var = a20.f118939a;
        bundle2.putInt("image_max_height", a20Var.N0());
        ((a7) ((k0) n0.c(k0.class))).getClass();
        bundle2.putInt("image_max_width", a20Var.M0());
        bundle2.putInt("image_compress_quality", ((a7) ((k0) n0.c(k0.class))).Ba());
        ((p) ((w00.e) n0.c(w00.e.class))).getClass();
        bundle2.putString("output_dir", j9.f96812m);
        x xVar = this.f122864y;
        bundle2.putBoolean("KEY_MEDIA_MUTE", xVar != null ? xVar.f221621i : false);
        bundle2.putBoolean("KEY_FULLSCREEN", true);
        bundle2.putInt("KEY_MEDIA_SOURCE_FROM", 2);
        bundle2.putString("FINDER_CONTEXT_ID", fc4.b.b(this.B));
        bundle2.putString("FINDER_SESSION_ID", fc4.b.c(this.B));
        bundle2.putString("key_click_tab_context_id", fc4.b.a(this.B));
        bundle2.putParcelable("key_beauty_config", this.f122855p.f25490r);
        return bundle2;
    }

    public final Bundle z() {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        Bundle bundle6 = new Bundle();
        AudioCacheInfo audioCacheInfo = this.f122859t.f25439n;
        if (audioCacheInfo != null) {
            String string = null;
            if (audioCacheInfo.f146507s) {
                RecordConfigProvider recordConfigProvider = this.B;
                bundle6.putString("KEY_ORIGIN_MUSIC_ID", (recordConfigProvider == null || (bundle5 = recordConfigProvider.M) == null) ? null : bundle5.getString("KEY_ORIGIN_MUSIC_ID"));
                RecordConfigProvider recordConfigProvider2 = this.B;
                bundle6.putString("KEY_ORIGIN_MUSIC_NAME", (recordConfigProvider2 == null || (bundle4 = recordConfigProvider2.M) == null) ? null : bundle4.getString("KEY_ORIGIN_MUSIC_NAME"));
                RecordConfigProvider recordConfigProvider3 = this.B;
                bundle6.putString("KEY_ORIGIN_MUSIC_PATH", (recordConfigProvider3 == null || (bundle3 = recordConfigProvider3.M) == null) ? null : bundle3.getString("KEY_ORIGIN_MUSIC_PATH"));
                RecordConfigProvider recordConfigProvider4 = this.B;
                bundle6.putByteArray("KEY_ORIGIN_MUSIC_INFO", (recordConfigProvider4 == null || (bundle2 = recordConfigProvider4.M) == null) ? null : bundle2.getByteArray("KEY_ORIGIN_MUSIC_INFO"));
            }
            bundle6.putParcelable("KEY_SELECT_AUDIO_INFO", audioCacheInfo);
            RecordConfigProvider recordConfigProvider5 = this.B;
            if (recordConfigProvider5 != null && (bundle = recordConfigProvider5.M) != null) {
                string = bundle.getString("KEY_ORIGIN_BGM_URL");
            }
            bundle6.putString("KEY_ORIGIN_BGM_URL", string);
            bundle6.putBoolean("KEY_MEDIA_MUTE", true);
            bundle6.putBoolean("SELECT_MUTE_ORIGIN_KEY", true);
        }
        return bundle6;
    }
}
