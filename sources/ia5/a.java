package ia5;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.wepicker.RemindTimePicker;
import com.tencent.mm.wepicker.WePicker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f269007d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f269008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RemindTimePicker f269009f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WePicker f269010g;

    public a(int i16, RemindTimePicker remindTimePicker, WePicker wePicker) {
        this.f269008e = i16;
        this.f269009f = remindTimePicker;
        this.f269010g = wePicker;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/wepicker/RemindTimePicker$1$picker$1$1"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r2 = "onScrollStateChanged"
            java.lang.String r3 = "(Landroidx/recyclerview/widget/RecyclerView;I)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.o.g(r7, r0)
            if (r8 != 0) goto Lb8
            androidx.recyclerview.widget.RecyclerView$LayoutManager r7 = r7.getLayoutManager()
            java.lang.String r8 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.o.e(r7, r8)
            androidx.recyclerview.widget.LinearLayoutManager r7 = (androidx.recyclerview.widget.LinearLayoutManager) r7
            int r7 = r7.t()
            r8 = 2
            r0 = 1
            r1 = 0
            com.tencent.mm.wepicker.RemindTimePicker r2 = r6.f269009f
            int r3 = r6.f269008e
            if (r3 == 0) goto L89
            if (r3 == r0) goto L45
            goto Lb6
        L45:
            java.util.List r3 = r2.f200929q
            java.lang.Object r3 = r3.get(r1)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 != 0) goto Lb6
            if (r7 == 0) goto L79
            int r3 = r6.f269007d
            if (r3 <= 0) goto L79
            java.util.ArrayList r3 = r2.f200928p
            java.lang.Object r3 = r3.get(r8)
            com.tencent.mm.wepicker.WePicker r3 = (com.tencent.mm.wepicker.WePicker) r3
            androidx.recyclerview.widget.c2 r3 = r3.getAdapter()
            if (r3 == 0) goto L76
            int r3 = r3.getItemCount()
            com.tencent.mm.wepicker.WePicker r4 = r6.f269010g
            int r4 = r4.getShowSize()
            int r4 = r4 + 59
            if (r3 != r4) goto L76
            goto L77
        L76:
            r0 = r1
        L77:
            if (r0 != 0) goto Lb6
        L79:
            java.util.ArrayList r0 = r2.f200928p
            java.lang.Object r8 = r0.get(r8)
            com.tencent.mm.wepicker.WePicker r8 = (com.tencent.mm.wepicker.WePicker) r8
            java.util.List r0 = r2.c()
            r8.f1(r0, r1)
            goto Lb6
        L89:
            if (r7 == 0) goto L8f
            int r3 = r6.f269007d
            if (r3 > 0) goto Lb6
        L8f:
            java.util.ArrayList r3 = r2.f200928p
            java.lang.Object r3 = r3.get(r0)
            com.tencent.mm.wepicker.WePicker r3 = (com.tencent.mm.wepicker.WePicker) r3
            java.util.List r4 = r2.b()
            r3.f1(r4, r1)
            java.util.List r3 = r2.f200929q
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r3.set(r0, r4)
            java.util.ArrayList r0 = r2.f200928p
            java.lang.Object r8 = r0.get(r8)
            com.tencent.mm.wepicker.WePicker r8 = (com.tencent.mm.wepicker.WePicker) r8
            java.util.List r0 = r2.c()
            r8.f1(r0, r1)
        Lb6:
            r6.f269007d = r7
        Lb8:
            java.lang.String r7 = "onScrollStateChanged"
            java.lang.String r8 = "(Landroidx/recyclerview/widget/RecyclerView;I)V"
            java.lang.String r0 = "com/tencent/mm/wepicker/RemindTimePicker$1$picker$1$1"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            ie0.a.h(r6, r0, r1, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ia5.a.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wepicker/RemindTimePicker$1$picker$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        Object tag = recyclerView.getTag();
        o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        RemindTimePicker remindTimePicker = this.f269009f;
        int currentIndex = ((WePicker) remindTimePicker.f200928p.get(iIntValue)).getCurrentIndex();
        List list = remindTimePicker.f200929q;
        if (currentIndex != ((Number) list.get(iIntValue)).intValue()) {
            list.set(iIntValue, Integer.valueOf(((WePicker) remindTimePicker.f200928p.get(iIntValue)).getCurrentIndex()));
            int i18 = Build.VERSION.SDK_INT;
            Vibrator vibrator = remindTimePicker.f200937y;
            if (i18 >= 26) {
                VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(10L, 255);
                if (vibrator != null) {
                    vibrator.vibrate(vibrationEffectCreateOneShot);
                }
            } else if (vibrator != null) {
                vibrator.vibrate(10L);
            }
        }
        remindTimePicker.getListener();
        ie0.a.h(this, "com/tencent/mm/wepicker/RemindTimePicker$1$picker$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
