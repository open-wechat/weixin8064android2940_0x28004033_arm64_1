package ia5;

import com.tencent.mm.wepicker.WePicker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f269026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WePicker f269027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f269028f;

    public i(int i16, WePicker wePicker, List list) {
        this.f269026d = i16;
        this.f269027e = wePicker;
        this.f269028f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f269026d;
        if (i16 >= 0 && i16 <= this.f269027e.getCurrentIndex()) {
            WePicker wePicker = this.f269027e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(wePicker, arrayList.toArray(), "com/tencent/mm/wepicker/WePicker$setData$1$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            wePicker.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wePicker, "com/tencent/mm/wepicker/WePicker$setData$1$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            return;
        }
        if (i16 < this.f269028f.size()) {
            WePicker wePicker2 = this.f269027e;
            int showSize = (i16 + wePicker2.getShowSize()) - 1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(showSize));
            Collections.reverse(arrayList2);
            ie0.a.d(wePicker2, arrayList2.toArray(), "com/tencent/mm/wepicker/WePicker$setData$1$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            wePicker2.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(wePicker2, "com/tencent/mm/wepicker/WePicker$setData$1$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
