package com.tencent.mm.plugin.emojicapture.ui.capture;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import av1.r;
import av1.s;
import av1.v;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureGLTextureView;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI;
import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.plugin.mmsight.ui.CameraFrontSightView;
import com.tencent.mm.plugin.mmsight.ui.MMSightCaptureTouchView;
import com.tencent.mm.plugin.mmsight.ui.MMSightRecordButton;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import dn0.j;
import ev1.d;
import ev1.d0;
import ev1.e;
import ev1.e0;
import ev1.f;
import ev1.g;
import ev1.h;
import ev1.i;
import ev1.k;
import ev1.m;
import ev1.p;
import ev1.q;
import ev1.u;
import fv1.c0;
import hv1.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import jn0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import v63.w;
import vn.v1;
import vs4.c;
import vu1.b;
import wq4.dw3;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B!\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0006\u0010+\u001a\u00020\u0006\u00a2\u0006\u0004\b,\u0010-B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\b,\u0010.J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer;", "Landroid/widget/RelativeLayout;", "Lvu1/b;", "Ljn0/a;", "Lcom/tencent/mm/plugin/emojicapture/ui/capture/CaptureDecoration;", "getDecoration", "", "visibility", "Loh5/f0;", "setVisibility", "getResolutionLimit", "Lfn0/a;", "getEncodeConfig", "Lcom/tencent/mm/modelcontrol/VideoTransPara;", "getVideoTransPara", "Lhn0/q;", "getCameraPreviewView", "Lpm0/c;", "getRecordRenderer", "getPreviewRenderer", "Lkn0/b;", "getRecorder", "getRecordScene", "Lvu1/a;", "t", "Lvu1/a;", "getPresenter", "()Lvu1/a;", "setPresenter", "(Lvu1/a;)V", "presenter", "Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "u", "Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "getReporter", "()Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "setReporter", "(Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;)V", "reporter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CaptureContainer extends RelativeLayout implements b, a {
    public static final /* synthetic */ int I0 = 0;

    /* renamed from: d */
    public final String f93099d;

    /* renamed from: e */
    public final ViewGroup f93100e;

    /* renamed from: f */
    public EmojiCaptureGLTextureView f93101f;

    /* renamed from: g */
    public l f93102g;

    /* renamed from: h */
    public final MMSightRecordButton f93103h;

    /* renamed from: i */
    public final View f93104i;

    /* renamed from: m */
    public final View f93105m;

    /* renamed from: n */
    public final EditorStickerView f93106n;

    /* renamed from: o */
    public final View f93107o;

    /* renamed from: p */
    public final CaptureDecoration f93108p;

    /* renamed from: q */
    public final CameraFrontSightView f93109q;

    /* renamed from: r */
    public final TextView f93110r;

    /* renamed from: s */
    public final TextView f93111s;

    /* renamed from: t, reason: from kotlin metadata */
    public vu1.a presenter;

    /* renamed from: u, reason: from kotlin metadata */
    public EmojiCaptureReporter reporter;

    /* renamed from: v */
    public dw3 f93114v;

    /* renamed from: w */
    public boolean f93115w;

    /* renamed from: x */
    public final Runnable f93116x;

    /* renamed from: y */
    public final j f93117y;

    /* renamed from: z */
    public boolean f93118z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptureContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93099d = "MicroMsg.CaptureContainer";
        this.f93102g = new l();
        this.f93116x = new p(this);
        View.inflate(context, R.layout.a5z, this);
        View viewFindViewById = findViewById(R.id.da4);
        o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f93100e = viewGroup;
        View viewFindViewById2 = findViewById(R.id.d_s);
        o.f(viewFindViewById2, "findViewById(...)");
        MMSightRecordButton mMSightRecordButton = (MMSightRecordButton) viewFindViewById2;
        this.f93103h = mMSightRecordButton;
        View viewFindViewById3 = findViewById(R.id.b6l);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f93104i = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.b6p);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f93105m = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.p5e);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f93107o = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.b6n);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f93108p = (CaptureDecoration) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.b6q);
        o.f(viewFindViewById7, "findViewById(...)");
        CameraFrontSightView cameraFrontSightView = (CameraFrontSightView) viewFindViewById7;
        this.f93109q = cameraFrontSightView;
        View viewFindViewById8 = findViewById(R.id.b6u);
        o.f(viewFindViewById8, "findViewById(...)");
        View viewFindViewById9 = findViewById(R.id.da1);
        o.f(viewFindViewById9, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById9;
        this.f93110r = textView;
        View viewFindViewById10 = findViewById(R.id.da6);
        o.f(viewFindViewById10, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById10;
        this.f93111s = textView2;
        View viewFindViewById11 = findViewById(R.id.dab);
        o.f(viewFindViewById11, "findViewById(...)");
        EditorStickerView editorStickerView = (EditorStickerView) viewFindViewById11;
        this.f93106n = editorStickerView;
        int iB = is4.a.b(context, 120);
        cameraFrontSightView.b(iB, iB);
        this.f93101f = new EmojiCaptureGLTextureView(context);
        j jVar = new j(this);
        this.f93117y = jVar;
        jVar.f(600L);
        viewGroup.addView(this.f93101f);
        this.f93101f.setOpaque(false);
        mMSightRecordButton.setHighLightOuter(getResources().getColor(R.color.ki));
        mMSightRecordButton.setInnerColor(getResources().getColor(R.color.f));
        mMSightRecordButton.setLongPressCallback(new e(this));
        mMSightRecordButton.setSimpleTapCallback(new f(this));
        mMSightRecordButton.setLongPressScrollCallback(new g(this));
        ((MMSightCaptureTouchView) viewFindViewById8).setTouchCallback(new h(this));
        viewFindViewById3.setOnClickListener(new i(this));
        viewFindViewById4.setOnClickListener(new ev1.j(this));
        textView2.setOnClickListener(new k(this, context));
        editorStickerView.setSelectionCallback(new ev1.l(this, context));
        editorStickerView.setVisibility(8);
        textView.setAlpha(0.0f);
        post(new m(this));
        if (c.a()) {
            viewFindViewById3.setOnLongClickListener(new d(context, this));
        } else {
            String str = z.f182616a;
        }
    }

    public static final void a(CaptureContainer captureContainer, fn0.b bVar) throws IOException {
        boolean z16;
        String str = captureContainer.f93099d;
        m2.j(str, "stopRecord: videoRecorder stop", null);
        EmojiCaptureReporter emojiCaptureReporter = captureContainer.reporter;
        if (emojiCaptureReporter != null) {
            emojiCaptureReporter.f93059y = captureContainer.f93118z;
        }
        captureContainer.f93117y.k();
        if (w6.k(bVar.f231923a) && !w6.k(bVar.f231924b) && !x8.K0(bVar.f231924b)) {
            f50.l lVar = (f50.l) n0.c(f50.l.class);
            String str2 = bVar.f231923a;
            ((e50.i) lVar).getClass();
            Bitmap bitmapP = s63.d.p(str2);
            m2.j(str, "retry get video thumb:" + bitmapP + ", videoPath:" + bVar.f231923a + ", thumbPath:" + bVar.f231924b, null);
            if (bitmapP != null) {
                x.z0(bitmapP, 80, Bitmap.CompressFormat.JPEG, bVar.f231924b, true);
            }
        }
        if (!w6.k(bVar.f231924b)) {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markVideoRecordNoThumb", null);
            g0.INSTANCE.B(1012L, 11L, 1L);
        }
        vu1.a aVar = captureContainer.presenter;
        if (aVar != null) {
            boolean z17 = captureContainer.f93118z;
            av1.g gVar = (av1.g) aVar;
            m2.j("MicroMsg.CapturePresenter", "stopRecord: videoRecorder stop", null);
            String str3 = bVar.f231923a;
            yu1.b bVar2 = gVar.f9550j;
            bVar2.getClass();
            o.g(str3, "<set-?>");
            bVar2.f439722c = str3;
            String str4 = bVar.f231924b;
            o.g(str4, "<set-?>");
            bVar2.f439723d = str4;
            b bVar3 = gVar.f9542b;
            bVar2.f439725f = bVar3.getF93108p().getTextColor();
            ou4.j jVar = bVar2.f439724e;
            boolean z18 = (jVar != null ? jVar.f322576i : null) == null;
            bVar2.f439726g = z18;
            bVar2.f439727h = (z18 && z17) ? false : true;
            bVar2.f439728i = bVar3.getF93108p().getA();
            Matrix attachEmojiMatrix = bVar3.getF93108p().getAttachEmojiMatrix();
            o.g(attachEmojiMatrix, "<set-?>");
            bVar2.f439729j = attachEmojiMatrix;
            cv1.m mVar = (cv1.m) gVar.f9543c;
            mVar.getClass();
            EmojiCaptureUI emojiCaptureUI = mVar.f206415b;
            m2.j(emojiCaptureUI.f93064e, "prepareEditor " + bVar2.f439722c, null);
            String videoPath = bVar2.f439722c;
            o.g(videoPath, "videoPath");
            if (w6.l(videoPath) <= 0) {
                z16 = false;
            } else {
                fo.c cVar = new fo.c();
                try {
                    try {
                        cVar.k(videoPath);
                        if (cVar.d() < 1) {
                            try {
                                cVar.g();
                            } catch (Exception e16) {
                                m2.n("MicroMsg.EmojiCaptureUtil", e16, "checkVideoValid, release extractor error", new Object[0]);
                            }
                        } else {
                            int iD = cVar.d();
                            for (int i16 = 0; i16 < iD; i16++) {
                                MediaFormat mediaFormatE = cVar.e(i16);
                                o.f(mediaFormatE, "getTrackFormat(...)");
                                if (mediaFormatE.containsKey("mime")) {
                                    String string = mediaFormatE.getString("mime");
                                    if (string != null && wk5.n0.y(string, "video", false)) {
                                        try {
                                            cVar.g();
                                        } catch (Exception e17) {
                                            m2.n("MicroMsg.EmojiCaptureUtil", e17, "checkVideoValid, release extractor error", new Object[0]);
                                        }
                                        z16 = true;
                                        break;
                                    }
                                }
                            }
                            try {
                                cVar.g();
                            } catch (Exception e18) {
                                m2.n("MicroMsg.EmojiCaptureUtil", e18, "checkVideoValid, release extractor error", new Object[0]);
                            }
                        }
                    } catch (Exception e19) {
                        m2.n("MicroMsg.EmojiCaptureUtil", e19, "checkVideoValid error", new Object[0]);
                        try {
                            cVar.g();
                        } catch (Exception e26) {
                            m2.n("MicroMsg.EmojiCaptureUtil", e26, "checkVideoValid, release extractor error", new Object[0]);
                        }
                    }
                    z16 = false;
                } finally {
                }
            }
            if (!z16) {
                m2.j(emojiCaptureUI.f93064e, "prepareEditor: video invalid", null);
                EmojiCaptureReporter.c(2, 1);
                m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markVideoRecordFailed", null);
                g0.INSTANCE.B(1012L, 10L, 1L);
                mVar.d();
                return;
            }
            CaptureEditorContainer captureEditorContainer = emojiCaptureUI.f93066g;
            if (captureEditorContainer != null) {
                captureEditorContainer.setVisibility(0);
            }
            CaptureEditorContainer captureEditorContainer2 = emojiCaptureUI.f93066g;
            if (captureEditorContainer2 != null) {
                captureEditorContainer2.setAlpha(0.0f);
            }
            vu1.c cVar2 = emojiCaptureUI.f93068i;
            if (cVar2 != null) {
                v vVar = (v) cVar2;
                m2.j("MicroMsg.EditorPresenter", "setup", null);
                vVar.f9603m = bVar2;
                boolean z19 = bVar2.f439727h;
                vVar.f9601k = z19;
                vVar.f9597g = bVar2.f439725f;
                String videoPath2 = bVar2.f439722c;
                boolean z26 = bVar2.f439726g;
                r rVar = new r(vVar);
                CaptureEditorContainer captureEditorContainer3 = (CaptureEditorContainer) vVar.f9592b;
                captureEditorContainer3.getClass();
                o.g(videoPath2, "videoPath");
                Context context = captureEditorContainer3.getContext();
                o.f(context, "getContext(...)");
                EmojiVideoPlayTextureView emojiVideoPlayTextureView = new EmojiVideoPlayTextureView(context);
                captureEditorContainer3.f93155h = emojiVideoPlayTextureView;
                captureEditorContainer3.f93154g.addView(emojiVideoPlayTextureView);
                EmojiVideoPlayTextureView emojiVideoPlayTextureView2 = captureEditorContainer3.f93155h;
                if (emojiVideoPlayTextureView2 != null) {
                    emojiVideoPlayTextureView2.setRemoveBgEnable(z26);
                }
                EmojiVideoPlayTextureView emojiVideoPlayTextureView3 = captureEditorContainer3.f93155h;
                if (emojiVideoPlayTextureView3 != null) {
                    emojiVideoPlayTextureView3.setRemoveBackground(z19);
                }
                EmojiVideoPlayTextureView emojiVideoPlayTextureView4 = captureEditorContainer3.f93155h;
                if (emojiVideoPlayTextureView4 != null) {
                    emojiVideoPlayTextureView4.setVideoCallback(captureEditorContainer3.D);
                }
                EmojiVideoPlayTextureView emojiVideoPlayTextureView5 = captureEditorContainer3.f93155h;
                if (emojiVideoPlayTextureView5 != null) {
                    emojiVideoPlayTextureView5.setVideoPath(videoPath2);
                }
                EmojiVideoPlayTextureView emojiVideoPlayTextureView6 = captureEditorContainer3.f93155h;
                if (emojiVideoPlayTextureView6 != null) {
                    emojiVideoPlayTextureView6.setAlpha(0.0f);
                }
                Drawable drawable = captureEditorContainer3.f93167w;
                ImageView imageView = captureEditorContainer3.f93162r;
                View view = captureEditorContainer3.f93159o;
                if (z26) {
                    view.setEnabled(true);
                    View view2 = captureEditorContainer3.f93159o;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer", "setup", "(Lcom/tencent/mm/plugin/emojicapture/model/capture/EmojiCaptureInfo;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer", "setup", "(Lcom/tencent/mm/plugin/emojicapture/model/capture/EmojiCaptureInfo;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setSelected(z19);
                    if (view.isSelected()) {
                        drawable = captureEditorContainer3.f93166v;
                    }
                    imageView.setImageDrawable(drawable);
                } else {
                    view.setEnabled(false);
                    view.setSelected(false);
                    imageView.setImageDrawable(drawable);
                    View view3 = captureEditorContainer3.f93159o;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Float.valueOf(0.3f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer", "setup", "(Lcom/tencent/mm/plugin/emojicapture/model/capture/EmojiCaptureInfo;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer", "setup", "(Lcom/tencent/mm/plugin/emojicapture/model/capture/EmojiCaptureInfo;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
                captureEditorContainer3.C = rVar;
                ah0.v.K("EditorPresenter_setup", true, new s(bVar2));
            }
            vu1.a aVar2 = emojiCaptureUI.f93067h;
            if (aVar2 != null) {
                av1.g gVar2 = (av1.g) aVar2;
                m2.j("MicroMsg.CapturePresenter", "pauseCapture " + gVar2.f9548h, null);
                String str5 = gVar2.f9549i;
                if (str5 != null || gVar2.f9548h) {
                    ((cv1.m) gVar2.f9543c).e(str5);
                } else {
                    x3.i(new av1.c(gVar2), 1500L);
                }
            }
            emojiCaptureUI.f93069m = 2;
        }
    }

    public static final void b(CaptureContainer captureContainer, boolean z16) {
        String str = captureContainer.f93099d;
        EditorStickerView editorStickerView = captureContainer.f93106n;
        if (z16) {
            m2.j(str, "stopRecord true", null);
            captureContainer.f93103h.setTouchEnable(false);
            editorStickerView.getClass();
            ah0.v.V(new d0(editorStickerView));
        } else {
            m2.j(str, "stopRecord false", null);
            captureContainer.f(true, R.string.aqn);
            editorStickerView.setShow(true);
            captureContainer.f93101f.t(new ev1.s(captureContainer));
            captureContainer.f93117y.getClass();
            ah0.v.V(new u(ln0.c.a(), captureContainer));
            ah0.v.T(200L, new e0(editorStickerView));
        }
        View view = captureContainer.f93104i;
        view.setEnabled(true);
        view.animate().cancel();
        View view2 = captureContainer.f93104i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "recordStop", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "recordStop", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // jn0.a
    public boolean c() {
        return ((uu1.a) uu1.b.f375670b.a()).f375666b;
    }

    public void d() {
        m2.j(this.f93099d, "resumeCapture", null);
        h(false);
        if (this.f93115w) {
            this.f93106n.setShow(true);
        }
        CaptureDecoration f93108p = getF93108p();
        ViewGroup viewGroup = f93108p.f93119v.f93186g;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof c0) {
                ((c0) childAt).resume();
            }
        }
        f93108p.f93120w.a();
        this.f93101f.t(new q(this));
        j.i(this.f93117y, this.f93118z, null, new ev1.r(this), 2, null);
    }

    public boolean e() {
        this.f93118z = this.f93117y.m(false);
        EmojiCaptureReporter emojiCaptureReporter = this.reporter;
        EmojiCaptureReporter.b(5, emojiCaptureReporter != null ? emojiCaptureReporter.f93041d : 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, emojiCaptureReporter != null ? emojiCaptureReporter.G : 0);
        return this.f93118z;
    }

    public final void f(boolean z16, int i16) {
        TextView textView = this.f93110r;
        if (!z16) {
            textView.animate().cancel();
            textView.animate().alpha(0.0f).start();
            return;
        }
        if (textView.getTop() < getResources().getDimension(R.dimen.vd) + getResources().getDimension(R.dimen.a7u) + getResources().getDimension(R.dimen.ve) + getResources().getDimension(R.dimen.vf) + is4.a.b(getContext(), 30)) {
            textView.setBackgroundResource(R.drawable.emoji_capture_hint_bg);
        }
        Runnable runnable = this.f93116x;
        removeCallbacks(runnable);
        textView.animate().cancel();
        textView.animate().alpha(1.0f).start();
        textView.setText(i16);
        postDelayed(runnable, 2000L);
    }

    @Override // jn0.a
    public hn0.q getCameraPreviewView() {
        return this.f93101f;
    }

    @Override // jn0.a
    public VideoTransPara getDaemonVideoTransPara() {
        return getVideoTransPara();
    }

    @Override // vu1.b
    /* renamed from: getDecoration, reason: from getter */
    public CaptureDecoration getF93108p() {
        return this.f93108p;
    }

    @Override // jn0.a
    public fn0.a getEncodeConfig() {
        return new ev1.o();
    }

    public final vu1.a getPresenter() {
        return this.presenter;
    }

    @Override // jn0.a
    public pm0.c getPreviewRenderer() {
        return this.f93102g;
    }

    @Override // jn0.a
    public pm0.c getRecordRenderer() {
        hv1.m mVar = new hv1.m();
        int i16 = xu1.o.f427660d;
        mVar.u(i16, i16);
        return mVar;
    }

    @Override // jn0.d
    public int getRecordScene() {
        return 8;
    }

    @Override // jn0.a
    public kn0.b getRecorder() {
        pm0.c recordRenderer = getRecordRenderer();
        VideoTransPara videoTransPara = getVideoTransPara();
        EGLContext eGLContext = getCameraPreviewView().getEGLContext();
        o.d(eGLContext);
        lm0.c previewTexture = this.f93101f.getPreviewTexture();
        return new kn0.s(videoTransPara, recordRenderer, eGLContext, previewTexture != null ? previewTexture.f298746e : -1);
    }

    public final EmojiCaptureReporter getReporter() {
        return this.reporter;
    }

    @Override // jn0.d
    public int getResolutionLimit() {
        return ((uu1.a) uu1.b.f375670b.a()).f375665a;
    }

    @Override // jn0.a
    public VideoTransPara getVideoTransPara() {
        VideoTransPara videoTransPara = w.f379439d.f379370b;
        return videoTransPara != null ? videoTransPara : new VideoTransPara();
    }

    public void h(boolean z16) {
        if (z16) {
            View view = this.f93107o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "toggleVoiceDetect", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "toggleVoiceDetect", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f93107o;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "toggleVoiceDetect", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "toggleVoiceDetect", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // jn0.a
    public boolean isMute() {
        return true;
    }

    @Override // jn0.a
    public boolean n() {
        return v1.f384934b.O;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (windowInsets != null) {
            findViewById(R.id.da0).setPadding(0, windowInsets.getSystemWindowInsetTop(), 0, 0);
        }
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        o.f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
        return windowInsetsOnApplyWindowInsets;
    }

    public final void setPresenter(vu1.a aVar) {
        this.presenter = aVar;
    }

    public final void setReporter(EmojiCaptureReporter emojiCaptureReporter) {
        this.reporter = emojiCaptureReporter;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        m2.j(this.f93099d, "setVisibility:" + i16, null);
        super.setVisibility(i16);
        View view = this.f93104i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emojicapture/ui/capture/CaptureContainer", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 == 0) {
            this.f93103h.setTouchEnable(true);
            EditorStickerView editorStickerView = this.f93106n;
            editorStickerView.getClass();
            ah0.v.T(200L, new e0(editorStickerView));
        }
        if (i16 == 8) {
            this.f93101f.setTextureChangeCallback(null);
            EmojiCaptureGLTextureView emojiCaptureGLTextureView = this.f93101f;
            ViewGroup viewGroup = this.f93100e;
            viewGroup.removeView(emojiCaptureGLTextureView);
            EmojiCaptureGLTextureView emojiCaptureGLTextureView2 = new EmojiCaptureGLTextureView(getContext());
            this.f93101f = emojiCaptureGLTextureView2;
            viewGroup.addView(emojiCaptureGLTextureView2);
            l lVar = new l();
            this.f93102g = lVar;
            this.f93101f.u(lVar, c());
            this.f93101f.setOpaque(false);
        }
        this.f93101f.setVisibility(i16);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptureContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
