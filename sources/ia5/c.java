package ia5;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.wepicker.RemindTimePickerRemake;
import com.tencent.mm.wepicker.WePicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f269011d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f269012e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RemindTimePickerRemake f269013f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WePicker f269014g;

    public c(int i16, RemindTimePickerRemake remindTimePickerRemake, WePicker wePicker) {
        this.f269012e = i16;
        this.f269013f = remindTimePickerRemake;
        this.f269014g = wePicker;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r7, int r8) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ia5.c.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wepicker/RemindTimePickerRemake$1$picker$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        Object tag = recyclerView.getTag();
        o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        RemindTimePickerRemake remindTimePickerRemake = this.f269013f;
        int currentIndex = ((WePicker) remindTimePickerRemake.f200947p.get(iIntValue)).getCurrentIndex();
        List list = remindTimePickerRemake.f200948q;
        if (currentIndex != ((Number) list.get(iIntValue)).intValue()) {
            list.set(iIntValue, Integer.valueOf(((WePicker) remindTimePickerRemake.f200947p.get(iIntValue)).getCurrentIndex()));
            int i18 = Build.VERSION.SDK_INT;
            Vibrator vibrator = remindTimePickerRemake.f200956y;
            if (i18 >= 26) {
                VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(10L, 255);
                if (vibrator != null) {
                    vibrator.vibrate(vibrationEffectCreateOneShot);
                }
            } else if (vibrator != null) {
                vibrator.vibrate(10L);
            }
        }
        if (remindTimePickerRemake.getListener() != null) {
            Calendar time = remindTimePickerRemake.getSelectCalendar();
            o.g(time, "time");
        }
        ie0.a.h(this, "com/tencent/mm/wepicker/RemindTimePickerRemake$1$picker$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
