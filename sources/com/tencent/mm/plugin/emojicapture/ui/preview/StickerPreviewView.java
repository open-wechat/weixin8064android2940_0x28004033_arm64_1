package com.tencent.mm.plugin.emojicapture.ui.preview;

import ah0.v;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.R;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLTextureView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.emojicapture.ui.editor.text.FontAnimTextView;
import com.tencent.mm.plugin.mmsight.ui.CameraFrontSightView;
import com.tencent.mm.plugin.mmsight.ui.MMSightCaptureTouchView;
import com.tencent.mm.sticker.loader.StickerLoadInfo;
import com.tencent.mm.sticker.ui.view.CaptureStickerHint;
import com.tencent.mm.ui.nk;
import cv1.n;
import dn0.j;
import hn0.q;
import hv1.t;
import jn0.a;
import jv1.d;
import jv1.h;
import jv1.i;
import jv1.k;
import jv1.l;
import jv1.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import pm0.c;
import uu1.b;
import v63.w;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0017\u0010\u0018B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0017\u0010\u0019J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Ljn0/a;", "", "url", "Loh5/f0;", "setStickerUrl", "", "getRecordScene", "getResolutionLimit", "Lfn0/a;", "getEncodeConfig", "Lcom/tencent/mm/modelcontrol/VideoTransPara;", "getVideoTransPara", "Lhn0/q;", "getCameraPreviewView", "Lpm0/c;", "getPreviewRenderer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerPreviewView extends ConstraintLayout implements a {
    public final View A;
    public final CaptureStickerHint B;
    public final FontAnimTextView C;
    public final j D;
    public final t E;
    public final int F;
    public final int G;
    public final Rect H;
    public boolean I;

    /* renamed from: J */
    public String f93249J;
    public final jv1.j K;

    /* renamed from: v */
    public final String f93250v;

    /* renamed from: w */
    public final ViewGroup f93251w;

    /* renamed from: x */
    public final CameraPreviewGLTextureView f93252x;

    /* renamed from: y */
    public final CameraFrontSightView f93253y;

    /* renamed from: z */
    public final View f93254z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerPreviewView(Context context, AttributeSet attributeSet, int i16) throws JSONException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93250v = "MicroMsg.StickerPreviewView";
        this.E = new t(0, 1, null);
        this.H = new Rect();
        this.f93249J = "";
        jv1.j jVar = new jv1.j(this);
        this.K = jVar;
        View.inflate(context, R.layout.cvy, this);
        this.F = getResources().getDimensionPixelSize(R.dimen.vd);
        this.G = getResources().getDimensionPixelSize(R.dimen.cc);
        View viewFindViewById = findViewById(R.id.nir);
        o.f(viewFindViewById, "findViewById(...)");
        this.f93251w = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.niz);
        o.f(viewFindViewById2, "findViewById(...)");
        CameraPreviewGLTextureView cameraPreviewGLTextureView = (CameraPreviewGLTextureView) viewFindViewById2;
        this.f93252x = cameraPreviewGLTextureView;
        View viewFindViewById3 = findViewById(R.id.niq);
        o.f(viewFindViewById3, "findViewById(...)");
        CameraFrontSightView cameraFrontSightView = (CameraFrontSightView) viewFindViewById3;
        this.f93253y = cameraFrontSightView;
        View viewFindViewById4 = findViewById(R.id.niy);
        o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.niv);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f93254z = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.nis);
        o.f(viewFindViewById6, "findViewById(...)");
        this.A = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.niw);
        o.f(viewFindViewById7, "findViewById(...)");
        View viewFindViewById8 = findViewById(R.id.nit);
        o.f(viewFindViewById8, "findViewById(...)");
        n.d((ImageView) viewFindViewById8, R.raw.icons_filled_camera_switch, -1);
        View viewFindViewById9 = findViewById(R.id.nj9);
        o.f(viewFindViewById9, "findViewById(...)");
        ((Guideline) viewFindViewById9).setGuidelineEnd(nk.c(context) + getResources().getDimensionPixelOffset(R.dimen.d7));
        View viewFindViewById10 = findViewById(R.id.nj1);
        o.f(viewFindViewById10, "findViewById(...)");
        this.B = (CaptureStickerHint) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.nj7);
        o.f(viewFindViewById11, "findViewById(...)");
        this.C = (FontAnimTextView) viewFindViewById11;
        int iB = is4.a.b(context, 120);
        cameraFrontSightView.b(iB, iB);
        cameraPreviewGLTextureView.setOpaque(false);
        this.D = new j(this);
        ((MMSightCaptureTouchView) viewFindViewById4).setTouchCallback(new d(this));
        viewFindViewById5.setOnClickListener(new h(context, this));
        viewFindViewById6.setOnClickListener(new i(this));
        pu4.i.f330806a.e(jVar);
        ou4.j jVar2 = new ou4.j();
        StringBuilder sb6 = new StringBuilder();
        String str = pu4.i.f330809d;
        sb6.append(str);
        sb6.append("preview/");
        String string = sb6.toString();
        o.g(string, "<set-?>");
        jVar2.f322570c = string;
        jVar2.b(str + "preview/");
        A(jVar2);
    }

    public final void A(ou4.j jVar) {
        v.V(new k(jVar, this));
        this.f93252x.t(new l(this, jVar));
    }

    @Override // jn0.a
    public boolean c() {
        return ((uu1.a) b.f375670b.a()).f375666b;
    }

    @Override // jn0.a
    public q getCameraPreviewView() {
        return this.f93252x;
    }

    @Override // jn0.a
    public VideoTransPara getDaemonVideoTransPara() {
        return getVideoTransPara();
    }

    @Override // jn0.a
    public fn0.a getEncodeConfig() {
        return new m();
    }

    @Override // jn0.a
    public c getPreviewRenderer() {
        return this.E;
    }

    @Override // jn0.a
    public /* bridge */ /* synthetic */ c getRecordRenderer() {
        return null;
    }

    @Override // jn0.d
    public int getRecordScene() {
        return 10;
    }

    @Override // jn0.a
    public /* bridge */ /* synthetic */ kn0.b getRecorder() {
        return null;
    }

    @Override // jn0.d
    public int getResolutionLimit() {
        return ((uu1.a) b.f375670b.a()).f375665a;
    }

    @Override // jn0.a
    public VideoTransPara getVideoTransPara() {
        VideoTransPara videoTransPara = w.f379439d.f379370b;
        return videoTransPara != null ? videoTransPara : new VideoTransPara();
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (i16 == i18 || i16 <= 0) {
            return;
        }
        int width = getWidth();
        int i26 = this.F;
        int i27 = (width - i26) / 2;
        int i28 = this.G;
        Rect previewRect = this.H;
        previewRect.set(i27, i28, i27 + i26, i26 + i28);
        t tVar = this.E;
        tVar.getClass();
        o.g(previewRect, "previewRect");
        tVar.B.set(previewRect);
    }

    public final void setStickerUrl(String url) {
        o.g(url, "url");
        this.f93249J = url;
        pu4.i iVar = pu4.i.f330806a;
        StickerLoadInfo stickerLoadInfo = new StickerLoadInfo(1);
        stickerLoadInfo.f183210i = url;
        iVar.d(stickerLoadInfo);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerPreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
