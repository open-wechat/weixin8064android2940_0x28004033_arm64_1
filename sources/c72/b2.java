package c72;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import md2.k4;
import wq4.qe0;

/* loaded from: classes13.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final x f19999a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20000b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f20001c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f20002d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f20003e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f20004f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f20005g;

    /* renamed from: h, reason: collision with root package name */
    public float f20006h;

    /* renamed from: i, reason: collision with root package name */
    public View f20007i;

    /* renamed from: j, reason: collision with root package name */
    public View f20008j;

    /* renamed from: k, reason: collision with root package name */
    public View f20009k;

    /* renamed from: l, reason: collision with root package name */
    public View f20010l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f20011m;

    /* renamed from: n, reason: collision with root package name */
    public View f20012n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f20013o;

    /* renamed from: p, reason: collision with root package name */
    public int f20014p;

    /* renamed from: q, reason: collision with root package name */
    public int f20015q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f20016r;

    public b2(x controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f19999a = controller;
        this.f20000b = controller.f20174m + "_TextOption";
        this.f20001c = oh5.h.a(q1.f20140d);
        this.f20002d = oh5.h.a(r1.f20152d);
        this.f20003e = oh5.h.a(s1.f20158d);
        this.f20004f = oh5.h.a(t1.f20163d);
        this.f20013o = oh5.h.a(new v1(this));
    }

    public static final void a(b2 b2Var, String str) {
        View view = b2Var.f20008j;
        if (view != null) {
            int left = view.getLeft() + (view.getWidth() / 2);
            int top = view.getTop() + (view.getHeight() / 2);
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(" updateStickerPos editerContainer left:");
            sb6.append(view.getLeft());
            sb6.append(", leftMargin:");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            sb6.append(marginLayoutParams != null ? Integer.valueOf(marginLayoutParams.leftMargin) : null);
            sb6.append(",top:");
            sb6.append(view.getTop());
            sb6.append(", topMargin:");
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            sb6.append(marginLayoutParams2 != null ? Integer.valueOf(marginLayoutParams2.topMargin) : null);
            sb6.append(",width:");
            sb6.append(view.getWidth());
            sb6.append(",height:");
            sb6.append(view.getHeight());
            sb6.append(",centerX:");
            sb6.append(left);
            sb6.append(",centerY:");
            sb6.append(top);
            sb6.append(",location:");
            sb6.append(iArr[0]);
            sb6.append('*');
            sb6.append(iArr[1]);
            sb6.append(';');
            com.tencent.mm.sdk.platformtools.m2.j(b2Var.f20000b, sb6.toString(), null);
            x xVar = b2Var.f19999a;
            float f16 = left;
            float f17 = top;
            e80.a1 a1Var = xVar.T3().f20065c;
            qe0 qe0VarI = a1Var != null ? ((StickerEditorContainer) a1Var).i(1, f16, f17) : null;
            xVar.i4(str + "_updateStickerPos", qe0VarI);
            ((h62.g) xVar.business(h62.g.class)).M3(qe0VarI);
        }
    }

    public final int b() {
        return ((Number) ((oh5.n) this.f20004f).getValue()).intValue();
    }

    public final int c() {
        return ((Number) ((oh5.n) this.f20001c).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.lang.String r19, android.graphics.Bitmap r20, float r21) {
        /*
            Method dump skipped, instructions count: 963
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.b2.d(java.lang.String, android.graphics.Bitmap, float):void");
    }

    public final void e(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        h62.g gVar = (h62.g) this.f19999a.business(h62.g.class);
        Bitmap bitmap = this.f20005g;
        float f16 = this.f20006h;
        gVar.getClass();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(source);
        sb6.append(" saveTextBitmap from ");
        Bitmap bitmap2 = gVar.f259261h;
        sb6.append(bitmap2 != null ? bitmap2.hashCode() : 0);
        sb6.append(" to ");
        sb6.append(bitmap != null ? bitmap.hashCode() : 0);
        sb6.append(",tmpTextEditorBitmapScale:");
        sb6.append(f16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorStickerSlice", sb6.toString(), null);
        gVar.f259261h = bitmap;
        gVar.f259262i = f16;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00df A[PHI: r2
  0x00df: PHI (r2v5 java.lang.Integer) = (r2v4 java.lang.Integer), (r2v11 java.lang.Integer) binds: [B:51:0x00cc, B:57:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.b2.f(java.lang.String, boolean):void");
    }

    public final Object g(String str, Continuation continuation) {
        Bitmap bitmapCopy;
        oh5.f0 f0Var;
        ViewTreeObserver viewTreeObserver;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        com.tencent.mm.sdk.platformtools.m2.j(this.f20000b, str + " show,editorRoot:" + this.f20007i, null);
        us4.n nVar = new us4.n(rVar);
        if (this.f20007i == null) {
            x xVar = this.f19999a;
            h62.g gVar = (h62.g) xVar.business(h62.g.class);
            Bitmap bitmap = gVar.f259261h;
            if (bitmap != null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Boolean.TRUE);
                arrayList.add(config);
                Collections.reverse(arrayList);
                ie0.a.d(bitmap, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/business/LiveAnchorStickerSlice", "cloneLastTextEditBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                bitmapCopy = bitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
                ie0.a.e(bitmap, bitmapCopy, "com/tencent/mm/plugin/finder/live/business/LiveAnchorStickerSlice", "cloneLastTextEditBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            } else {
                bitmapCopy = null;
            }
            StringBuilder sb6 = new StringBuilder("textEditorBitmap:");
            Bitmap bitmap2 = gVar.f259261h;
            sb6.append(bitmap2 != null ? bitmap2.hashCode() : 0);
            sb6.append(",cloneBitmap:");
            sb6.append(bitmapCopy != null ? bitmapCopy.hashCode() : 0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorStickerSlice", sb6.toString(), null);
            this.f20005g = bitmapCopy;
            this.f20006h = ((h62.g) xVar.business(h62.g.class)).f259262i;
            View view = this.f20007i;
            if (view != null) {
                k4.f304092a.Q2(view);
            }
            View viewInflate = LayoutInflater.from(xVar.B3()).inflate(R.layout.def, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R.id.cg7);
            this.f20008j = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(new x1(this));
            }
            View view2 = this.f20008j;
            oh5.g gVar2 = this.f20013o;
            if (view2 != null) {
                view2.setOnClickListener((View.OnClickListener) ((oh5.n) gVar2).getValue());
            }
            View viewFindViewById2 = viewInflate.findViewById(R.id.q3w);
            this.f20009k = viewFindViewById2;
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new y1(this));
            }
            View viewFindViewById3 = viewInflate.findViewById(R.id.q4o);
            this.f20010l = viewFindViewById3;
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener((View.OnClickListener) ((oh5.n) gVar2).getValue());
            }
            this.f20011m = (ImageView) viewInflate.findViewById(R.id.q4k);
            this.f20012n = viewInflate.findViewById(R.id.q4n);
            this.f20007i = viewInflate;
            xVar.S3();
            ViewGroup viewGroup = xVar.f20184w;
            if (viewGroup != null) {
                viewGroup.addView(this.f20007i, 0, new ViewGroup.LayoutParams(xVar.f20182u.f20154b.getWidth(), xVar.f20182u.f20154b.getHeight()));
            }
            View view3 = this.f20007i;
            ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = xVar.f20182u.f20153a.y;
            }
            View view4 = this.f20007i;
            if (view4 == null || (viewTreeObserver = view4.getViewTreeObserver()) == null) {
                f0Var = null;
            } else {
                viewTreeObserver.addOnGlobalLayoutListener(new a2(this, nVar));
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                nVar.a(Boolean.FALSE);
            }
        } else {
            nVar.a(Boolean.TRUE);
            View view5 = this.f20007i;
            if (view5 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget", "show", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget", "show", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final Rect h(String str, Size size, Rect rect, Rect rect2) {
        int width = rect.left;
        int width2 = rect.right;
        int height = rect.top;
        int height2 = rect.bottom;
        int i16 = rect2.left;
        String str2 = this.f20000b;
        if (width < i16) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tryFixViewRect left:" + width + ",safeRect.left:" + rect2.left + ", out of left safe rect\uff0cmove x direction " + (rect2.left - width) + ",left change to:" + rect2.left + ",right:" + (rect2.left + size.getWidth()), null);
            width = rect2.left;
            width2 = size.getWidth() + width;
        }
        if (width2 > rect2.right) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tryFixViewRect left:" + width2 + ",safeRect.right:" + rect2.right + ",out of right safe rect\uff0cmove x direction -" + (rect2.right - width2) + ",left change to:" + (rect2.right - size.getWidth()) + ",right:" + rect2.right, null);
            width2 = rect2.right;
            width = width2 - size.getWidth();
        }
        if (height < rect2.top) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tryFixViewRect top:" + height + ",safeRect.top:" + rect2.top + ",out of top safe rect\uff0cmove y direction " + (rect2.top - height) + ",top change to:" + rect2.top + ",bottom:" + (rect2.top + size.getHeight()), null);
            height = rect2.top;
            height2 = size.getHeight() + height;
        }
        if (height2 > rect2.bottom) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tryFixViewRect bottom:" + height2 + ",safeRect.bottom:" + rect2.bottom + ",out of bottom safe rect\uff0cmove y direction -" + (height2 - rect2.bottom) + ",top change to:" + (rect2.bottom - size.getHeight()) + ",bottom:" + rect2.bottom, null);
            height2 = rect2.bottom;
            height = height2 - size.getHeight();
        }
        Rect rect3 = new Rect(width, height, width2, height2);
        com.tencent.mm.sdk.platformtools.m2.j(str2, str + " tryFixViewRect viewSize:" + size + " ,safeRect " + rect2 + ",final rect:" + rect3, null);
        return rect3;
    }
}
