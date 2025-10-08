package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import b45.u5;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WebviewFullSnapshotActionReportStruct;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import d30.o0;
import fn0.b;
import gk.u;
import k30.g;
import ki3.b2;
import ki3.c2;
import ki3.f2;
import ki3.j2;
import ki3.p1;
import ki3.q2;
import ki3.t;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n70.b0;
import nt0.w1;
import o30.r;
import p53.s1;
import qq4.a;
import qq4.n;
import qq4.q;
import qr.x0;
import rd5.t0;
import uh3.y;
import ui3.n2;
import ui3.p2;
import ui3.z;
import vj.k6;
import vj.q9;
import vj.y7;
import yi3.h;
import yi3.j;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u00a2\u0006\u0004\b2\u00103J\b\u0010\u0005\u001a\u00020\u0004H\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010!\u001a\u00020\u001c8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010-\u001a\u00020(8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/WebviewScreenShotPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "Lki3/j2;", "", "getLayoutId", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "i", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "getConfigProvider", "()Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "setConfigProvider", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "configProvider", "Lfn0/b;", "m", "Lfn0/b;", "getCaptureInfo", "()Lfn0/b;", "setCaptureInfo", "(Lfn0/b;)V", "captureInfo", "Lki3/q2;", "n", "Lki3/q2;", "getEditCropPhotoPlugin", "()Lki3/q2;", "editCropPhotoPlugin", "Lki3/b2;", "o", "Lki3/b2;", "getEditPhotoWrapper", "()Lki3/b2;", "editPhotoWrapper", "Lki3/p1;", "p", "Lki3/p1;", "getBackToRecordPlugin", "()Lki3/p1;", "backToRecordPlugin", "Lki3/f2;", "q", "Lki3/f2;", "getPhotoControlUI", "()Lki3/f2;", "photoControlUI", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class WebviewScreenShotPluginLayout extends BasePluginLayout implements z, j2 {

    /* renamed from: h */
    public y f146630h;

    /* renamed from: i, reason: from kotlin metadata */
    public RecordConfigProvider configProvider;

    /* renamed from: m, reason: from kotlin metadata */
    public b captureInfo;

    /* renamed from: n, reason: from kotlin metadata */
    public final q2 editCropPhotoPlugin;

    /* renamed from: o, reason: from kotlin metadata */
    public final b2 editPhotoWrapper;

    /* renamed from: p, reason: from kotlin metadata */
    public final p1 backToRecordPlugin;

    /* renamed from: q, reason: from kotlin metadata */
    public final f2 photoControlUI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebviewScreenShotPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View.inflate(context, getLayoutId(), this);
        View viewFindViewById = findViewById(R.id.bet);
        o.f(viewFindViewById, "findViewById(...)");
        new t((EditorInputView) viewFindViewById, this);
        View viewFindViewById2 = findViewById(R.id.d7v);
        o.f(viewFindViewById2, "findViewById(...)");
        p1 p1Var = new p1((ImageView) viewFindViewById2, this);
        this.backToRecordPlugin = p1Var;
        View viewFindViewById3 = findViewById(R.id.d7y);
        o.f(viewFindViewById3, "findViewById(...)");
        q2 q2Var = new q2((ViewGroup) viewFindViewById3, this, this);
        this.editCropPhotoPlugin = q2Var;
        View viewFindViewById4 = findViewById(R.id.kva);
        o.f(viewFindViewById4, "findViewById(...)");
        b2 b2Var = new b2((FrameLayout) viewFindViewById4, this);
        this.editPhotoWrapper = b2Var;
        View viewFindViewById5 = findViewById(R.id.cia);
        o.f(viewFindViewById5, "findViewById(...)");
        f2 f2Var = new f2((ViewGroup) viewFindViewById5, this);
        this.photoControlUI = f2Var;
        View viewFindViewById6 = findViewById(R.id.mqh);
        o.f(viewFindViewById6, "findViewById(...)");
        m2.j("MicroMsg.EditPhotoShadowPlugin", "status bar : " + nk.c(viewFindViewById6.getContext()), null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, viewFindViewById6.getLayoutParams().height + nk.c(viewFindViewById6.getContext()));
        layoutParams.addRule(12, -1);
        viewFindViewById6.setLayoutParams(layoutParams);
        viewFindViewById6.invalidate();
        getPluginList().add(f2Var);
        getPluginList().add(q2Var);
        getPluginList().add(b2Var);
        getPluginList().add(p1Var);
    }

    public final p1 getBackToRecordPlugin() {
        return this.backToRecordPlugin;
    }

    public final b getCaptureInfo() {
        return this.captureInfo;
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final q2 getEditCropPhotoPlugin() {
        return this.editCropPhotoPlugin;
    }

    public final b2 getEditPhotoWrapper() {
        return this.editPhotoWrapper;
    }

    public int getLayoutId() {
        return R.layout.dxt;
    }

    public final f2 getPhotoControlUI() {
        return this.photoControlUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0066  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(uh3.y r18, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r19) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout.k(uh3.y, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }

    @Override // ui3.z
    public void l(ui3.y status, Bundle bundle) throws Resources.NotFoundException {
        o.g(status, "status");
        m2.j("MicroMsg.EditPhotoPluginLayout", "status change to :" + status + " , param :" + bundle, null);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 32) {
            j.f437087a.j(2, 3L);
            onBackPress();
            return;
        }
        f2 f2Var = this.photoControlUI;
        if (iOrdinal == 52) {
            f2Var.setVisibility(0);
            return;
        }
        k6 k6Var = k6.CROP_PHOTO;
        b2 b2Var = this.editPhotoWrapper;
        p1 p1Var = this.backToRecordPlugin;
        if (iOrdinal == 72) {
            p1Var.f290192f.setVisibility(4);
            f2Var.getClass();
            f2Var.f290043i = c2.f289986d;
            f2Var.f290040f.setVisibility(4);
            f2Var.f290041g.setVisibility(0);
            if (b2Var.f289965t == k6Var) {
                return;
            }
            b2Var.f289965t = k6Var;
            q qVar = b2Var.f289962q;
            u uVar = qVar != null ? (u) ((n) qVar).d(k6Var) : null;
            if (uVar != null) {
                uVar.Y = true;
            }
            q qVar2 = b2Var.f289962q;
            if (qVar2 != null) {
                new a((n) qVar2).a(k6Var);
                return;
            }
            return;
        }
        k6 k6Var2 = k6.DEFAULT;
        if (iOrdinal == 85) {
            p1Var.f290192f.setVisibility(0);
            f2Var.getClass();
            f2Var.f290043i = c2.f289987e;
            f2Var.f290040f.setVisibility(0);
            f2Var.f290041g.setVisibility(4);
            b2Var.f289965t = k6Var2;
            q qVar3 = b2Var.f289962q;
            if (qVar3 != null) {
                new a((n) qVar3).b(k6Var, 1, null);
                return;
            }
            return;
        }
        if (iOrdinal == 86) {
            p1Var.f290192f.setVisibility(0);
            b2Var.f289965t = k6Var2;
            q qVar4 = b2Var.f289962q;
            if (qVar4 != null) {
                new a((n) qVar4).b(k6Var, 2, null);
                return;
            }
            return;
        }
        if (iOrdinal != 88) {
            if (iOrdinal != 89) {
                return;
            }
            p1Var.f290192f.setVisibility(0);
            f2Var.setVisibility(0);
            return;
        }
        b2Var.f289965t = k6Var;
        q qVar5 = b2Var.f289962q;
        if (qVar5 != null) {
            new a((n) qVar5).b(k6Var, 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str;
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.EditPhotoPluginLayout", "onActivityResult requestCode:" + i16 + " resultCode:" + i17, null);
        if (i16 == 4 && i17 == -1 && intent != null) {
            q9 q9Var = this.editPhotoWrapper.f289957i;
            y7 y7VarB = q9Var != null ? q9Var.b() : null;
            o.d(y7VarB);
            if (((fs4.n) y7VarB).g()) {
                str = (String) ((oh5.n) this.editPhotoWrapper.f289956h).getValue();
            } else {
                RecordConfigProvider recordConfigProvider = this.configProvider;
                str = recordConfigProvider != null ? recordConfigProvider.D : null;
            }
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            m2.j("MicroMsg.EditPhotoPluginLayout", "select " + stringExtra + " for sending imagePath: " + str, null);
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            o0 o0Var = new o0();
            o0Var.f207679a = 4;
            String str2 = str == null ? "" : str;
            String strS = w1.s();
            boolean z16 = x8.f182599a;
            g gVar = new g(str2, 0, strS == null ? "" : strS, stringExtra == null ? "" : stringExtra, o0Var);
            gVar.f285961i = "webview_screen_shot_send_img";
            ((r) ((x0) n0.c(x0.class))).Ta(gVar);
            ((u5) s1.a()).ma(stringExtra2, stringExtra);
            ((t0) t0.f344539d).B(new n2(this));
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        m2.j("MicroMsg.EditPhotoPluginLayout", "report onBackPress", null);
        WebviewFullSnapshotActionReportStruct webviewFullSnapshotActionReportStruct = new WebviewFullSnapshotActionReportStruct();
        webviewFullSnapshotActionReportStruct.f60044e = 6L;
        webviewFullSnapshotActionReportStruct.f60046g = 1L;
        b2 b2Var = this.editPhotoWrapper;
        q9 q9Var = b2Var.f289957i;
        y7 y7VarB = q9Var != null ? q9Var.b() : null;
        o.d(y7VarB);
        webviewFullSnapshotActionReportStruct.f60045f = (((fs4.n) y7VarB).g() && b2Var.b()) ? 1L : 0L;
        RecordConfigProvider recordConfigProvider = this.configProvider;
        webviewFullSnapshotActionReportStruct.p(recordConfigProvider != null ? recordConfigProvider.W : null);
        webviewFullSnapshotActionReportStruct.k();
        if (super.onBackPress()) {
            return true;
        }
        g0.INSTANCE.idkeyStat(985L, 124L, 1L, false);
        h hVar = h.f437076a;
        hVar.n("KEY_AFTER_EDIT_INT", 0);
        hVar.h();
        b0 b0Var = (b0) n0.c(b0.class);
        Context context = getContext();
        p2 p2Var = new p2(this);
        ((m70.g) b0Var).getClass();
        ExportFileUtil.h(context, p2Var);
        y yVar = this.f146630h;
        if (yVar == null) {
            return true;
        }
        y.a(yVar, 0, null, 2, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        lp1.g.f299044a.j("SnsPublishProcess", "mediaEditPageStaytime_", Long.valueOf(getBrowserTimeMs()), jp1.u.f281697e);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x00b4  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(fn0.b r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout.q(fn0.b):void");
    }

    public final void setCaptureInfo(b bVar) {
        this.captureInfo = bVar;
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.configProvider = recordConfigProvider;
    }
}
