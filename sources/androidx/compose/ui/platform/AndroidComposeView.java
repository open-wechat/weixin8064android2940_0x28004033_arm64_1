package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.Constants;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u0007B\u0013\u0012\b\u0010\u00b8\u0001\u001a\u00030\u00b7\u0001\u00a2\u0006\u0006\b\u00b9\u0001\u0010\u00ba\u0001J\u001a\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0016@RX\u0096\u000e\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010-\u001a\u00020(8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00103\u001a\u00020.8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R.\u0010;\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\b0\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010A\u001a\u00020<8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010G\u001a\u00020B8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR(\u0010W\u001a\u00020N8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0004\bO\u0010P\u0012\u0004\bU\u0010V\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010]\u001a\u00020X8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R(\u0010f\u001a\u00020^8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0018\n\u0004\b_\u0010`\u0012\u0004\be\u0010V\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR/\u0010m\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00078F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR \u0010t\u001a\u00020n8\u0016X\u0096\u0004\u00a2\u0006\u0012\n\u0004\bo\u0010p\u0012\u0004\bs\u0010V\u001a\u0004\bq\u0010rR \u0010{\u001a\u00020u8\u0016X\u0097\u0004\u00a2\u0006\u0012\n\u0004\bv\u0010w\u0012\u0004\bz\u0010V\u001a\u0004\bx\u0010yR.\u0010\u0082\u0001\u001a\u00020|2\u0006\u0010\u0016\u001a\u00020|8V@RX\u0096\u008e\u0002\u00a2\u0006\u0014\n\u0004\b}\u0010h\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R3\u0010\u0089\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0016\u001a\u00030\u0083\u00018V@RX\u0096\u008e\u0002\u00a2\u0006\u0017\n\u0005\b\u0084\u0001\u0010h\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u008f\u0001\u001a\u00030\u008a\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R \u0010\u009b\u0001\u001a\u00030\u0096\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0017\u0010\u009e\u0001\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010\u00a2\u0001\u001a\u00030\u009f\u00018VX\u0096\u0004\u00a2\u0006\b\u001a\u0006\b\u00a0\u0001\u0010\u00a1\u0001R\u0018\u0010\u00a6\u0001\u001a\u00030\u00a3\u00018VX\u0096\u0004\u00a2\u0006\b\u001a\u0006\b\u00a4\u0001\u0010\u00a5\u0001R\u001a\u0010\u00aa\u0001\u001a\u0005\u0018\u00010\u00a7\u00018VX\u0096\u0004\u00a2\u0006\b\u001a\u0006\b\u00a8\u0001\u0010\u00a9\u0001R\u0018\u0010\u00ae\u0001\u001a\u00030\u00ab\u00018@X\u0080\u0004\u00a2\u0006\b\u001a\u0006\b\u00ac\u0001\u0010\u00ad\u0001R\u0016\u0010\u00b0\u0001\u001a\u00020^8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00af\u0001\u0010bR\u0016\u0010\u00b2\u0001\u001a\u00020N8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00b1\u0001\u0010RR\u0018\u0010\u00b6\u0001\u001a\u00030\u00b3\u00018VX\u0096\u0004\u00a2\u0006\b\u001a\u0006\b\u00b4\u0001\u0010\u00b5\u0001\u00a8\u0006\u00bb\u0001"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "Lq2/r1;", "", "Ll2/j0;", "Landroidx/lifecycle/f;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/m;", "Loh5/f0;", "callback", "setOnViewTreeOwnersAvailable", "", "accessibilityId", "Landroid/view/View;", "findViewByAccessibilityIdTraversal", "Lq2/o0;", "f", "Lq2/o0;", "getSharedDrawScope", "()Lq2/o0;", "sharedDrawScope", "Li3/f;", "<set-?>", "g", "Li3/f;", "getDensity", "()Li3/f;", Constants.PARAM_DENSITY, "Lq2/w;", "o", "Lq2/w;", "getRoot", "()Lq2/w;", "root", "Lq2/z1;", "p", "Lq2/z1;", "getRootForTest", "()Lq2/z1;", "rootForTest", "Lu2/z;", "q", "Lu2/z;", "getSemanticsOwner", "()Lu2/z;", "semanticsOwner", "Lw1/f;", "s", "Lw1/f;", "getAutofillTree", "()Lw1/f;", "autofillTree", "Landroid/content/res/Configuration;", "y", "Ldi5/l;", "getConfigurationChangeObserver", "()Ldi5/l;", "setConfigurationChangeObserver", "(Ldi5/l;)V", "configurationChangeObserver", "Landroidx/compose/ui/platform/l;", "B", "Landroidx/compose/ui/platform/l;", "getClipboardManager", "()Landroidx/compose/ui/platform/l;", "clipboardManager", "Landroidx/compose/ui/platform/k;", "C", "Landroidx/compose/ui/platform/k;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/k;", "accessibilityManager", "Lq2/w1;", "D", "Lq2/w1;", "getSnapshotObserver", "()Lq2/w1;", "snapshotObserver", "", ExifInterface.LONGITUDE_EAST, "Z", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "(Z)V", "getShowLayoutBounds$annotations", "()V", "showLayoutBounds", "Landroidx/compose/ui/platform/q4;", "K", "Landroidx/compose/ui/platform/q4;", "getViewConfiguration", "()Landroidx/compose/ui/platform/q4;", "viewConfiguration", "", "R", "J", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "(J)V", "getLastMatrixRecalculationAnimationTime$ui_release$annotations", "lastMatrixRecalculationAnimationTime", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lj1/u2;", "getViewTreeOwners", "()Landroidx/compose/ui/platform/m;", "setViewTreeOwners", "(Landroidx/compose/ui/platform/m;)V", "viewTreeOwners", "Lc3/g0;", "p1", "Lc3/g0;", "getTextInputService", "()Lc3/g0;", "getTextInputService$annotations", "textInputService", "Lb3/f;", "q1", "Lb3/f;", "getFontLoader", "()Lb3/f;", "getFontLoader$annotations", "fontLoader", "Lb3/g;", "r1", "getFontFamilyResolver", "()Lb3/g;", "setFontFamilyResolver", "(Lb3/g;)V", "fontFamilyResolver", "Li3/s;", "t1", "getLayoutDirection", "()Li3/s;", "setLayoutDirection", "(Li3/s;)V", "layoutDirection", "Lg2/a;", "u1", "Lg2/a;", "getHapticFeedBack", "()Lg2/a;", "hapticFeedBack", "Landroidx/compose/ui/platform/c4;", "w1", "Landroidx/compose/ui/platform/c4;", "getTextToolbar", "()Landroidx/compose/ui/platform/c4;", "textToolbar", "Ll2/q;", "I1", "Ll2/q;", "getPointerIconService", "()Ll2/q;", "pointerIconService", "getView", "()Landroid/view/View;", "view", "Ly1/k;", "getFocusManager", "()Ly1/k;", "focusManager", "Landroidx/compose/ui/platform/a5;", "getWindowInfo", "()Landroidx/compose/ui/platform/a5;", "windowInfo", "Lw1/b;", "getAutofill", "()Lw1/b;", "autofill", "Landroidx/compose/ui/platform/p1;", "getAndroidViewsHandler$ui_release", "()Landroidx/compose/ui/platform/p1;", "androidViewsHandler", "getMeasureIteration", "measureIteration", "getHasPendingMeasureOrLayout", "hasPendingMeasureOrLayout", "Lh2/b;", "getInputModeManager", "()Lh2/b;", "inputModeManager", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "ui_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes12.dex */
public final class AndroidComposeView extends ViewGroup implements q2.r1, q2.z1, l2.j0, androidx.lifecycle.f {
    public static Class J1;
    public static Method K1;
    public boolean A;
    public final k1.i A1;

    /* renamed from: B, reason: from kotlin metadata */
    public final l clipboardManager;
    public final t B1;

    /* renamed from: C, reason: from kotlin metadata */
    public final k accessibilityManager;
    public final Runnable C1;

    /* renamed from: D, reason: from kotlin metadata */
    public final q2.w1 snapshotObserver;
    public boolean D1;

    /* renamed from: E */
    public boolean showLayoutBounds;
    public final di5.a E1;
    public p1 F;
    public final boolean F1;
    public v2 G;
    public Canvas G1;
    public i3.c H;
    public int H1;
    public boolean I;

    /* renamed from: I1, reason: from kotlin metadata */
    public final l2.q pointerIconService;

    /* renamed from: J */
    public final q2.d1 f6133J;

    /* renamed from: K, reason: from kotlin metadata */
    public final q4 viewConfiguration;
    public long L;
    public final int[] M;
    public final float[] N;
    public final float[] P;
    public final float[] Q;

    /* renamed from: R, reason: from kotlin metadata */
    public long lastMatrixRecalculationAnimationTime;
    public boolean S;
    public long T;
    public boolean U;

    /* renamed from: V */
    public final j1.u2 viewTreeOwners;
    public di5.l W;

    /* renamed from: d */
    public long f6134d;

    /* renamed from: e */
    public final boolean f6135e;

    /* renamed from: f, reason: from kotlin metadata */
    public final q2.o0 sharedDrawScope;

    /* renamed from: g, reason: from kotlin metadata */
    public i3.f com.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String;

    /* renamed from: h */
    public final y1.m f6138h;

    /* renamed from: i */
    public final b5 f6139i;

    /* renamed from: l1 */
    public final c3.p0 f6140l1;

    /* renamed from: m */
    public final j2.d f6141m;

    /* renamed from: n */
    public final a2.v f6142n;

    /* renamed from: o, reason: from kotlin metadata */
    public final q2.w root;

    /* renamed from: p, reason: from kotlin metadata */
    public final q2.z1 rootForTest;

    /* renamed from: p0 */
    public final ViewTreeObserver.OnGlobalLayoutListener f6145p0;

    /* renamed from: p1, reason: from kotlin metadata */
    public final c3.g0 textInputService;

    /* renamed from: q, reason: from kotlin metadata */
    public final u2.z semanticsOwner;

    /* renamed from: q1, reason: from kotlin metadata */
    public final b3.f fontLoader;

    /* renamed from: r */
    public final x f6149r;

    /* renamed from: r1, reason: from kotlin metadata */
    public final j1.u2 fontFamilyResolver;

    /* renamed from: s, reason: from kotlin metadata */
    public final w1.f autofillTree;

    /* renamed from: s1 */
    public int f6152s1;

    /* renamed from: t */
    public final List f6153t;

    /* renamed from: t1, reason: from kotlin metadata */
    public final j1.u2 layoutDirection;

    /* renamed from: u */
    public List f6155u;

    /* renamed from: u1, reason: from kotlin metadata */
    public final g2.a hapticFeedBack;

    /* renamed from: v */
    public boolean f6157v;

    /* renamed from: v1 */
    public final h2.c f6158v1;

    /* renamed from: w */
    public final l2.h f6159w;

    /* renamed from: w1, reason: from kotlin metadata */
    public final c4 textToolbar;

    /* renamed from: x */
    public final l2.x f6161x;

    /* renamed from: x0 */
    public final ViewTreeObserver.OnScrollChangedListener f6162x0;

    /* renamed from: x1 */
    public MotionEvent f6163x1;

    /* renamed from: y, reason: from kotlin metadata */
    public di5.l configurationChangeObserver;

    /* renamed from: y0 */
    public final ViewTreeObserver.OnTouchModeChangeListener f6165y0;

    /* renamed from: y1 */
    public long f6166y1;

    /* renamed from: z */
    public final w1.a f6167z;

    /* renamed from: z1 */
    public final z4 f6168z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f6134d = z1.e.f441009d;
        this.f6135e = true;
        this.sharedDrawScope = new q2.o0(null, 1, null);
        this.com.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String = i3.a.a(context);
        AtomicInteger atomicInteger = u2.p.f369087f;
        u2.p pVar = new u2.p(u2.p.f369087f.addAndGet(1), false, false, v.f6433d);
        y1.m mVar = new y1.m(null, 1, null);
        this.f6138h = mVar;
        this.f6139i = new b5();
        j2.d dVar = new j2.d(new q(this), null);
        this.f6141m = dVar;
        v1.p pVar2 = v1.p.f377778d;
        u uVar = u.f6426d;
        p2.f fVar = n2.c.f308235a;
        v1.t tVarA = f3.a(pVar2, e3.f6234d, new i2.b(new n2.b(uVar), null, n2.c.f308235a));
        this.f6142n = new a2.v();
        q2.w wVar = new q2.w(false, 1, null);
        wVar.L(o2.u1.f316046b);
        wVar.M(pVar.p(tVarA).p(mVar.f428664b).p(dVar));
        wVar.K(getCom.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String());
        this.root = wVar;
        this.rootForTest = this;
        this.semanticsOwner = new u2.z(getRoot());
        x xVar = new x(this);
        this.f6149r = xVar;
        this.autofillTree = new w1.f();
        this.f6153t = new ArrayList();
        this.f6159w = new l2.h();
        this.f6161x = new l2.x(getRoot());
        this.configurationChangeObserver = p.f6366d;
        int i16 = Build.VERSION.SDK_INT;
        this.f6167z = i16 >= 26 ? new w1.a(this, getAutofillTree()) : null;
        this.clipboardManager = new l(context);
        this.accessibilityManager = new k(context);
        this.snapshotObserver = new q2.w1(new w(this));
        this.f6133J = new q2.d1(getRoot());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        kotlin.jvm.internal.o.f(viewConfiguration, "get(context)");
        this.viewConfiguration = new o1(viewConfiguration);
        this.L = i3.m.f266505b;
        this.M = new int[]{0, 0};
        this.N = a2.j0.a(null, 1, null);
        this.P = a2.j0.a(null, 1, null);
        this.Q = a2.j0.a(null, 1, null);
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.T = z1.e.f441008c;
        this.U = true;
        this.viewTreeOwners = j1.r4.c(null, null, 2, null);
        this.f6145p0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Class cls = AndroidComposeView.J1;
                AndroidComposeView this$0 = this.f6169d;
                kotlin.jvm.internal.o.g(this$0, "this$0");
                this$0.x();
            }
        };
        this.f6162x0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$b
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                Class cls = AndroidComposeView.J1;
                AndroidComposeView this$0 = this.f6170a;
                kotlin.jvm.internal.o.g(this$0, "this$0");
                this$0.x();
            }
        };
        this.f6165y0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$c
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z16) {
                Class cls = AndroidComposeView.J1;
                AndroidComposeView this$0 = this.f6171d;
                kotlin.jvm.internal.o.g(this$0, "this$0");
                ((j1.p4) this$0.f6158v1.f258081a).setValue(new h2.a(z16 ? 1 : 2));
                y1.n.b(this$0.f6138h.f428663a);
            }
        };
        c3.p0 p0Var = new c3.p0(this);
        this.f6140l1 = p0Var;
        this.textInputService = new c3.g0(p0Var);
        this.fontLoader = new b1(context);
        this.fontFamilyResolver = j1.r4.b(b3.m.a(context), j1.b4.f275564a);
        Configuration configuration = context.getResources().getConfiguration();
        kotlin.jvm.internal.o.f(configuration, "context.resources.configuration");
        this.f6152s1 = i16 >= 31 ? configuration.fontWeightAdjustment : 0;
        Configuration configuration2 = context.getResources().getConfiguration();
        kotlin.jvm.internal.o.f(configuration2, "context.resources.configuration");
        int layoutDirection = configuration2.getLayoutDirection();
        i3.s sVar = i3.s.Ltr;
        if (layoutDirection != 0 && layoutDirection == 1) {
            sVar = i3.s.Rtl;
        }
        this.layoutDirection = j1.r4.c(sVar, null, 2, null);
        this.hapticFeedBack = new g2.b(this);
        this.f6158v1 = new h2.c(isInTouchMode() ? 1 : 2, new n(this), null);
        this.textToolbar = new c1(this);
        this.f6168z1 = new z4();
        this.A1 = new k1.i(new di5.a[16], 0);
        this.B1 = new t(this);
        this.C1 = new AndroidComposeView$$d(this);
        this.E1 = new s(this);
        setWillNotDraw(false);
        setFocusable(true);
        if (i16 >= 26) {
            k0.f6286a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        setTransitionGroup(true);
        g4.o1.l(this, xVar);
        getRoot().a(this);
        if (i16 >= 29) {
            i0.f6261a.a(this);
        }
        String BRAND = Build.BRAND;
        kotlin.jvm.internal.o.f(BRAND, "BRAND");
        this.F1 = wk5.n0.y(BRAND, "vivo", false);
        this.pointerIconService = new r(this);
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static /* synthetic */ void getTextInputService$annotations() {
    }

    private void setFontFamilyResolver(b3.g gVar) {
        ((j1.p4) this.fontFamilyResolver).setValue(gVar);
    }

    private void setLayoutDirection(i3.s sVar) {
        ((j1.p4) this.layoutDirection).setValue(sVar);
    }

    private final void setViewTreeOwners(m mVar) {
        ((j1.p4) this.viewTreeOwners).setValue(mVar);
    }

    public final void a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).l();
            } else if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt);
            }
        }
    }

    @Override // android.view.View
    public void autofill(SparseArray values) {
        w1.a aVar;
        kotlin.jvm.internal.o.g(values, "values");
        if (!(Build.VERSION.SDK_INT >= 26) || (aVar = this.f6167z) == null) {
            return;
        }
        int size = values.size();
        for (int i16 = 0; i16 < size; i16++) {
            int iKeyAt = values.keyAt(i16);
            AutofillValue value = (AutofillValue) values.get(iKeyAt);
            w1.d dVar = w1.d.f388283a;
            kotlin.jvm.internal.o.f(value, "value");
            if (dVar.d(value)) {
                String value2 = dVar.i(value).toString();
                w1.f fVar = aVar.f388280b;
                fVar.getClass();
                kotlin.jvm.internal.o.g(value2, "value");
                s.e.a(((LinkedHashMap) fVar.f388285a).get(Integer.valueOf(iKeyAt)));
            } else {
                if (dVar.b(value)) {
                    throw new oh5.k("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (dVar.c(value)) {
                    throw new oh5.k("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (dVar.e(value)) {
                    throw new oh5.k("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public final oh5.l b(int i16) {
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        if (mode == Integer.MIN_VALUE) {
            return new oh5.l(0, Integer.valueOf(size));
        }
        if (mode == 0) {
            return new oh5.l(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return new oh5.l(Integer.valueOf(size), Integer.valueOf(size));
        }
        throw new IllegalStateException();
    }

    public final View c(int i16, View view) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", new Class[0]);
        declaredMethod.setAccessible(true);
        if (kotlin.jvm.internal.o.b(declaredMethod.invoke(view, new Object[0]), Integer.valueOf(i16))) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = viewGroup.getChildAt(i17);
            kotlin.jvm.internal.o.f(childAt, "currentView.getChildAt(i)");
            View viewC = c(i16, childAt);
            if (viewC != null) {
                return viewC;
            }
        }
        return null;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return this.f6149r.b(false, i16, this.f6134d);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i16) {
        return this.f6149r.b(true, i16, this.f6134d);
    }

    public final int d(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.N;
        removeCallbacks(this.B1);
        try {
            this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
            a2.j0.d(fArr);
            w(this, fArr);
            j3.a(fArr, this.P);
            long jB = a2.j0.b(fArr, z1.f.a(motionEvent.getX(), motionEvent.getY()));
            this.T = z1.f.a(motionEvent.getRawX() - z1.e.c(jB), motionEvent.getRawY() - z1.e.d(jB));
            boolean z16 = true;
            this.S = true;
            q2.d1 d1Var = this.f6133J;
            if (d1Var.e(null)) {
                requestLayout();
            }
            d1Var.b(false);
            int actionMasked2 = motionEvent.getActionMasked();
            MotionEvent motionEvent2 = this.f6163x1;
            boolean z17 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
            if (motionEvent2 != null) {
                if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                    if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        this.f6161x.b();
                    } else if (motionEvent2.getActionMasked() != 10 && z17) {
                        v(motionEvent2, 10, motionEvent2.getEventTime(), true);
                    }
                }
            }
            if (motionEvent.getToolType(0) != 3) {
                z16 = false;
            }
            if (!z17 && z16 && actionMasked2 != 3 && actionMasked2 != 9 && h(motionEvent)) {
                v(motionEvent, 9, motionEvent.getEventTime(), true);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            this.f6163x1 = MotionEvent.obtainNoHistory(motionEvent);
            int iU = u(motionEvent);
            j0.f6279a.a(this, null);
            return iU;
        } finally {
            this.S = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x008b A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dispatchDraw(android.graphics.Canvas r10) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        float fA;
        i2.b bVar;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(event);
        }
        if (event.isFromSource(4194304)) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            float f16 = -event.getAxisValue(26);
            Context context = getContext();
            int i16 = Build.VERSION.SDK_INT;
            if (i16 >= 26) {
                Method method = g4.r1.f235940a;
                fA = g4.p1.b(viewConfiguration);
            } else {
                fA = g4.r1.a(viewConfiguration, context);
            }
            n2.d dVar = new n2.d(fA * f16, f16 * (i16 >= 26 ? g4.p1.a(viewConfiguration) : g4.r1.a(viewConfiguration, getContext())), event.getEventTime());
            y1.p pVarA = y1.n.a(this.f6138h.f428663a);
            if (pVarA == null || (bVar = pVarA.f428677i) == null) {
                return false;
            }
            if (!bVar.b(dVar) && !bVar.a(dVar)) {
                return false;
            }
        } else if ((d(event) & 1) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x00fd, code lost:
    
        if (r3 != Integer.MIN_VALUE) goto L131;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchHoverEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        y1.p pVarB;
        q2.w wVar;
        kotlin.jvm.internal.o.g(event, "event");
        if (!isFocused()) {
            return super.dispatchKeyEvent(event);
        }
        j2.d dVar = this.f6141m;
        dVar.getClass();
        y1.p pVar = dVar.f276120f;
        if (pVar != null && (pVarB = y1.l0.b(pVar)) != null) {
            q2.c1 c1Var = pVarB.f428682q;
            j2.d dVar2 = null;
            if (c1Var != null && (wVar = c1Var.f332354h) != null) {
                k1.i iVar = pVarB.f428685t;
                int i16 = iVar.f285542f;
                if (i16 > 0) {
                    Object[] objArr = iVar.f285540d;
                    int i17 = 0;
                    do {
                        j2.d dVar3 = (j2.d) objArr[i17];
                        if (kotlin.jvm.internal.o.b(dVar3.f276122h, wVar)) {
                            if (dVar2 == null) {
                                dVar2 = dVar3;
                                break;
                            }
                            q2.w wVar2 = dVar3.f276122h;
                            j2.d dVar4 = dVar2;
                            while (!kotlin.jvm.internal.o.b(dVar4, dVar3)) {
                                dVar4 = dVar4.f276121g;
                                if (dVar4 == null || !kotlin.jvm.internal.o.b(dVar4.f276122h, wVar2)) {
                                    dVar2 = dVar3;
                                    break;
                                }
                            }
                        }
                        i17++;
                    } while (i17 < i16);
                }
                if (dVar2 == null) {
                    dVar2 = pVarB.f428684s;
                }
            }
            if (dVar2 != null) {
                if (dVar2.b(event)) {
                    return true;
                }
                return dVar2.a(event);
            }
        }
        throw new IllegalStateException("KeyEvent can't be processed because this key input node is not active.".toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0039  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "motionEvent"
            kotlin.jvm.internal.o.g(r7, r0)
            boolean r0 = r6.D1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L3e
            java.lang.Runnable r0 = r6.C1
            r6.removeCallbacks(r0)
            android.view.MotionEvent r3 = r6.f6163x1
            kotlin.jvm.internal.o.d(r3)
            int r4 = r7.getActionMasked()
            if (r4 != 0) goto L39
            int r4 = r3.getSource()
            int r5 = r7.getSource()
            if (r4 != r5) goto L32
            int r3 = r3.getToolType(r2)
            int r4 = r7.getToolType(r2)
            if (r3 == r4) goto L30
            goto L32
        L30:
            r3 = r2
            goto L33
        L32:
            r3 = r1
        L33:
            if (r3 == 0) goto L36
            goto L39
        L36:
            r6.D1 = r2
            goto L3e
        L39:
            androidx.compose.ui.platform.AndroidComposeView$$d r0 = (androidx.compose.ui.platform.AndroidComposeView$$d) r0
            r0.run()
        L3e:
            boolean r0 = r6.g(r7)
            if (r0 == 0) goto L45
            return r2
        L45:
            int r0 = r7.getActionMasked()
            r3 = 2
            if (r0 != r3) goto L53
            boolean r0 = r6.i(r7)
            if (r0 != 0) goto L53
            return r2
        L53:
            int r7 = r6.d(r7)
            r0 = r7 & 2
            if (r0 == 0) goto L5d
            r0 = r1
            goto L5e
        L5d:
            r0 = r2
        L5e:
            if (r0 == 0) goto L67
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L67:
            r7 = r7 & r1
            if (r7 == 0) goto L6b
            goto L6c
        L6b:
            r1 = r2
        L6c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(q2.w wVar) {
        wVar.v();
        k1.i iVarR = wVar.r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                e((q2.w) objArr[i17]);
                i17++;
            } while (i17 < i16);
        }
    }

    public final void f(q2.w wVar) {
        int i16 = 0;
        this.f6133J.i(wVar, false);
        k1.i iVarR = wVar.r();
        int i17 = iVarR.f285542f;
        if (i17 > 0) {
            Object[] objArr = iVarR.f285540d;
            do {
                f((q2.w) objArr[i16]);
                i16++;
            } while (i16 < i17);
        }
    }

    public final View findViewByAccessibilityIdTraversal(int accessibilityId) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View viewC = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
                if (objInvoke instanceof View) {
                    viewC = (View) objInvoke;
                }
            } else {
                viewC = c(accessibilityId, this);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewC;
    }

    public final boolean g(MotionEvent motionEvent) {
        return Float.isNaN(motionEvent.getX()) || Float.isNaN(motionEvent.getY()) || Float.isNaN(motionEvent.getRawX()) || Float.isNaN(motionEvent.getRawY());
    }

    public final p1 getAndroidViewsHandler$ui_release() {
        if (this.F == null) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "context");
            p1 p1Var = new p1(context);
            this.F = p1Var;
            addView(p1Var);
        }
        p1 p1Var2 = this.F;
        kotlin.jvm.internal.o.d(p1Var2);
        return p1Var2;
    }

    @Override // q2.r1
    public w1.b getAutofill() {
        return this.f6167z;
    }

    @Override // q2.r1
    public w1.f getAutofillTree() {
        return this.autofillTree;
    }

    public final di5.l getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    @Override // q2.r1
    /* renamed from: getDensity, reason: from getter */
    public i3.f getCom.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String() {
        return this.com.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String;
    }

    @Override // q2.r1
    public y1.k getFocusManager() {
        return this.f6138h;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(rect, "rect");
        y1.p pVarA = y1.n.a(this.f6138h.f428663a);
        if (pVarA != null) {
            z1.g gVarD = y1.l0.d(pVarA);
            rect.left = fi5.d.b(gVarD.f441013a);
            rect.top = fi5.d.b(gVarD.f441014b);
            rect.right = fi5.d.b(gVarD.f441015c);
            rect.bottom = fi5.d.b(gVarD.f441016d);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // q2.r1
    public b3.g getFontFamilyResolver() {
        return (b3.g) this.fontFamilyResolver.getValue();
    }

    @Override // q2.r1
    public b3.f getFontLoader() {
        return this.fontLoader;
    }

    @Override // q2.r1
    public g2.a getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return !this.f6133J.f332373b.f332405a.isEmpty();
    }

    @Override // q2.r1
    public h2.b getInputModeManager() {
        return this.f6158v1;
    }

    /* renamed from: getLastMatrixRecalculationAnimationTime$ui_release, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, q2.r1
    public i3.s getLayoutDirection() {
        return (i3.s) this.layoutDirection.getValue();
    }

    public long getMeasureIteration() {
        q2.d1 d1Var = this.f6133J;
        if (d1Var.f332374c) {
            return d1Var.f332377f;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass".toString());
    }

    @Override // q2.r1
    public l2.q getPointerIconService() {
        return this.pointerIconService;
    }

    public q2.w getRoot() {
        return this.root;
    }

    public q2.z1 getRootForTest() {
        return this.rootForTest;
    }

    public u2.z getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // q2.r1
    public q2.o0 getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // q2.r1
    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // q2.r1
    public q2.w1 getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // q2.r1
    public c3.g0 getTextInputService() {
        return this.textInputService;
    }

    @Override // q2.r1
    public c4 getTextToolbar() {
        return this.textToolbar;
    }

    public View getView() {
        return this;
    }

    @Override // q2.r1
    public q4 getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final m getViewTreeOwners() {
        return (m) this.viewTreeOwners.getValue();
    }

    @Override // q2.r1
    public a5 getWindowInfo() {
        return this.f6139i;
    }

    public final boolean h(MotionEvent motionEvent) {
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        if (0.0f <= x16 && x16 <= ((float) getWidth())) {
            if (0.0f <= y16 && y16 <= ((float) getHeight())) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (motionEvent.getPointerCount() != 1 || (motionEvent2 = this.f6163x1) == null) {
            return true;
        }
        if (motionEvent.getRawX() == motionEvent2.getRawX()) {
            return !((motionEvent.getRawY() > motionEvent2.getRawY() ? 1 : (motionEvent.getRawY() == motionEvent2.getRawY() ? 0 : -1)) == 0);
        }
        return true;
    }

    public long j(long j16) {
        p();
        long jB = a2.j0.b(this.N, j16);
        return z1.f.a(z1.e.c(jB) + z1.e.c(this.T), z1.e.d(jB) + z1.e.d(this.T));
    }

    public final void k(q2.o1 layer, boolean z16) {
        kotlin.jvm.internal.o.g(layer, "layer");
        List list = this.f6153t;
        if (!z16) {
            if (!this.f6157v && !list.remove(layer)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            if (!this.f6157v) {
                list.add(layer);
                return;
            }
            List arrayList = this.f6155u;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f6155u = arrayList;
            }
            arrayList.add(layer);
        }
    }

    public void l() {
        if (this.A) {
            t1.r0 r0Var = getSnapshotObserver().f332509a;
            r0Var.getClass();
            synchronized (r0Var.f360186d) {
                k1.i iVar = r0Var.f360186d;
                int i16 = iVar.f285542f;
                if (i16 > 0) {
                    Object[] objArr = iVar.f285540d;
                    int i17 = 0;
                    do {
                        k1.e eVar = ((t1.n0) objArr[i17]).f360165b;
                        int i18 = eVar.f285533d;
                        int i19 = 0;
                        for (int i26 = 0; i26 < i18; i26++) {
                            int i27 = eVar.f285530a[i26];
                            k1.d dVar = eVar.f285532c[i27];
                            kotlin.jvm.internal.o.d(dVar);
                            int i28 = dVar.f285528d;
                            int i29 = 0;
                            for (int i36 = 0; i36 < i28; i36++) {
                                Object obj = dVar.f285529e[i36];
                                if (obj == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                                }
                                if (!Boolean.valueOf(!((q2.s1) obj).isValid()).booleanValue()) {
                                    if (i29 != i36) {
                                        dVar.f285529e[i29] = obj;
                                    }
                                    i29++;
                                }
                            }
                            int i37 = dVar.f285528d;
                            for (int i38 = i29; i38 < i37; i38++) {
                                dVar.f285529e[i38] = null;
                            }
                            dVar.f285528d = i29;
                            if (i29 > 0) {
                                if (i19 != i26) {
                                    int[] iArr = eVar.f285530a;
                                    int i39 = iArr[i19];
                                    iArr[i19] = i27;
                                    iArr[i26] = i39;
                                }
                                i19++;
                            }
                        }
                        int i46 = eVar.f285533d;
                        for (int i47 = i19; i47 < i46; i47++) {
                            eVar.f285531b[eVar.f285530a[i47]] = null;
                        }
                        eVar.f285533d = i19;
                        i17++;
                    } while (i17 < i16);
                }
            }
            this.A = false;
        }
        p1 p1Var = this.F;
        if (p1Var != null) {
            a(p1Var);
        }
        while (this.A1.j()) {
            int i48 = this.A1.f285542f;
            for (int i49 = 0; i49 < i48; i49++) {
                Object[] objArr2 = this.A1.f285540d;
                di5.a aVar = (di5.a) objArr2[i49];
                objArr2[i49] = null;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            k1.i iVar2 = this.A1;
            if (i48 > 0) {
                int i56 = iVar2.f285542f;
                if (i48 < i56) {
                    Object[] objArr3 = iVar2.f285540d;
                    ph5.v.k(objArr3, objArr3, 0, i48, i56);
                }
                int i57 = iVar2.f285542f;
                int i58 = i57 - (i48 + 0);
                int i59 = i57 - 1;
                if (i58 <= i59) {
                    int i66 = i58;
                    while (true) {
                        iVar2.f285540d[i66] = null;
                        if (i66 == i59) {
                            break;
                        } else {
                            i66++;
                        }
                    }
                }
                iVar2.f285542f = i58;
            } else {
                iVar2.getClass();
            }
        }
    }

    public void m(q2.w layoutNode) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        x xVar = this.f6149r;
        xVar.getClass();
        xVar.f6492t = true;
        if (xVar.j()) {
            xVar.k(layoutNode);
        }
    }

    public void n() {
        x xVar = this.f6149r;
        xVar.f6492t = true;
        if (!xVar.j() || xVar.f6498z) {
            return;
        }
        xVar.f6498z = true;
        xVar.f6483h.post(xVar.A);
    }

    public final void o(float[] fArr, float f16, float f17) {
        float[] fArr2 = this.Q;
        a2.j0.d(fArr2);
        a2.j0.e(this.Q, f16, f17, 0.0f, 4, null);
        l0.a(fArr, fArr2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        androidx.lifecycle.y yVar;
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.y yVar2;
        w1.a aVar;
        super.onAttachedToWindow();
        f(getRoot());
        e(getRoot());
        getSnapshotObserver().f332509a.c();
        boolean z16 = true;
        if ((Build.VERSION.SDK_INT >= 26) && (aVar = this.f6167z) != null) {
            w1.e.f388284a.a(aVar);
        }
        androidx.lifecycle.y yVarA = androidx.lifecycle.n1.a(this);
        h5.f fVarA = h5.i.a(this);
        m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (yVarA == null || fVarA == null || (yVarA == (yVar2 = viewTreeOwners.f6312a) && fVarA == yVar2))) {
            z16 = false;
        }
        if (z16) {
            if (yVarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (fVarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (yVar = viewTreeOwners.f6312a) != null && (lifecycle = yVar.getLifecycle()) != null) {
                lifecycle.c(this);
            }
            yVarA.getLifecycle().a(this);
            m mVar = new m(yVarA, fVarA);
            setViewTreeOwners(mVar);
            di5.l lVar = this.W;
            if (lVar != null) {
                lVar.invoke(mVar);
            }
            this.W = null;
        }
        m viewTreeOwners2 = getViewTreeOwners();
        kotlin.jvm.internal.o.d(viewTreeOwners2);
        viewTreeOwners2.f6312a.getLifecycle().a(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f6145p0);
        getViewTreeObserver().addOnScrollChangedListener(this.f6162x0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f6165y0);
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        return this.f6140l1.f19323c;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "context");
        this.com.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String = i3.a.a(context);
        int i16 = Build.VERSION.SDK_INT;
        if ((i16 >= 31 ? newConfig.fontWeightAdjustment : 0) != this.f6152s1) {
            this.f6152s1 = i16 >= 31 ? newConfig.fontWeightAdjustment : 0;
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "context");
            setFontFamilyResolver(b3.m.a(context2));
        }
        this.configurationChangeObserver.invoke(newConfig);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        int i16;
        int i17;
        CharSequence charSequence;
        int i18;
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.o.g(outAttrs, "outAttrs");
        c3.p0 p0Var = this.f6140l1;
        p0Var.getClass();
        if (!p0Var.f19323c) {
            return null;
        }
        c3.l imeOptions = p0Var.f19327g;
        c3.e0 textFieldValue = p0Var.f19326f;
        kotlin.jvm.internal.o.g(imeOptions, "imeOptions");
        kotlin.jvm.internal.o.g(textFieldValue, "textFieldValue");
        int i19 = imeOptions.f19310e;
        boolean z16 = i19 == 1;
        boolean z17 = imeOptions.f19306a;
        if (z16) {
            i16 = z17 ? 6 : 0;
        } else {
            if (i19 == 0) {
                i16 = 1;
            } else {
                if (i19 == 2) {
                    i16 = 2;
                } else {
                    if (i19 == 6) {
                        i16 = 5;
                    } else {
                        if (i19 == 5) {
                            i16 = 7;
                        } else {
                            if (i19 == 3) {
                                i16 = 3;
                            } else {
                                if (i19 == 4) {
                                    i16 = 4;
                                } else {
                                    if (!(i19 == 7)) {
                                        throw new IllegalStateException("invalid ImeAction".toString());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        outAttrs.imeOptions = i16;
        int i26 = imeOptions.f19309d;
        if (i26 == 1) {
            outAttrs.inputType = 1;
        } else {
            if (i26 == 2) {
                outAttrs.inputType = 1;
                outAttrs.imeOptions = Integer.MIN_VALUE | i16;
            } else {
                if (i26 == 3) {
                    outAttrs.inputType = 2;
                } else {
                    if (i26 == 4) {
                        outAttrs.inputType = 3;
                    } else {
                        if (i26 == 5) {
                            outAttrs.inputType = 17;
                        } else {
                            if (i26 == 6) {
                                outAttrs.inputType = 33;
                            } else {
                                if (i26 == 7) {
                                    outAttrs.inputType = 129;
                                } else {
                                    if (i26 == 8) {
                                        outAttrs.inputType = 18;
                                    } else {
                                        if (!(i26 == 9)) {
                                            throw new IllegalStateException("Invalid Keyboard Type".toString());
                                        }
                                        outAttrs.inputType = 8194;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!z17) {
            int i27 = outAttrs.inputType;
            if ((i27 & 1) == 1) {
                outAttrs.inputType = i27 | 131072;
                if (i19 == 1) {
                    outAttrs.imeOptions |= 1073741824;
                }
            }
        }
        int i28 = outAttrs.inputType;
        if ((i28 & 1) == 1) {
            int i29 = imeOptions.f19307b;
            if (i29 == 1) {
                outAttrs.inputType = i28 | 4096;
            } else {
                if (i29 == 2) {
                    outAttrs.inputType = i28 | 8192;
                } else {
                    if (i29 == 3) {
                        outAttrs.inputType = i28 | 16384;
                    }
                }
            }
            if (imeOptions.f19308c) {
                outAttrs.inputType |= 32768;
            }
        }
        int i36 = w2.m1.f388579c;
        long j16 = textFieldValue.f19283b;
        outAttrs.initialSelStart = (int) (j16 >> 32);
        outAttrs.initialSelEnd = w2.m1.c(j16);
        String str = textFieldValue.f19282a.f388478d;
        int i37 = Build.VERSION.SDK_INT;
        if (i37 >= 30) {
            outAttrs.setInitialSurroundingSubText(str, 0);
        } else {
            str.getClass();
            if (i37 >= 30) {
                outAttrs.setInitialSurroundingSubText(str, 0);
            } else {
                int i38 = outAttrs.initialSelStart;
                int i39 = outAttrs.initialSelEnd;
                int i46 = i38 > i39 ? i39 + 0 : i38 + 0;
                int i47 = i38 > i39 ? i38 - 0 : i39 + 0;
                int length = str.length();
                if (i46 < 0) {
                    i17 = 0;
                    charSequence = null;
                } else if (i47 > length) {
                    charSequence = null;
                    i17 = 0;
                } else {
                    int i48 = outAttrs.inputType & 4095;
                    if (i48 == 129 || i48 == 225 || i48 == 18) {
                        j4.a.a(outAttrs, null, 0, 0);
                    } else if (length <= 2048) {
                        j4.a.a(outAttrs, str, i46, i47);
                    } else {
                        int i49 = i47 - i46;
                        int i56 = i49 > 1024 ? 0 : i49;
                        int i57 = 2048 - i56;
                        int iMin = Math.min(str.length() - i47, i57 - Math.min(i46, (int) (i57 * 0.8d)));
                        int iMin2 = Math.min(i46, i57 - iMin);
                        int i58 = i46 - iMin2;
                        if (Character.isLowSurrogate(str.charAt(i58))) {
                            i58++;
                            iMin2--;
                        }
                        if (Character.isHighSurrogate(str.charAt((i47 + iMin) - 1))) {
                            iMin--;
                        }
                        int i59 = iMin2 + i56 + iMin;
                        if (i56 != i49) {
                            CharSequence charSequenceSubSequence2 = str.subSequence(i58, i58 + iMin2);
                            CharSequence charSequenceSubSequence3 = str.subSequence(i47, iMin + i47);
                            i18 = 0;
                            charSequenceSubSequence = TextUtils.concat(charSequenceSubSequence2, charSequenceSubSequence3);
                        } else {
                            i18 = 0;
                            charSequenceSubSequence = str.subSequence(i58, i59 + i58);
                        }
                        int i66 = iMin2 + i18;
                        j4.a.a(outAttrs, charSequenceSubSequence, i66, i56 + i66);
                    }
                }
                j4.a.a(outAttrs, charSequence, i17, i17);
            }
        }
        outAttrs.imeOptions |= TPMediaCodecProfileLevel.HEVCHighTierLevel62;
        c3.y yVar = new c3.y(p0Var.f19326f, new c3.j0(p0Var), p0Var.f19327g.f19308c);
        p0Var.f19328h = yVar;
        return yVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        w1.a aVar;
        androidx.lifecycle.y yVar;
        androidx.lifecycle.o lifecycle;
        super.onDetachedFromWindow();
        t1.r0 r0Var = getSnapshotObserver().f332509a;
        t1.i iVar = r0Var.f360187e;
        if (iVar != null) {
            ((t1.k) iVar).dispose();
        }
        r0Var.a();
        m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (yVar = viewTreeOwners.f6312a) != null && (lifecycle = yVar.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        if ((Build.VERSION.SDK_INT >= 26) && (aVar = this.f6167z) != null) {
            w1.e.f388284a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f6145p0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f6162x0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f6165y0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z16, int i16, Rect rect) {
        super.onFocusChanged(z16, i16, rect);
        y1.m mVar = this.f6138h;
        if (!z16) {
            y1.k0.c(mVar.f428663a, true);
            return;
        }
        y1.p pVar = mVar.f428663a;
        if (pVar.f428674f == y1.j0.Inactive) {
            pVar.a(y1.j0.Active);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.H = null;
        x();
        if (this.F != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i18 - i16, i19 - i17);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        q2.d1 d1Var = this.f6133J;
        if (!isAttachedToWindow()) {
            f(getRoot());
        }
        oh5.l lVarB = b(i16);
        int iIntValue = ((Number) lVarB.f319907d).intValue();
        int iIntValue2 = ((Number) lVarB.f319908e).intValue();
        oh5.l lVarB2 = b(i17);
        long jA = i3.d.a(iIntValue, iIntValue2, ((Number) lVarB2.f319907d).intValue(), ((Number) lVarB2.f319908e).intValue());
        i3.c cVar = this.H;
        if (cVar == null) {
            this.H = new i3.c(jA);
            this.I = false;
        } else {
            if (!(cVar != null ? i3.c.b(cVar.f266494a, jA) : false)) {
                this.I = true;
            }
        }
        d1Var.j(jA);
        d1Var.e(this.E1);
        setMeasuredDimension(getRoot().f332481J.f316012d, getRoot().f332481J.f316013e);
        if (this.F != null) {
            getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f332481J.f316012d, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f332481J.f316013e, 1073741824));
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i16) {
        w1.a aVar;
        if (!(Build.VERSION.SDK_INT >= 26) || viewStructure == null || (aVar = this.f6167z) == null) {
            return;
        }
        w1.c cVar = w1.c.f388282a;
        w1.f fVar = aVar.f388280b;
        int iA = cVar.a(viewStructure, fVar.f388285a.size());
        for (Map.Entry entry : ((LinkedHashMap) fVar.f388285a).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            s.e.a(entry.getValue());
            ViewStructure viewStructureB = cVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                w1.d dVar = w1.d.f388283a;
                AutofillId autofillIdA = dVar.a(viewStructure);
                kotlin.jvm.internal.o.d(autofillIdA);
                dVar.g(viewStructureB, autofillIdA, iIntValue);
                cVar.d(viewStructureB, iIntValue, aVar.f388279a.getContext().getPackageName(), null, null);
                dVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onResume(androidx.lifecycle.y owner) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(owner, "owner");
        boolean zBooleanValue = false;
        try {
            if (J1 == null) {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                J1 = cls;
                K1 = cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = K1;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } catch (Exception unused) {
        }
        setShowLayoutBounds(zBooleanValue);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i16) {
        if (this.f6135e) {
            i3.s sVar = i3.s.Ltr;
            if (i16 != 0 && i16 == 1) {
                sVar = i3.s.Rtl;
            }
            setLayoutDirection(sVar);
            y1.m mVar = this.f6138h;
            mVar.getClass();
            mVar.f428665c = sVar;
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        ((j1.p4) this.f6139i.f6200a).setValue(Boolean.valueOf(z16));
        super.onWindowFocusChanged(z16);
    }

    public final void p() {
        if (this.S) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            float[] fArr = this.N;
            a2.j0.d(fArr);
            w(this, fArr);
            j3.a(fArr, this.P);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.M;
            view.getLocationOnScreen(iArr);
            float f16 = iArr[0];
            float f17 = iArr[1];
            view.getLocationInWindow(iArr);
            this.T = z1.f.a(f16 - iArr[0], f17 - iArr[1]);
        }
    }

    public final boolean q(q2.o1 layer) {
        z4 z4Var;
        Reference referencePoll;
        kotlin.jvm.internal.o.g(layer, "layer");
        if (this.G != null) {
            t4 t4Var = v4.f6452s;
        }
        do {
            z4Var = this.f6168z1;
            referencePoll = z4Var.f6529b.poll();
            if (referencePoll != null) {
                z4Var.f6528a.k(referencePoll);
            }
        } while (referencePoll != null);
        z4Var.f6528a.b(new WeakReference(layer, z4Var.f6529b));
        return true;
    }

    public void r(di5.a listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        k1.i iVar = this.A1;
        if (iVar.f(listener)) {
            return;
        }
        iVar.b(listener);
    }

    public final void s(q2.w wVar) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (this.I && wVar != null) {
            while (wVar != null && wVar.E == q2.e0.InMeasureBlock) {
                wVar = wVar.n();
            }
            if (wVar == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final void setConfigurationChangeObserver(di5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<set-?>");
        this.configurationChangeObserver = lVar;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j16) {
        this.lastMatrixRecalculationAnimationTime = j16;
    }

    public final void setOnViewTreeOwnersAvailable(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            callback.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.W = callback;
    }

    @Override // q2.r1
    public void setShowLayoutBounds(boolean z16) {
        this.showLayoutBounds = z16;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public long t(long j16) {
        p();
        return a2.j0.b(this.P, z1.f.a(z1.e.c(j16) - z1.e.c(this.T), z1.e.d(j16) - z1.e.d(this.T)));
    }

    public final int u(MotionEvent motionEvent) {
        Object objPrevious;
        l2.h hVar = this.f6159w;
        l2.v vVarA = hVar.a(motionEvent, this);
        l2.x xVar = this.f6161x;
        if (vVarA == null) {
            xVar.b();
            return 0;
        }
        List list = vVarA.f295261a;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((l2.w) objPrevious).f295271e) {
                break;
            }
        }
        l2.w wVar = (l2.w) objPrevious;
        if (wVar != null) {
            this.f6134d = wVar.f295270d;
        }
        int iA = xVar.a(vVarA, this, h(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 5) {
            if (!((iA & 1) != 0)) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                hVar.f295184c.delete(pointerId);
                hVar.f295183b.delete(pointerId);
            }
        }
        return iA;
    }

    public final void v(MotionEvent motionEvent, int i16, long j16, boolean z16) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i16 != 9 && i16 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i17 = 0; i17 < pointerCount; i17++) {
            pointerPropertiesArr[i17] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i18 = 0; i18 < pointerCount; i18++) {
            pointerCoordsArr[i18] = new MotionEvent.PointerCoords();
        }
        int i19 = 0;
        while (i19 < pointerCount) {
            int i26 = ((actionIndex < 0 || i19 < actionIndex) ? 0 : 1) + i19;
            motionEvent.getPointerProperties(i26, pointerPropertiesArr[i19]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i19];
            motionEvent.getPointerCoords(i26, pointerCoords);
            long j17 = j(z1.f.a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = z1.e.c(j17);
            pointerCoords.y = z1.e.d(j17);
            i19++;
        }
        MotionEvent event = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j16 : motionEvent.getDownTime(), j16, i16, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z16 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        kotlin.jvm.internal.o.f(event, "event");
        l2.v vVarA = this.f6159w.a(event, this);
        kotlin.jvm.internal.o.d(vVarA);
        this.f6161x.a(vVarA, this, true);
        event.recycle();
    }

    public final void w(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            w((View) parent, fArr);
            o(fArr, -view.getScrollX(), -view.getScrollY());
            o(fArr, view.getLeft(), view.getTop());
        } else {
            view.getLocationInWindow(this.M);
            o(fArr, -view.getScrollX(), -view.getScrollY());
            o(fArr, r0[0], r0[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        float[] fArr2 = this.Q;
        a2.f.a(fArr2, matrix);
        l0.a(fArr, fArr2);
    }

    public final void x() {
        int[] iArr = this.M;
        getLocationOnScreen(iArr);
        long j16 = this.L;
        int i16 = i3.m.f266506c;
        boolean z16 = false;
        if (((int) (j16 >> 32)) != iArr[0] || i3.m.b(j16) != iArr[1]) {
            this.L = i3.n.a(iArr[0], iArr[1]);
            z16 = true;
        }
        this.f6133J.b(z16);
    }

    @Override // q2.r1
    public k getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // q2.r1
    public l getClipboardManager() {
        return this.clipboardManager;
    }
}
