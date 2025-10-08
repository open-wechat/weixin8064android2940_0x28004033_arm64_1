package rg2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.FrameworkCircleAnimView;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import x52.nl;

/* loaded from: classes3.dex */
public final class i2 extends UIComponent {

    /* renamed from: d */
    public final HashSet f345713d;

    /* renamed from: e */
    public final oh5.g f345714e;

    /* renamed from: f */
    public final oh5.g f345715f;

    /* renamed from: g */
    public final oh5.g f345716g;

    /* renamed from: h */
    public final oh5.g f345717h;

    /* renamed from: i */
    public final oh5.g f345718i;

    /* renamed from: m */
    public kotlinx.coroutines.q2 f345719m;

    /* renamed from: n */
    public boolean f345720n;

    /* renamed from: o */
    public final ArrayList f345721o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f345713d = new HashSet();
        this.f345714e = oh5.h.a(f2.f345699d);
        this.f345715f = oh5.h.a(g2.f345704d);
        this.f345716g = oh5.h.a(h2.f345708d);
        this.f345717h = oh5.h.a(c2.f345682d);
        this.f345718i = oh5.h.a(new b2(this));
        this.f345721o = new ArrayList();
    }

    public final void B3() {
        Intent intent = getIntent();
        dc5.j[] jVarArr = dc5.j.f210113d;
        int intExtra = intent.getIntExtra("nearby_live_enter_source_params_key", 4);
        if (intExtra != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveSquareFrameworkLoadingUIC", "checkShowFrameworkAnim: only enter from find more page can show anim, enterSource=" + intExtra, null);
            return;
        }
        if (!((Boolean) ((oh5.n) this.f345714e).getValue()).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveSquareFrameworkLoadingUIC", "checkShowFrameworkAnim: switch is off", null);
            return;
        }
        if (getActivity().isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.e("LiveSquareFrameworkLoadingUIC", "checkShowFrameworkAnim: activity is finish", null);
            return;
        }
        if (C3().getParent() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveSquareFrameworkLoadingUIC", "checkShowFrameworkAnim: anim view has added", null);
            return;
        }
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.W4).getValue()).p()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("LiveSquareFrameworkLoadingUIC", "checkShowFrameworkAnim: start, delayMs=" + iIntValue, null);
        kotlinx.coroutines.q2 q2Var = this.f345719m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f345719m = kotlinx.coroutines.l.d(getMainScope(), null, null, new e2(iIntValue, this, null), 3, null);
    }

    public final FrameworkCircleAnimView C3() {
        return (FrameworkCircleAnimView) ((oh5.n) this.f345718i).getValue();
    }

    public final Bitmap D3(int i16, int i17) {
        Object next;
        ArrayList arrayList = this.f345721o;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Bitmap bitmap = (Bitmap) next;
            if (bitmap.getWidth() == i16 && bitmap.getHeight() == i17) {
                break;
            }
        }
        Bitmap bitmap2 = (Bitmap) next;
        if (bitmap2 != null) {
            return bitmap2;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        arrayList2.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveSquareFrameworkLoadingUIC", "getBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveSquareFrameworkLoadingUIC", "getBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        arrayList.add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public final int[] E3() {
        return (int[]) ((oh5.n) this.f345715f).getValue();
    }

    public final void F3() {
        if (!this.f345720n || C3().getParent() == null) {
            return;
        }
        C3().invalidate();
    }

    public final void G3(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("LiveSquareFrameworkLoadingUIC", "stopFrameworkAnim: source=" + source + ", isStartAnim=" + this.f345720n, null);
        kotlinx.coroutines.q2 q2Var = this.f345719m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f345719m = null;
        ViewParent parent = C3().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(C3());
        }
        C3().f115190r = false;
        this.f345720n = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        StringBuilder sb6 = new StringBuilder("onDestroy: bitmapPoolSize=");
        ArrayList arrayList = this.f345721o;
        sb6.append(arrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("LiveSquareFrameworkLoadingUIC", sb6.toString(), null);
        arrayList.clear();
        G3("onDestroy");
    }
}
