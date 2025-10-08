package tb4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class d2 extends ki3.a implements b0 {
    public final oh5.g A;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f363064f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f363065g;

    /* renamed from: h, reason: collision with root package name */
    public final r4 f363066h;

    /* renamed from: i, reason: collision with root package name */
    public final View f363067i;

    /* renamed from: m, reason: collision with root package name */
    public final View f363068m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f363069n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f363070o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f363071p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.plugin.vlog.model.h1 f363072q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f363073r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f363074s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f363075t;

    /* renamed from: u, reason: collision with root package name */
    public final int f363076u;

    /* renamed from: v, reason: collision with root package name */
    public final int f363077v;

    /* renamed from: w, reason: collision with root package name */
    public l65.k f363078w;

    /* renamed from: x, reason: collision with root package name */
    public String f363079x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f363080y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f363081z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(ViewGroup layout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363064f = layout;
        Context context = layout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f363065g = context;
        this.f363066h = r4.H("MultiEditPostPreviewPlugin");
        View viewFindViewById = layout.findViewById(R.id.gws);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f363067i = viewFindViewById;
        View viewFindViewById2 = layout.findViewById(R.id.gwk);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f363068m = viewFindViewById2;
        this.f363069n = oh5.h.a(new w1(this));
        this.f363070o = oh5.h.a(new y1(this));
        this.f363073r = oh5.h.a(new v1(this));
        this.f363074s = oh5.h.a(new a2(this));
        this.f363075t = oh5.h.a(new z1(this));
        this.f363076u = is4.a.h(context, R.dimen.f36474bu);
        this.f363077v = is4.a.h(context, R.dimen.f36497cf);
        this.A = oh5.h.a(new c2(this));
        viewFindViewById.setOnClickListener(new t1(this));
        viewFindViewById2.setOnClickListener(new u1(this));
    }

    public static final View z(d2 d2Var) {
        Object value = ((oh5.n) d2Var.f363073r).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void A(boolean z16) {
        this.f363071p = z16;
        oh5.g gVar = this.f363070o;
        oh5.g gVar2 = this.f363069n;
        Context context = this.f363065g;
        if (z16) {
            View view = this.f363068m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f363067i;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((Button) ((oh5.n) gVar).getValue()).setText(context.getString(R.string.f46478x1));
        } else {
            View view4 = this.f363068m;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f363067i;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "changePreviewMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((Button) ((oh5.n) gVar).getValue()).setText(context.getString(R.string.f46473ww));
        }
        ui3.y yVar = ui3.y.f373258x1;
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_1_INT", this.f363071p ? 2 : 1);
        this.f289929d.l(yVar, bundle);
    }

    public final void B(boolean z16) {
        this.f363080y = z16;
        if (z16) {
            View view = this.f363067i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "enablePreview", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "enablePreview", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f363067i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "enablePreview", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "enablePreview", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void C() {
        Bitmap bitmapA;
        String str = this.f363079x;
        int i16 = this.f363077v;
        int i17 = this.f363076u;
        if (str != null && (bitmapA = st2.k.a(w6.i(str, false), Math.max(i17, i16))) != null) {
            try {
                int attributeInt = new ExifInterface(w6.F(str)).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                Matrix matrix = new Matrix();
                matrix.postRotate(attributeInt != 3 ? attributeInt != 6 ? attributeInt != 8 ? 0.0f : 270.0f : 90.0f : 180.0f);
                int width = bitmapA.getWidth();
                int height = bitmapA.getHeight();
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(Boolean.TRUE);
                aVar.c(matrix);
                aVar.c(Integer.valueOf(height));
                aVar.c(Integer.valueOf(width));
                aVar.c(0);
                aVar.c(0);
                aVar.c(bitmapA);
                Object obj = new Object();
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "ensureThumb", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin", "ensureThumb", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                ((ImageView) ((oh5.n) this.f363074s).getValue()).setImageBitmap(bitmapCreateBitmap);
                ((ImageView) ((oh5.n) this.f363075t).getValue()).setImageBitmap(bitmapCreateBitmap);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiEditPostPreviewPlugin", "cannot decode thumbnail from " + this.f363079x + ", " + e16.getLocalizedMessage(), null);
            }
        }
        com.tencent.mm.plugin.vlog.model.h1 h1Var = this.f363072q;
        if (h1Var != null) {
            l65.k kVar = this.f363078w;
            if (kVar != null) {
                ((l65.h) kVar).destroy();
            }
            l65.h hVarA = l65.h.f296176h.a(((com.tencent.mm.plugin.vlog.model.i1) ph5.n0.V(h1Var.f165526c)).f165556l);
            this.f363078w = hVarA;
            hVarA.setSize(i17, i16);
            l65.k kVar2 = this.f363078w;
            if (kVar2 != null) {
                ((l65.h) kVar2).a(ph5.b0.c(0L), new x1(this));
            }
        }
    }

    public final void D() {
        r4 r4Var = this.f363066h;
        if (r4Var.getBoolean("isFirstEnter", false) || !this.f363080y) {
            return;
        }
        r4Var.putBoolean("isFirstEnter", true);
        C();
        ((o9.i) ((oh5.n) this.A).getValue()).show();
    }

    @Override // tb4.b0
    public void d(com.tencent.mm.plugin.vlog.model.h1 h1Var, long j16, boolean z16) {
        this.f363072q = h1Var;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (!this.f363071p) {
            return false;
        }
        A(false);
        return true;
    }
}
