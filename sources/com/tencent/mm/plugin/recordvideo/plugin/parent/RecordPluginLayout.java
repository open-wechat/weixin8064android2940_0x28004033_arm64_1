package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ei3.e;
import ei3.t;
import f50.j;
import g70.f;
import is4.a;
import java.util.List;
import ki3.a3;
import ki3.d3;
import ki3.r3;
import ki3.s3;
import ki3.u3;
import ki3.y3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lp1.g;
import mu0.r;
import org.chromium.base.BaseSwitches;
import org.json.JSONException;
import ph5.c0;
import pp4.u;
import rd5.t0;
import tw4.e1;
import uh3.y;
import ui3.b2;
import ui3.s1;
import ui3.t1;
import ui3.u1;
import ui3.v1;
import ui3.w1;
import ui3.z;
import v63.d;
import yi3.h;
import yy0.o1;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/RecordPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "Lf50/j;", "Lcom/tencent/mm/media/widget/camerarecordview/preview/CameraPreviewGLSurfaceView;", "h", "Lcom/tencent/mm/media/widget/camerarecordview/preview/CameraPreviewGLSurfaceView;", "getPreviewPlugin", "()Lcom/tencent/mm/media/widget/camerarecordview/preview/CameraPreviewGLSurfaceView;", "previewPlugin", "Lki3/r3;", "i", "Lki3/r3;", "getRecordPlugin", "()Lki3/r3;", "recordPlugin", "Ldn0/j;", "s", "Ldn0/j;", "getRecordController", "()Ldn0/j;", "setRecordController", "(Ldn0/j;)V", "recordController", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "u", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "getConfigProvider", "()Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "setConfigProvider", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "configProvider", "Lv63/d;", BaseSwitches.V, "Lv63/d;", "getOrientationEventListener", "()Lv63/d;", "setOrientationEventListener", "(Lv63/d;)V", "orientationEventListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class RecordPluginLayout extends BasePluginLayout implements z, j {

    /* renamed from: x */
    public static final /* synthetic */ int f146615x = 0;

    /* renamed from: h, reason: from kotlin metadata */
    public final CameraPreviewGLSurfaceView previewPlugin;

    /* renamed from: i, reason: from kotlin metadata */
    public final r3 recordPlugin;

    /* renamed from: m */
    public final s3 f146618m;

    /* renamed from: n */
    public final a3 f146619n;

    /* renamed from: o */
    public final y3 f146620o;

    /* renamed from: p */
    public final d3 f146621p;

    /* renamed from: q */
    public final u3 f146622q;

    /* renamed from: r */
    public e f146623r;

    /* renamed from: s, reason: from kotlin metadata */
    public dn0.j recordController;

    /* renamed from: t */
    public y f146625t;

    /* renamed from: u, reason: from kotlin metadata */
    public RecordConfigProvider configProvider;

    /* renamed from: v */
    public d orientationEventListener;

    /* renamed from: w */
    public boolean f146628w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RecordPluginLayout(android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final d getOrientationEventListener() {
        return this.orientationEventListener;
    }

    public final CameraPreviewGLSurfaceView getPreviewPlugin() {
        return this.previewPlugin;
    }

    public final dn0.j getRecordController() {
        return this.recordController;
    }

    public final r3 getRecordPlugin() {
        return this.recordPlugin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        dn0.j jVar;
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        boolean zContains = c0.i(1, 2, 4).contains(Integer.valueOf(configProvider.F));
        t tVar = t.f221688a;
        if (zContains) {
            if (configProvider.f146462n == null) {
                configProvider.f146462n = new SightParams(configProvider.F, 0).f140016f;
            }
            VideoTransPara videoTransPara = configProvider.f146462n;
            if (videoTransPara != null) {
                m2.j("MicroMsg.RecordPluginLayout", "initLogic init SightRecordConfig ", null);
                tVar.c(videoTransPara, configProvider.F, true);
                if (videoTransPara.K == 1) {
                    yi3.j.f437087a.f(1);
                } else if (videoTransPara.f66752J == 1) {
                    yi3.j.f437087a.f(2);
                }
            }
        }
        this.f146625t = navigator;
        this.configProvider = configProvider;
        this.f146623r = new e(configProvider, this.previewPlugin);
        if (configProvider.f146468t.booleanValue()) {
            h70.j jVar2 = (h70.j) n0.c(h70.j.class);
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((f) jVar2).getClass();
            boolean zA = u.a((Activity) context, "android.permission.RECORD_AUDIO", 80, "", "");
            m2.j("MicroMsg.RecordPluginLayout", "checkAudioPermission " + zA + " !", null);
            e eVar = this.f146623r;
            if (eVar != null) {
                eVar.f221621i = !zA;
            }
        } else {
            m2.j("MicroMsg.RecordPluginLayout", "jump check audio permission", null);
        }
        e eVar2 = this.f146623r;
        o.d(eVar2);
        dn0.j jVar3 = new dn0.j(eVar2);
        this.recordController = jVar3;
        if (configProvider.F == 11) {
            long j16 = r.Ka().Na().f66758i * 1000;
            if (j16 >= 1000) {
                dn0.j jVar4 = this.recordController;
                if (jVar4 != null) {
                    jVar4.f(j16);
                }
            } else {
                dn0.j jVar5 = this.recordController;
                if (jVar5 != null) {
                    jVar5.f(1000L);
                }
            }
        } else {
            int i16 = configProvider.f146472x;
            if (i16 > 0) {
                jVar3.f(i16);
            } else {
                jVar3.f(1000L);
            }
        }
        if (o1.O && (jVar = this.recordController) != null) {
            jVar.f215043b.k(new t1(this));
        }
        r3 r3Var = this.recordPlugin;
        r3Var.b(configProvider);
        a3 a3Var = this.f146619n;
        a3Var.getClass();
        Boolean enableAlbum = configProvider.f146470v;
        o.f(enableAlbum, "enableAlbum");
        a3Var.f289940f = enableAlbum.booleanValue();
        a3Var.f289941g = configProvider.F;
        s3 s3Var = this.f146618m;
        s3Var.getClass();
        s3Var.f290266f = configProvider.F;
        d3 d3Var = this.f146621p;
        d3Var.getClass();
        XEffectConfig xEffectConfig = configProvider.Q;
        boolean z16 = xEffectConfig.f178381e;
        d3Var.f290005g = z16;
        WeImageView weImageView = d3Var.f290002d;
        if (z16) {
            weImageView.setVisibility(0);
            d3Var.a(d3Var.f290006h ? d3Var.f290007i : d3Var.f290008m);
        } else {
            weImageView.setVisibility(8);
        }
        u3 u3Var = this.f146622q;
        u3Var.getClass();
        boolean z17 = xEffectConfig.f178382f;
        u3Var.f290289f = z17;
        ImageView imageView = u3Var.f290287d;
        if (z17) {
            imageView.setVisibility(0);
            u3Var.f290290g = true;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_BEAUTIFY_ENABLE", true);
            u3Var.f290288e.l(ui3.y.f373247u, bundle);
        } else {
            imageView.setVisibility(8);
        }
        Boolean enableAlbum2 = configProvider.f146470v;
        o.f(enableAlbum2, "enableAlbum");
        int i17 = enableAlbum2.booleanValue() ? 0 : 8;
        if (a3Var.f289940f) {
            a3Var.f289938d.setVisibility(i17);
        }
        m2.j("MicroMsg.RecordPluginLayout", "configProvider:" + configProvider + ", config:" + tVar.d(), null);
        String captureHint = configProvider.R;
        o.f(captureHint, "captureHint");
        if (captureHint.length() > 0) {
            String captureHint2 = configProvider.R;
            o.f(captureHint2, "captureHint");
            r3Var.f290226g.setText(captureHint2);
        }
        yi3.j jVar6 = yi3.j.f437087a;
        e eVar3 = this.f146623r;
        boolean zG = eVar3 != null ? eVar3.g() : 0;
        m2.j("MicroMsg.VideoWidgetReporter", "setRecordDaemon >> type: " + zG, null);
        yi3.j.f437088b.f57473h = zG ^ 1;
        e eVar4 = this.f146623r;
        boolean zC = eVar4 != null ? eVar4.c() : 0;
        m2.j("MicroMsg.VideoWidgetReporter", "setRecordCpuCrop >> type: " + zC, null);
        yi3.j.f437088b.f57472g = zC ^ 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x023a  */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v15 */
    @Override // ui3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(ui3.y r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout.l(ui3.y, android.os.Bundle):void");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        StringBuilder sb6 = new StringBuilder("onConfigurationChanged:");
        sb6.append(configuration);
        sb6.append(" layout:");
        sb6.append(configuration != null ? Integer.valueOf(configuration.screenLayout) : null);
        m2.j("MicroMsg.RecordPluginLayout", sb6.toString(), null);
        super.onConfigurationChanged(configuration);
        RecordConfigProvider recordConfigProvider = this.configProvider;
        if (recordConfigProvider != null) {
            t tVar = t.f221688a;
            VideoTransPara videoParam = recordConfigProvider.f146462n;
            o.f(videoParam, "videoParam");
            tVar.c(videoParam, recordConfigProvider.F, true);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        m2.j("MicroMsg.RecordPluginLayout", "onDetach", null);
        dn0.j jVar = this.recordController;
        if (jVar != null) {
            jVar.k();
        }
        g.f299044a.j("SnsPublishProcess", "cameraPageStaytime_", Long.valueOf(getBrowserTimeMs()), jp1.u.f281697e);
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        if (i16 < 0) {
            return;
        }
        this.f146620o.b((i16 == 90 || i16 == 270) ? i16 == 270 ? 90.0f : -90.0f : i16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() throws JSONException {
        super.onPause();
        m2.j("MicroMsg.RecordPluginLayout", "onPause", null);
        dn0.j jVar = this.recordController;
        if (jVar != null) {
            jVar.k();
        }
        d dVar = this.orientationEventListener;
        if (dVar != null) {
            dVar.disable();
        }
        h.f437076a.d(15);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        m2.j("MicroMsg.RecordPluginLayout", "onRequestPermissionsResult requestCode:" + i16 + " permissions:" + permissions + " grantResults:" + grantResults, null);
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (i16 == 80) {
            if (grantResults[0] == 0) {
                y(true);
            } else {
                e1.B(getContext(), a.r(getContext(), R.string.hss), a.r(getContext(), R.string.hsu), a.r(getContext(), R.string.hst), a.r(getContext(), R.string.hsr), false, new u1(this), new v1(this));
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        RecordConfigProvider recordConfigProvider;
        VideoTransPara videoTransPara;
        super.onResume();
        if (this.f146628w) {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((f) jVar).getClass();
            y(u.h((Activity) context, "android.permission.RECORD_AUDIO"));
        }
        d dVar = this.orientationEventListener;
        if (dVar != null) {
            dVar.enable();
        }
        dn0.j jVar2 = this.recordController;
        if (jVar2 != null) {
            List listI = c0.i(1, 2);
            RecordConfigProvider recordConfigProvider2 = this.configProvider;
            if (ph5.n0.M(listI, recordConfigProvider2 != null ? Integer.valueOf(recordConfigProvider2.F) : null) && (recordConfigProvider = this.configProvider) != null && (videoTransPara = recordConfigProvider.f146462n) != null) {
                m2.j("MicroMsg.RecordPluginLayout", "onResume init SightRecordConfig", null);
                t tVar = t.f221688a;
                RecordConfigProvider recordConfigProvider3 = this.configProvider;
                tVar.c(videoTransPara, recordConfigProvider3 != null ? recordConfigProvider3.F : 0, true);
            }
            boolean z16 = jVar2.f215047f;
            d3 d3Var = this.f146621p;
            d3Var.f290006h = z16;
            if (d3Var.f290005g) {
                d3Var.a(z16 ? d3Var.f290007i : d3Var.f290008m);
            }
            dn0.j.i(jVar2, false, null, new s1(jVar2), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        m2.j("MicroMsg.RecordPluginLayout", "release", null);
        dn0.j jVar = this.recordController;
        if (jVar != null) {
            jVar.d();
        }
        d dVar = this.orientationEventListener;
        if (dVar != null) {
            dVar.disable();
        }
        d dVar2 = this.orientationEventListener;
        if (dVar2 != null) {
            dVar2.f379358g = null;
        }
        this.orientationEventListener = null;
        RecordConfigProvider recordConfigProvider = this.configProvider;
        boolean z16 = false;
        if (recordConfigProvider != null && !recordConfigProvider.f146473y) {
            z16 = true;
        }
        if (z16) {
            ((t0) t0.f344539d).g(new w1(this));
        }
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.configProvider = recordConfigProvider;
    }

    public final void setOrientationEventListener(d dVar) {
        this.orientationEventListener = dVar;
    }

    public final void setRecordController(dn0.j jVar) {
        this.recordController = jVar;
    }

    public final void y(boolean z16) {
        e eVar = this.f146623r;
        if (eVar != null) {
            eVar.f221621i = !z16;
        }
        dn0.j jVar = this.recordController;
        if (jVar != null) {
            jVar.e();
        }
        r3 r3Var = this.recordPlugin;
        if (z16) {
            r3Var.a();
        } else {
            r3Var.i(new b2(this));
        }
    }
}
