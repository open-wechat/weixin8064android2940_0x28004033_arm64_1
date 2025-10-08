package com.tencent.mm.ui.widget.cropview;

import android.R;
import android.animation.Animator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import di5.l;
import j55.a0;
import j55.b0;
import j55.c0;
import j55.g;
import j55.h;
import j55.i;
import j55.j;
import j55.k;
import j55.m;
import j55.n;
import j55.p;
import j55.q;
import j55.r;
import j55.t;
import j55.u;
import j55.v;
import j55.y;
import j55.z;
import kotlin.Metadata;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0006\t\u0011\u00ab\u0001!xB!\b\u0016\u0012\b\u0010\u00a3\u0001\u001a\u00030\u00a2\u0001\u0012\n\u0010\u00a5\u0001\u001a\u0005\u0018\u00010\u00a4\u0001\u00a2\u0006\u0006\b\u00a6\u0001\u0010\u00a7\u0001B+\b\u0016\u0012\b\u0010\u00a3\u0001\u001a\u00030\u00a2\u0001\u0012\n\u0010\u00a5\u0001\u001a\u0005\u0018\u00010\u00a4\u0001\u0012\b\u0010\u00a9\u0001\u001a\u00030\u00a8\u0001\u00a2\u0006\u0006\b\u00a6\u0001\u0010\u00aa\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00107\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R\"\u0010?\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b<\u00102\u001a\u0004\b=\u00104\"\u0004\b>\u00106R\"\u0010C\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u00102\u001a\u0004\bA\u00104\"\u0004\bB\u00106R\"\u0010G\u001a\u00020D8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0017\u0010P\u001a\u00020K8\u0006\u00a2\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010V\u001a\u00020Q8\u0006\u00a2\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010Y\u001a\u00020Q8\u0006\u00a2\u0006\f\n\u0004\bW\u0010S\u001a\u0004\bX\u0010UR\u0017\u0010[\u001a\u00020Q8\u0006\u00a2\u0006\f\n\u0004\b2\u0010S\u001a\u0004\bZ\u0010UR\u0017\u0010^\u001a\u00020K8\u0006\u00a2\u0006\f\n\u0004\b\\\u0010M\u001a\u0004\b]\u0010OR\"\u0010c\u001a\u00020Q8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b_\u0010S\u001a\u0004\b`\u0010U\"\u0004\ba\u0010bR\"\u0010g\u001a\u00020Q8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bd\u0010S\u001a\u0004\be\u0010U\"\u0004\bf\u0010bR\"\u0010k\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bh\u00102\u001a\u0004\bi\u00104\"\u0004\bj\u00106R\"\u0010o\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bl\u00102\u001a\u0004\bm\u00104\"\u0004\bn\u00106R$\u0010w\u001a\u0004\u0018\u00010p8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u007f\u001a\u00020x8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R&\u0010\u0081\u0001\u001a\u00020D8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0015\n\u0005\b\u0080\u0001\u0010F\u001a\u0005\b\u0081\u0001\u0010H\"\u0005\b\u0082\u0001\u0010JR&\u0010\u0086\u0001\u001a\u00020D8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0015\n\u0005\b\u0083\u0001\u0010F\u001a\u0005\b\u0084\u0001\u0010H\"\u0005\b\u0085\u0001\u0010JR,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0089\u0001\u001a\u0006\b\u0090\u0001\u0010\u008b\u0001\"\u0006\b\u0091\u0001\u0010\u008d\u0001R6\u0010\u009a\u0001\u001a\u000f\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020D0\u0093\u00018\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001d\u0010\u009d\u0001\u001a\u00020K8\u0004X\u0084\u0004\u00a2\u0006\u000e\n\u0005\b\u009b\u0001\u0010M\u001a\u0005\b\u009c\u0001\u0010OR\u001d\u0010\u009e\u0001\u001a\u00020D8\u0014X\u0094D\u00a2\u0006\u000e\n\u0005\b\u009e\u0001\u0010F\u001a\u0005\b\u009f\u0001\u0010HR\u001d\u0010\u00a0\u0001\u001a\u00020D8\u0014X\u0094D\u00a2\u0006\u000e\n\u0005\b\u00a0\u0001\u0010F\u001a\u0005\b\u00a1\u0001\u0010H\u00a8\u0006\u00ac\u0001"}, d2 = {"Lcom/tencent/mm/ui/widget/cropview/CropLayout;", "Lcom/tencent/mm/ui/widget/cropview/BaseCropLayout;", "", "getRotateDegrees", "getRotate", "", "getMatrixValues", "getContentViewTrans", "getContentViewScale", "Lj55/g;", "q", "Lj55/g;", "getCropLayoutTouchListener", "()Lj55/g;", "setCropLayoutTouchListener", "(Lj55/g;)V", "cropLayoutTouchListener", "Lj55/h;", "r", "Lj55/h;", "getOnChangeListener", "()Lj55/h;", "setOnChangeListener", "(Lj55/h;)V", "onChangeListener", "Landroid/view/View$OnClickListener;", "s", "Landroid/view/View$OnClickListener;", "getClickListener", "()Landroid/view/View$OnClickListener;", "setClickListener", "(Landroid/view/View$OnClickListener;)V", "clickListener", "Lj55/j;", "t", "Lj55/j;", "getOnScaleListener", "()Lj55/j;", "setOnScaleListener", "(Lj55/j;)V", "onScaleListener", "Landroid/graphics/Matrix;", "u", "Landroid/graphics/Matrix;", "getMainMatrix", "()Landroid/graphics/Matrix;", "setMainMatrix", "(Landroid/graphics/Matrix;)V", "mainMatrix", BaseSwitches.V, "F", "getMinScaleFactor", "()F", "setMinScaleFactor", "(F)V", "minScaleFactor", "w", "getMaxScaleFactor", "setMaxScaleFactor", "maxScaleFactor", "x", "getMinScaleValue", "setMinScaleValue", "minScaleValue", "y", "getMaxScaleValue", "setMaxScaleValue", "maxScaleValue", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Z", "isShouldLayout", "()Z", "setShouldLayout", "(Z)V", "Landroid/graphics/RectF;", "C", "Landroid/graphics/RectF;", "getVisibilityRect", "()Landroid/graphics/RectF;", "visibilityRect", "Landroid/graphics/Rect;", "D", "Landroid/graphics/Rect;", "getWidgetRect", "()Landroid/graphics/Rect;", "widgetRect", ExifInterface.LONGITUDE_EAST, "getContentOriginalRect", "contentOriginalRect", "getContentRect", "contentRect", "G", "getContentRectF", "contentRectF", "H", "getContentBaseRect", "setContentBaseRect", "(Landroid/graphics/Rect;)V", "contentBaseRect", "I", "getContentCenterRect", "setContentCenterRect", "contentCenterRect", "J", "getViewScale", "setViewScale", "viewScale", "K", "getViewWidthScale", "setViewWidthScale", "viewWidthScale", "Landroid/view/View;", "L", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "contentView", "Lj55/k;", "M", "Lj55/k;", "getScaleType", "()Lj55/k;", "setScaleType", "(Lj55/k;)V", "scaleType", "N", "isFirstCancelOrUp", "setFirstCancelOrUp", "P", "getHasMorePoint", "setHasMorePoint", "hasMorePoint", "Landroid/animation/Animator;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/animation/Animator;", "getFlingAnimator", "()Landroid/animation/Animator;", "setFlingAnimator", "(Landroid/animation/Animator;)V", "flingAnimator", "U", "getEdgeAnimation", "setEdgeAnimation", "edgeAnimation", "Lkotlin/Function1;", ExifInterface.LONGITUDE_WEST, "Ldi5/l;", "getInitFinish", "()Ldi5/l;", "setInitFinish", "(Ldi5/l;)V", "initFinish", "p0", "getTmpRectF", "tmpRectF", "contentIsChild", "getContentIsChild", "onlyNotifyCallbackWhenUserTouch", "getOnlyNotifyCallbackWhenUserTouch", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "j55/i", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class CropLayout extends BaseCropLayout {

    /* renamed from: l1 */
    public static final /* synthetic */ int f198255l1 = 0;

    /* renamed from: A */
    public boolean isShouldLayout;
    public float B;

    /* renamed from: C, reason: from kotlin metadata */
    public final RectF visibilityRect;

    /* renamed from: D, reason: from kotlin metadata */
    public final Rect widgetRect;

    /* renamed from: E */
    public final Rect contentOriginalRect;

    /* renamed from: F, reason: from kotlin metadata */
    public final Rect contentRect;

    /* renamed from: G, reason: from kotlin metadata */
    public final RectF contentRectF;

    /* renamed from: H, reason: from kotlin metadata */
    public Rect contentBaseRect;

    /* renamed from: I, reason: from kotlin metadata */
    public Rect contentCenterRect;

    /* renamed from: J, reason: from kotlin metadata */
    public float viewScale;

    /* renamed from: K, reason: from kotlin metadata */
    public float viewWidthScale;

    /* renamed from: L, reason: from kotlin metadata */
    public View contentView;

    /* renamed from: M, reason: from kotlin metadata */
    public k scaleType;

    /* renamed from: N, reason: from kotlin metadata */
    public boolean isFirstCancelOrUp;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean hasMorePoint;
    public boolean Q;
    public final Matrix R;
    public final float[] S;

    /* renamed from: T */
    public Animator flingAnimator;

    /* renamed from: U, reason: from kotlin metadata */
    public Animator edgeAnimation;
    public Animator V;

    /* renamed from: W */
    public l initFinish;

    /* renamed from: p0, reason: from kotlin metadata */
    public final RectF tmpRectF;

    /* renamed from: q, reason: from kotlin metadata */
    public g cropLayoutTouchListener;

    /* renamed from: r, reason: from kotlin metadata */
    public h onChangeListener;

    /* renamed from: s, reason: from kotlin metadata */
    public View.OnClickListener clickListener;

    /* renamed from: t, reason: from kotlin metadata */
    public j onScaleListener;

    /* renamed from: u, reason: from kotlin metadata */
    public Matrix mainMatrix;

    /* renamed from: v */
    public float minScaleFactor;

    /* renamed from: w, reason: from kotlin metadata */
    public float maxScaleFactor;

    /* renamed from: x, reason: from kotlin metadata */
    public float minScaleValue;

    /* renamed from: x0 */
    public final float[] f198266x0;

    /* renamed from: y, reason: from kotlin metadata */
    public float maxScaleValue;

    /* renamed from: y0 */
    public float[] f198268y0;

    /* renamed from: z */
    public boolean f198269z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.mainMatrix = new Matrix();
        this.minScaleFactor = 0.25f;
        this.maxScaleFactor = 5.0f;
        this.minScaleValue = 1.0f;
        this.maxScaleValue = 1.0f;
        this.f198269z = true;
        this.B = 1.0f;
        this.visibilityRect = new RectF();
        this.widgetRect = new Rect();
        this.contentOriginalRect = new Rect();
        this.contentRect = new Rect();
        this.contentRectF = new RectF();
        this.contentBaseRect = new Rect();
        this.contentCenterRect = new Rect();
        this.viewScale = 1.0f;
        this.viewWidthScale = 1.0f;
        this.scaleType = k.f277377d;
        this.isFirstCancelOrUp = true;
        setBackgroundColor(getContext().getResources().getColor(R.color.black));
        this.R = new Matrix();
        this.S = new float[2];
        this.initFinish = j55.o.f277385d;
        this.tmpRectF = new RectF();
        this.f198266x0 = new float[2];
        this.f198268y0 = new float[9];
    }

    public static /* synthetic */ void G(CropLayout cropLayout, Animator.AnimatorListener animatorListener, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEdgeAnimation");
        }
        if ((i16 & 1) != 0) {
            animatorListener = null;
        }
        cropLayout.F(animatorListener);
    }

    public static /* synthetic */ void I(CropLayout cropLayout, a aVar, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startRevertAnimation");
        }
        if ((i16 & 1) != 0) {
            aVar = a0.f277357d;
        }
        if ((i16 & 2) != 0) {
            animatorUpdateListener = null;
        }
        cropLayout.H(aVar, animatorUpdateListener);
    }

    public static final void e(CropLayout cropLayout, float f16) {
        Matrix matrix;
        Matrix matrix2;
        Matrix matrix3 = cropLayout.R;
        matrix3.reset();
        View view = cropLayout.contentView;
        if (view != null && (matrix2 = view.getMatrix()) != null) {
            matrix2.invert(matrix3);
        }
        RectF rectF = cropLayout.visibilityRect;
        float fCenterX = rectF.centerX();
        float[] fArr = cropLayout.S;
        fArr[0] = fCenterX;
        fArr[1] = rectF.centerY();
        matrix3.mapPoints(fArr);
        matrix3.getValues(cropLayout.f198268y0);
        cropLayout.mainMatrix.postRotate(f16);
        cropLayout.w();
        View view2 = cropLayout.contentView;
        if (view2 != null && (matrix = view2.getMatrix()) != null) {
            matrix.mapPoints(fArr);
        }
        cropLayout.mainMatrix.postTranslate(rectF.centerX() - fArr[0], rectF.centerY() - fArr[1]);
        cropLayout.w();
    }

    public final float[] getMatrixValues() {
        this.mainMatrix.getValues(this.f198268y0);
        float[] fArr = this.f198268y0;
        int length = fArr.length;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            int i18 = i17 + 1;
            if (Float.isNaN(fArr[i16])) {
                m2.e("CropLayout", "MatrixValues Error! index=" + i17 + " value=" + this.f198268y0[i17], null);
                this.f198268y0[i17] = 1.0f;
                break;
            }
            i16++;
            i17 = i18;
        }
        return this.f198268y0;
    }

    private final float getRotate() {
        Matrix matrix;
        View view = this.contentView;
        if (view != null && (matrix = view.getMatrix()) != null) {
            matrix.getValues(this.f198268y0);
        }
        float[] fArr = this.f198268y0;
        return -Math.round(Math.atan2(fArr[1], fArr[0]) * 57.29577951308232d);
    }

    private final float getRotateDegrees() {
        this.mainMatrix.getValues(this.f198268y0);
        float[] fArr = this.f198268y0;
        return -Math.round(Math.atan2(fArr[1], fArr[0]) * 57.29577951308232d);
    }

    public static void k(CropLayout cropLayout, RectF widget, boolean z16, int i16, Object obj) {
        float fCenterX;
        float fCenterY;
        float fCenterY2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: alignStart");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        cropLayout.getClass();
        o.g(widget, "widget");
        float fMax = Math.max((widget.width() * 1.0f) / cropLayout.contentBaseRect.width(), (widget.height() * 1.0f) / cropLayout.contentBaseRect.height());
        RectF rectF = cropLayout.contentRectF;
        float fHeight = rectF.height();
        RectF rectF2 = cropLayout.visibilityRect;
        if (fHeight > rectF2.height()) {
            fCenterX = rectF.centerX() - rectF2.centerX();
            fCenterY = rectF.top;
            fCenterY2 = rectF2.top;
        } else if (rectF.width() > rectF2.width()) {
            fCenterX = rectF.left - rectF2.left;
            fCenterY = rectF.centerY();
            fCenterY2 = rectF2.centerY();
        } else {
            fCenterX = rectF.centerX() - rectF2.centerX();
            fCenterY = rectF.centerY();
            fCenterY2 = rectF2.centerY();
        }
        float f16 = fCenterY - fCenterY2;
        cropLayout.B = fMax;
        cropLayout.minScaleValue = cropLayout.minScaleFactor * fMax;
        cropLayout.maxScaleValue = cropLayout.maxScaleFactor * fMax;
        if (z16) {
            I(cropLayout, new j55.l(cropLayout), null, 2, null);
        } else {
            cropLayout.K(fCenterX, f16);
            cropLayout.J(fMax, rectF2.centerX(), rectF2.centerY());
            rectF.round(cropLayout.contentCenterRect);
        }
        m2.j("CropLayout", "[alignStart] scale=" + fMax + " offsetX=" + fCenterX + " offsetY=" + f16 + " contentBaseRect=" + cropLayout.contentBaseRect + " contentRect=" + cropLayout.contentRect, null);
    }

    public static void p(CropLayout cropLayout, RectF widget, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: centerCrop");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        cropLayout.getClass();
        o.g(widget, "widget");
        float fMax = Math.max((widget.width() * 1.0f) / cropLayout.contentBaseRect.width(), (widget.height() * 1.0f) / cropLayout.contentBaseRect.height());
        RectF rectF = cropLayout.contentRectF;
        float fCenterX = rectF.centerX();
        RectF rectF2 = cropLayout.visibilityRect;
        float fCenterX2 = fCenterX - rectF2.centerX();
        float fCenterY = rectF.centerY() - rectF2.centerY();
        cropLayout.B = fMax;
        cropLayout.minScaleValue = cropLayout.minScaleFactor * fMax;
        cropLayout.maxScaleValue = cropLayout.maxScaleFactor * fMax;
        if (z16) {
            I(cropLayout, new m(cropLayout), null, 2, null);
        } else {
            cropLayout.K(fCenterX2, fCenterY);
            cropLayout.J(fMax, rectF2.centerX(), rectF2.centerY());
            rectF.round(cropLayout.contentCenterRect);
        }
        m2.j("CropLayout", "[centerCrop] scale=" + fMax + " offsetX=" + fCenterX2 + " offsetY=" + fCenterY + " contentBaseRect=" + cropLayout.contentBaseRect + " contentRect=" + cropLayout.contentRect, null);
    }

    public static void q(CropLayout cropLayout, RectF widget, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: centerInside");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        cropLayout.getClass();
        o.g(widget, "widget");
        float fMin = Math.min((widget.width() * 1.0f) / cropLayout.contentBaseRect.width(), (widget.height() * 1.0f) / cropLayout.contentBaseRect.height());
        RectF rectF = cropLayout.contentRectF;
        float fCenterX = rectF.centerX();
        RectF rectF2 = cropLayout.visibilityRect;
        float fCenterX2 = fCenterX - rectF2.centerX();
        float fCenterY = rectF.centerY() - rectF2.centerY();
        cropLayout.B = fMin;
        cropLayout.minScaleValue = cropLayout.minScaleFactor * fMin;
        cropLayout.maxScaleValue = cropLayout.maxScaleFactor * fMin;
        if (z16) {
            I(cropLayout, new n(cropLayout), null, 2, null);
        } else {
            if (cropLayout.getOnlyNotifyCallbackWhenUserTouch()) {
                cropLayout.mainMatrix.postTranslate(-fCenterX2, -fCenterY);
                cropLayout.w();
                cropLayout.J(fMin, rectF2.centerX(), rectF2.centerY());
            } else {
                cropLayout.K(fCenterX2, fCenterY);
                cropLayout.J(fMin, rectF2.centerX(), rectF2.centerY());
            }
            rectF.round(cropLayout.contentCenterRect);
        }
        m2.j("CropLayout", "[centerInside] scale=" + fMin + " offsetX=" + fCenterX2 + " offsetY=" + fCenterY + " contentBaseRect=" + cropLayout.contentBaseRect + " contentRect=" + cropLayout.contentRect, null);
    }

    public final void A(float f16, float f17, int i16) {
        if (i16 == 4) {
            K(f16, f17);
            return;
        }
        if (!t()) {
            f16 = 0.0f;
        } else if (r()) {
            f16 *= 0.4f;
        }
        if (!v()) {
            f17 = 0.0f;
        } else if (s()) {
            f17 *= 0.4f;
        }
        K(f16, f17);
    }

    public final void B(float f16, float f17, float f18, float f19, j jVar) {
        if (jVar == null) {
            jVar = this.onScaleListener;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scale", f17, f16));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new t(this, f18, f19));
        valueAnimatorOfPropertyValuesHolder.addListener(new u(jVar));
        valueAnimatorOfPropertyValuesHolder.setDuration(128L);
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public final void C(boolean z16) {
        View view;
        if (getContentIsChild() || (view = this.contentView) == null) {
            return;
        }
        removeView(view);
        if (z16) {
            D();
        }
        this.contentView = null;
    }

    public final void D() {
        this.visibilityRect.setEmpty();
        this.contentRect.setEmpty();
        this.contentRectF.setEmpty();
        this.contentCenterRect.setEmpty();
        this.contentBaseRect.setEmpty();
        this.tmpRectF.setEmpty();
        this.mainMatrix = new Matrix();
        this.B = 1.0f;
        this.minScaleValue = 1.0f;
        this.maxScaleValue = 1.0f;
        this.maxScaleFactor = 5.0f;
        this.minScaleFactor = 0.25f;
        float[] fArr = this.f198266x0;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        this.f198269z = true;
        this.isShouldLayout = false;
        this.isFirstCancelOrUp = true;
        this.initFinish = v.f277398d;
        this.f198268y0 = new float[9];
    }

    public final void E(View view, int i16, int i17, Matrix matrix, k scaleType, l initFinish) {
        o.g(view, "view");
        o.g(matrix, "matrix");
        o.g(scaleType, "scaleType");
        o.g(initFinish, "initFinish");
        this.contentOriginalRect.set(0, 0, i16, i17);
        this.initFinish = initFinish;
        this.contentView = view;
        this.mainMatrix = matrix;
        this.f198269z = matrix.isIdentity();
        this.isShouldLayout = true;
        this.scaleType = scaleType;
        if (getContentIsChild()) {
            requestLayout();
        } else {
            removeView(view);
            addView(view, 0, new FrameLayout.LayoutParams(i16, i17));
        }
    }

    public void F(Animator.AnimatorListener animatorListener) {
        float fCenterX;
        float fCenterX2;
        float fCenterY;
        float fCenterY2;
        Animator animator = this.edgeAnimation;
        if (animator != null) {
            animator.cancel();
        }
        if (this.isEnableOverScroll) {
            return;
        }
        RectF rectF = this.contentRectF;
        float fWidth = rectF.left;
        float fWidth2 = rectF.right;
        if (this.viewWidthScale > 1.0d) {
            fWidth = (float) (((fWidth + fWidth2) * 0.5d) - ((rectF.width() / this.viewWidthScale) * 0.5d));
            fWidth2 = (float) (((rectF.left + rectF.right) * 0.5d) + ((rectF.width() / this.viewWidthScale) * 0.5d));
        }
        float fHeight = rectF.top;
        float fHeight2 = rectF.bottom;
        if (this.viewScale > 1.0d) {
            fHeight = (float) (((fHeight + fHeight2) * 0.5d) - ((rectF.height() / this.viewScale) * 0.5d));
            fHeight2 = (float) (((rectF.top + rectF.bottom) * 0.5d) + ((rectF.height() / this.viewScale) * 0.5d));
        }
        RectF rectF2 = this.visibilityRect;
        int i16 = (int) (fWidth - rectF2.left);
        int i17 = (int) (fHeight - rectF2.top);
        int i18 = (int) (rectF2.right - fWidth2);
        int i19 = (int) (rectF2.bottom - fHeight2);
        if (!r() || i16 <= 0) {
            if (!r() || i18 <= 0) {
                i16 = 0;
            } else if (t()) {
                i16 = -i18;
            } else {
                fCenterX = rectF.centerX();
                fCenterX2 = rectF2.centerX();
                i16 = (int) (fCenterX - fCenterX2);
            }
        } else if (!t()) {
            fCenterX = rectF.centerX();
            fCenterX2 = rectF2.centerX();
            i16 = (int) (fCenterX - fCenterX2);
        }
        if (!s() || i17 <= 0) {
            if (!s() || i19 <= 0) {
                i17 = 0;
            } else if (v()) {
                i17 = -i19;
            } else {
                fCenterY = rectF.centerY();
                fCenterY2 = rectF2.centerY();
                i17 = (int) (fCenterY - fCenterY2);
            }
        } else if (!v()) {
            fCenterY = rectF.centerY();
            fCenterY2 = rectF2.centerY();
            i17 = (int) (fCenterY - fCenterY2);
        }
        if (i16 == 0 && i17 == 0) {
            h hVar = this.onChangeListener;
            i iVar = hVar instanceof i ? (i) hVar : null;
            if (iVar != null) {
                iVar.b();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("transX", 0, i16), PropertyValuesHolder.ofInt("transY", 0, i17));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new y(this));
        valueAnimatorOfPropertyValuesHolder.addListener(new z(animatorListener, this));
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfPropertyValuesHolder.setDuration(160L);
        valueAnimatorOfPropertyValuesHolder.start();
        this.edgeAnimation = valueAnimatorOfPropertyValuesHolder;
    }

    public final void H(a onAnimationEnd, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        o.g(onAnimationEnd, "onAnimationEnd");
        Animator animator = this.V;
        if (animator != null) {
            animator.cancel();
        }
        getMatrixValues();
        float f16 = getContentViewScale()[0];
        RectF rectF = this.contentRectF;
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fExactCenterX = this.contentCenterRect.exactCenterX();
        float fExactCenterY = this.contentCenterRect.exactCenterY();
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("percent", 0.0f, 1.0f), PropertyValuesHolder.ofFloat("scale", f16, this.B), PropertyValuesHolder.ofFloat("transX", fCenterX, fExactCenterX), PropertyValuesHolder.ofFloat("transY", fCenterY, fExactCenterY));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new b0(this));
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfPropertyValuesHolder.setDuration(300L);
        valueAnimatorOfPropertyValuesHolder.addListener(new c0(onAnimationEnd));
        if (animatorUpdateListener != null) {
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(animatorUpdateListener);
        }
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public void J(float f16, float f17, float f18) {
        RectF rectF = this.contentRectF;
        if (rectF.isEmpty()) {
            return;
        }
        float fWidth = (f17 - rectF.left) / rectF.width();
        float fHeight = (f18 - rectF.top) / rectF.height();
        this.mainMatrix.postScale(f16, f16, 0.0f, 0.0f);
        w();
        g gVar = this.cropLayoutTouchListener;
        if (gVar != null) {
            gVar.w(f16, f17, f18);
        }
        this.mainMatrix.postTranslate(f17 - (rectF.left + (fWidth * rectF.width())), f18 - (rectF.top + (fHeight * rectF.height())));
        w();
    }

    public final void K(float f16, float f17) {
        g gVar = this.cropLayoutTouchListener;
        if (gVar != null) {
            gVar.onScroll(-f16, -f17);
        }
        this.mainMatrix.postTranslate(-f16, -f17);
        w();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x001f  */
    @Override // com.tencent.mm.ui.widget.cropview.BaseCropLayout, com.tencent.mm.ui.widget.cropview.TouchEventLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cropview.CropLayout.c(android.view.MotionEvent):void");
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    public final Rect getContentBaseRect() {
        return this.contentBaseRect;
    }

    public final Rect getContentCenterRect() {
        return this.contentCenterRect;
    }

    public boolean getContentIsChild() {
        return false;
    }

    public final Rect getContentOriginalRect() {
        return this.contentOriginalRect;
    }

    public final Rect getContentRect() {
        return this.contentRect;
    }

    public final RectF getContentRectF() {
        return this.contentRectF;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final float[] getContentViewScale() {
        getMatrixValues();
        float[] fArr = this.f198268y0;
        float f16 = fArr[0];
        double d16 = fArr[3];
        float fSqrt = (float) Math.sqrt((f16 * f16) + (d16 * d16));
        return new float[]{fSqrt, fSqrt};
    }

    public final float[] getContentViewTrans() {
        this.mainMatrix.getValues(this.f198268y0);
        float[] fArr = this.f198268y0;
        float f16 = fArr[2];
        float f17 = fArr[5];
        float[] fArr2 = this.f198266x0;
        fArr2[0] = f16;
        fArr2[1] = f17;
        return fArr2;
    }

    public final g getCropLayoutTouchListener() {
        return this.cropLayoutTouchListener;
    }

    public final Animator getEdgeAnimation() {
        return this.edgeAnimation;
    }

    public final Animator getFlingAnimator() {
        return this.flingAnimator;
    }

    public final boolean getHasMorePoint() {
        return this.hasMorePoint;
    }

    public final l getInitFinish() {
        return this.initFinish;
    }

    public final Matrix getMainMatrix() {
        return this.mainMatrix;
    }

    public final float getMaxScaleFactor() {
        return this.maxScaleFactor;
    }

    public final float getMaxScaleValue() {
        return this.maxScaleValue;
    }

    public final float getMinScaleFactor() {
        return this.minScaleFactor;
    }

    public final float getMinScaleValue() {
        return this.minScaleValue;
    }

    public final h getOnChangeListener() {
        return this.onChangeListener;
    }

    public final j getOnScaleListener() {
        return this.onScaleListener;
    }

    public boolean getOnlyNotifyCallbackWhenUserTouch() {
        return false;
    }

    public final k getScaleType() {
        return this.scaleType;
    }

    public final RectF getTmpRectF() {
        return this.tmpRectF;
    }

    public final float getViewScale() {
        return this.viewScale;
    }

    public final float getViewWidthScale() {
        return this.viewWidthScale;
    }

    public final RectF getVisibilityRect() {
        return this.visibilityRect;
    }

    public final Rect getWidgetRect() {
        return this.widgetRect;
    }

    public void m(boolean z16, int i16, int i17, int i18, int i19) {
        RectF rectF = this.visibilityRect;
        if (rectF.isEmpty()) {
            rectF.set(0.0f, 0.0f, i18 - i16, i19 - i17);
        }
        View view = this.contentView;
        if (view != null) {
            if (!this.isShouldLayout) {
                if (z16) {
                    int iOrdinal = this.scaleType.ordinal();
                    if (iOrdinal == 0) {
                        p(this, rectF, false, 2, null);
                        return;
                    } else if (iOrdinal == 1) {
                        q(this, rectF, false, 2, null);
                        return;
                    } else {
                        if (iOrdinal != 2) {
                            return;
                        }
                        k(this, rectF, false, 2, null);
                        return;
                    }
                }
                return;
            }
            this.isShouldLayout = false;
            if (this.f198269z) {
                this.mainMatrix.reset();
            }
            this.contentBaseRect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            view.setPivotX(this.contentBaseRect.exactCenterX());
            view.setPivotY(this.contentBaseRect.exactCenterY());
            RectF rectF2 = this.tmpRectF;
            rectF2.set(this.contentBaseRect);
            this.mainMatrix.mapRect(rectF2);
            rectF2.round(this.contentRect);
            RectF rectF3 = this.contentRectF;
            rectF3.set(rectF2);
            if (!this.f198269z) {
                if (((Boolean) this.initFinish.invoke(this.mainMatrix)).booleanValue()) {
                    w();
                    rectF3.round(this.contentCenterRect);
                    return;
                }
                return;
            }
            this.mainMatrix.reset();
            int iOrdinal2 = this.scaleType.ordinal();
            if (iOrdinal2 == 0) {
                p(this, rectF, false, 2, null);
            } else if (iOrdinal2 == 1) {
                q(this, rectF, false, 2, null);
            } else if (iOrdinal2 == 2) {
                k(this, rectF, false, 2, null);
            }
            if (((Boolean) this.initFinish.invoke(this.mainMatrix)).booleanValue()) {
                w();
                rectF3.round(this.contentCenterRect);
            }
        }
    }

    @Override // com.tencent.mm.ui.widget.cropview.BaseCropLayout, com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        o.g(e16, "e");
        super.onDown(e16);
        h hVar = this.onChangeListener;
        i iVar = hVar instanceof i ? (i) hVar : null;
        if (iVar != null) {
            iVar.a();
        }
        Animator animator = this.flingAnimator;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.edgeAnimation;
        if (animator2 == null) {
            return true;
        }
        animator2.cancel();
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        if (!this.isEnableFling) {
            return false;
        }
        float f18 = f16 * 0.5f;
        float f19 = 0.5f * f17;
        if (this.hasMorePoint || (Math.abs(f18) < 1000.0f && Math.abs(f19) < 1000.0f)) {
            return false;
        }
        boolean zR = r();
        boolean zS = s();
        t();
        v();
        if (zR && zS) {
            return false;
        }
        RectF rectF = this.contentRectF;
        float f26 = rectF.left;
        RectF rectF2 = this.visibilityRect;
        float f27 = rectF2.left;
        if ((f26 >= f27 && f18 > 0.0f) || (rectF.right <= f27 && f18 < 0.0f)) {
            k kVar = this.scaleType;
            if (kVar == k.f277377d || kVar == k.f277379f) {
                return false;
            }
            f18 = 0.0f;
        }
        if ((rectF.top >= rectF2.top && f19 > 0.0f) || (rectF.bottom <= rectF2.bottom && f19 < 0.0f)) {
            k kVar2 = this.scaleType;
            if (kVar2 == k.f277377d || kVar2 == k.f277379f) {
                return false;
            }
            f19 = 0.0f;
        }
        Animator animator = this.flingAnimator;
        if (animator != null) {
            animator.cancel();
        }
        float[] fArr = {0.0f, 0.0f};
        float fWidth = rectF.left;
        float fWidth2 = rectF.right;
        if (this.viewWidthScale > 1.0d) {
            fWidth = (float) (((fWidth + fWidth2) * 0.5d) - ((rectF.width() / this.viewWidthScale) * 0.5d));
            fWidth2 = (float) (((rectF.left + rectF.right) * 0.5d) + ((rectF.width() / this.viewWidthScale) * 0.5d));
        }
        float f28 = fWidth2 - rectF2.right;
        float f29 = rectF2.left - fWidth;
        if (f18 < 0.0f) {
            fArr[0] = -Math.min(Math.abs(f18 / this.viewWidthScale), Math.abs(f28));
        } else {
            fArr[0] = Math.min(Math.abs(f18 / this.viewWidthScale), Math.abs(f29));
        }
        float fHeight = rectF.top;
        float fHeight2 = rectF.bottom;
        if (this.viewScale > 1.0d) {
            fHeight = (float) (((fHeight + fHeight2) * 0.5d) - ((rectF.height() / this.viewScale) * 0.5d));
            fHeight2 = (float) (((rectF.top + rectF.bottom) * 0.5d) + ((rectF.height() / this.viewScale) * 0.5d));
        }
        float f36 = fHeight2 - rectF2.bottom;
        float f37 = rectF2.top - fHeight;
        if (f19 < 0.0f) {
            fArr[1] = -Math.min(Math.abs(f19 / this.viewScale), Math.abs(f36));
        } else {
            fArr[1] = Math.min(Math.abs(f19 / this.viewScale), Math.abs(f37));
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("transX", 0.0f, fArr[0]), PropertyValuesHolder.ofFloat("transY", 0.0f, fArr[1]));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new p(this));
        valueAnimatorOfPropertyValuesHolder.addListener(new q(this));
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfPropertyValuesHolder.setDuration(400L);
        valueAnimatorOfPropertyValuesHolder.start();
        this.flingAnimator = valueAnimatorOfPropertyValuesHolder;
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            this.widgetRect.set(i16, i17, i18, i19);
            this.isShouldLayout = true;
        }
        m(z16, i16, i17, i18, i19);
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        o.g(detector, "detector");
        z(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY());
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        if (!this.isEnableScroll) {
            return true;
        }
        A(f16, f17, 0);
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        o.g(e16, "e");
        View.OnClickListener onClickListener = this.clickListener;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
        super.onSingleTapUp(e16);
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        o.g(v16, "v");
        o.g(event, "event");
        if (event.getAction() == 0) {
            this.hasMorePoint = false;
        }
        if (event.getPointerCount() > 1) {
            this.hasMorePoint = true;
        }
        return super.onTouch(v16, event);
    }

    public boolean r() {
        RectF rectF = this.contentRectF;
        float fWidth = rectF.left;
        float fWidth2 = rectF.right;
        if (this.viewWidthScale > 1.0d) {
            fWidth = (float) (((fWidth + fWidth2) * 0.5d) - ((rectF.width() / this.viewWidthScale) * 0.5d));
            fWidth2 = (float) (((rectF.left + rectF.right) * 0.5d) + ((rectF.width() / this.viewWidthScale) * 0.5d));
        }
        RectF rectF2 = this.visibilityRect;
        return rectF2.left < fWidth || rectF2.right > fWidth2;
    }

    public boolean s() {
        RectF rectF = this.contentRectF;
        float fHeight = rectF.top;
        float fHeight2 = rectF.bottom;
        if (this.viewScale > 1.0d) {
            fHeight = (float) (((fHeight + fHeight2) * 0.5d) - ((rectF.height() / this.viewScale) * 0.5d));
            fHeight2 = (float) (((rectF.top + rectF.bottom) * 0.5d) + ((rectF.height() / this.viewScale) * 0.5d));
        }
        RectF rectF2 = this.visibilityRect;
        return rectF2.top < fHeight || rectF2.bottom > fHeight2;
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.clickListener = onClickListener;
    }

    public final void setContentBaseRect(Rect rect) {
        o.g(rect, "<set-?>");
        this.contentBaseRect = rect;
    }

    public final void setContentCenterRect(Rect rect) {
        o.g(rect, "<set-?>");
        this.contentCenterRect = rect;
    }

    public final void setContentView(View view) {
        this.contentView = view;
    }

    public final void setCropLayoutTouchListener(g gVar) {
        this.cropLayoutTouchListener = gVar;
    }

    public final void setEdgeAnimation(Animator animator) {
        this.edgeAnimation = animator;
    }

    public final void setFirstCancelOrUp(boolean z16) {
        this.isFirstCancelOrUp = z16;
    }

    public final void setFlingAnimator(Animator animator) {
        this.flingAnimator = animator;
    }

    public final void setHasMorePoint(boolean z16) {
        this.hasMorePoint = z16;
    }

    public final void setInitFinish(l lVar) {
        o.g(lVar, "<set-?>");
        this.initFinish = lVar;
    }

    public final void setMainMatrix(Matrix matrix) {
        o.g(matrix, "<set-?>");
        this.mainMatrix = matrix;
    }

    public final void setMaxScaleFactor(float f16) {
        this.maxScaleFactor = f16;
    }

    public final void setMaxScaleValue(float f16) {
        this.maxScaleValue = f16;
    }

    public final void setMinScaleFactor(float f16) {
        this.minScaleFactor = f16;
    }

    public final void setMinScaleValue(float f16) {
        this.minScaleValue = f16;
    }

    public final void setOnChangeListener(h hVar) {
        this.onChangeListener = hVar;
    }

    public final void setOnScaleListener(j jVar) {
        this.onScaleListener = jVar;
    }

    public final void setScaleType(k kVar) {
        o.g(kVar, "<set-?>");
        this.scaleType = kVar;
    }

    public final void setShouldLayout(boolean z16) {
        this.isShouldLayout = z16;
    }

    public final void setViewScale(float f16) {
        this.viewScale = f16;
    }

    public final void setViewWidthScale(float f16) {
        this.viewWidthScale = f16;
    }

    public boolean t() {
        return this.contentRectF.width() / this.viewWidthScale > this.visibilityRect.width();
    }

    public boolean u() {
        float fHeight = this.contentRectF.top;
        if (this.viewScale > 1.0d) {
            fHeight = (float) (((fHeight + r0.bottom) * 0.5d) - ((r0.height() / this.viewScale) * 0.5d));
        }
        return this.visibilityRect.top < fHeight;
    }

    public boolean v() {
        return this.contentRectF.height() / this.viewScale > this.visibilityRect.height();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w() {
        /*
            r6 = this;
            android.view.View r0 = r6.contentView
            if (r0 == 0) goto L60
            float[] r1 = r6.getMatrixValues()
            float[] r2 = r6.getContentViewScale()
            r3 = 0
            r2 = r2[r3]
            r4 = -8388608(0xffffffffff800000, float:-Infinity)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L18
            r4 = r5
            goto L19
        L18:
            r4 = r3
        L19:
            if (r4 != 0) goto L4c
            r4 = 2139095040(0x7f800000, float:Infinity)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L22
            r3 = r5
        L22:
            if (r3 != 0) goto L4c
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 == 0) goto L2b
            goto L4c
        L2b:
            float r3 = r6.getRotateDegrees()
            r0.setRotation(r3)
            r3 = 0
            r0.setPivotX(r3)
            r0.setPivotY(r3)
            r0.setScaleX(r2)
            r0.setScaleY(r2)
            r2 = 2
            r2 = r1[r2]
            r0.setTranslationX(r2)
            r2 = 5
            r1 = r1[r2]
            r0.setTranslationY(r1)
            goto L60
        L4c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "return apply scale is "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "CropLayout"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r1)
        L60:
            android.view.View r0 = r6.contentView
            if (r0 == 0) goto L7c
            android.graphics.RectF r1 = r6.tmpRectF
            android.graphics.Rect r2 = r6.contentBaseRect
            r1.set(r2)
            android.graphics.Matrix r0 = r0.getMatrix()
            r0.mapRect(r1)
            android.graphics.RectF r0 = r6.contentRectF
            r0.set(r1)
            android.graphics.Rect r0 = r6.contentRect
            r1.round(r0)
        L7c:
            j55.h r0 = r6.onChangeListener
            if (r0 == 0) goto L83
            r0.onChange()
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cropview.CropLayout.w():void");
    }

    public void x(RectF rectF, boolean z16) {
        o.g(rectF, "rectF");
        RectF rectF2 = this.visibilityRect;
        float f16 = rectF2.bottom;
        RectF rectF3 = this.contentRectF;
        float f17 = f16 - rectF3.bottom;
        float f18 = rectF2.top - rectF3.top;
        if (f17 > 0.0f && f17 <= f18) {
            A(0.0f, -f17, 4);
        } else if (rectF3.height() <= rectF2.height() || z16) {
            z((rectF2.height() * 1.0f) / rectF3.height(), rectF3.centerX(), rectF3.bottom);
            A(0.0f, -(rectF2.bottom - rectF3.bottom), 4);
        }
        rectF2.set(rectF);
    }

    public final void y() {
        float f16 = -getRotateDegrees();
        m2.j("CropLayout", "[onRevertRotate] currentDegrees=" + f16, null);
        if (f16 == 0.0f) {
            return;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, 0.0f, f16));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new r(this, new e0()));
        valueAnimatorOfPropertyValuesHolder.setDuration((long) (110 * (Math.abs(f16) / 90.0f)));
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public final void z(float f16, float f17, float f18) {
        if (getContentViewScale()[0] * f16 >= this.minScaleValue && getContentViewScale()[0] * f16 <= this.maxScaleValue) {
            if (this.contentView != null) {
                J(f16, f17, f18);
            }
        } else {
            if (this.Q) {
                return;
            }
            performHapticFeedback(0, 2);
            this.Q = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.mainMatrix = new Matrix();
        this.minScaleFactor = 0.25f;
        this.maxScaleFactor = 5.0f;
        this.minScaleValue = 1.0f;
        this.maxScaleValue = 1.0f;
        this.f198269z = true;
        this.B = 1.0f;
        this.visibilityRect = new RectF();
        this.widgetRect = new Rect();
        this.contentOriginalRect = new Rect();
        this.contentRect = new Rect();
        this.contentRectF = new RectF();
        this.contentBaseRect = new Rect();
        this.contentCenterRect = new Rect();
        this.viewScale = 1.0f;
        this.viewWidthScale = 1.0f;
        this.scaleType = k.f277377d;
        this.isFirstCancelOrUp = true;
        setBackgroundColor(getContext().getResources().getColor(R.color.black));
        this.R = new Matrix();
        this.S = new float[2];
        this.initFinish = j55.o.f277385d;
        this.tmpRectF = new RectF();
        this.f198266x0 = new float[2];
        this.f198268y0 = new float[9];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.mainMatrix = new Matrix();
        this.minScaleFactor = 0.25f;
        this.maxScaleFactor = 5.0f;
        this.minScaleValue = 1.0f;
        this.maxScaleValue = 1.0f;
        this.f198269z = true;
        this.B = 1.0f;
        this.visibilityRect = new RectF();
        this.widgetRect = new Rect();
        this.contentOriginalRect = new Rect();
        this.contentRect = new Rect();
        this.contentRectF = new RectF();
        this.contentBaseRect = new Rect();
        this.contentCenterRect = new Rect();
        this.viewScale = 1.0f;
        this.viewWidthScale = 1.0f;
        this.scaleType = k.f277377d;
        this.isFirstCancelOrUp = true;
        setBackgroundColor(getContext().getResources().getColor(R.color.black));
        this.R = new Matrix();
        this.S = new float[2];
        this.initFinish = j55.o.f277385d;
        this.tmpRectF = new RectF();
        this.f198266x0 = new float[2];
        this.f198268y0 = new float[9];
    }
}
