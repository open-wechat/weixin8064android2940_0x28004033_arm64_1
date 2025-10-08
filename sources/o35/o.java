package o35;

import android.util.Range;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class o {

    /* renamed from: a */
    public final String f316403a;

    /* renamed from: b */
    public final int f316404b;

    /* renamed from: c */
    public final int f316405c;

    /* renamed from: d */
    public final q f316406d;

    /* renamed from: e */
    public final boolean f316407e;

    /* renamed from: f */
    public final q3 f316408f;

    /* renamed from: g */
    public final int[] f316409g;

    /* renamed from: h */
    public RecyclerView f316410h;

    /* renamed from: i */
    public final oh5.g f316411i;

    /* renamed from: j */
    public final h f316412j;

    /* renamed from: k */
    public final n f316413k;

    /* renamed from: l */
    public g f316414l;

    /* renamed from: m */
    public final AtomicLong f316415m;

    /* renamed from: n */
    public final AtomicLong f316416n;

    public o(String TAG, int i16, int i17, q boundCaches, boolean z16, q3 handler, int[] records) {
        kotlin.jvm.internal.o.g(TAG, "TAG");
        kotlin.jvm.internal.o.g(boundCaches, "boundCaches");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(records, "records");
        this.f316403a = TAG;
        this.f316404b = i16;
        this.f316405c = i17;
        this.f316406d = boundCaches;
        this.f316407e = z16;
        this.f316408f = handler;
        this.f316409g = records;
        this.f316411i = oh5.h.a(new l(this));
        this.f316412j = new h(this);
        this.f316413k = new n(this);
        this.f316415m = new AtomicLong(0L);
        this.f316416n = new AtomicLong(0L);
    }

    public static final void a(o oVar) {
        oVar.f316415m.set(oVar.f316416n.incrementAndGet());
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(o35.o r17, boolean r18, java.lang.String r19, long r20, int r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o35.o.b(o35.o, boolean, java.lang.String, long, int, java.lang.Object):void");
    }

    public final void c(Range range, int i16, ArrayList arrayList) {
        Integer num = (Integer) (i16 > 0 ? range.getLower() : range.getUpper());
        Integer num2 = (Integer) (i16 > 0 ? range.getUpper() : range.getLower());
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        kotlin.jvm.internal.o.d(num2);
        int iIntValue2 = num2.intValue();
        if (i16 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i16 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        int iA = xh5.b.a(iIntValue, iIntValue2, i16);
        if ((i16 <= 0 || iIntValue > iA) && (i16 >= 0 || iA > iIntValue)) {
            return;
        }
        while (true) {
            arrayList.add(Integer.valueOf(iIntValue));
            if (iIntValue == iA) {
                return;
            } else {
                iIntValue += i16;
            }
        }
    }

    public final h3 d(w2 w2Var, int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        RecyclerView recyclerView = this.f316410h;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        c2 adapter = recyclerView.getAdapter();
        if (adapter == null || i16 < 0 || this.f316406d.values().size() >= this.f316405c) {
            return null;
        }
        int itemViewType = adapter.getItemViewType(i16);
        RecyclerView recyclerView2 = this.f316410h;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        h3 h3VarB = recyclerView2.getRecycledViewPool().b(itemViewType);
        if (h3VarB == null) {
            RecyclerView recyclerView3 = this.f316410h;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            h3VarB = adapter.createViewHolder(recyclerView3, itemViewType);
        }
        kotlin.jvm.internal.o.d(h3VarB);
        ViewGroup.LayoutParams layoutParams = h3VarB.itemView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RecyclerView.LayoutParams(-2, -2);
        }
        h3VarB.itemView.setLayoutParams(layoutParams);
        oh5.g gVar = x.f316447a;
        Field declaredField = RecyclerView.LayoutParams.class.getDeclaredField("d");
        declaredField.setAccessible(true);
        declaredField.set((RecyclerView.LayoutParams) layoutParams, h3VarB);
        w2Var.b(h3VarB.itemView, i16);
        return h3VarB;
    }
}
