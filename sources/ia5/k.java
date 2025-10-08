package ia5;

import com.tencent.mm.wepicker.WePicker;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WePicker f269031d;

    /* renamed from: e */
    public final /* synthetic */ List f269032e;

    /* renamed from: f */
    public final /* synthetic */ int f269033f;

    public k(WePicker wePicker, List list, int i16) {
        this.f269031d = wePicker;
        this.f269032e = list;
        this.f269033f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f269032e;
        WePicker wePicker = this.f269031d;
        wePicker.setAdapter(new h(list, wePicker.getShowSize(), wePicker.getTextColor(), wePicker.getTextSideColor(), wePicker.getTextSelectMedium(), wePicker.getTextSize(), wePicker.Z1, new j(wePicker, this.f269032e)));
        int i16 = this.f269033f;
        if (i16 < 0) {
            i16 = 0;
        }
        WePicker wePicker2 = this.f269031d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(wePicker2, arrayList.toArray(), "com/tencent/mm/wepicker/WePicker$setData$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        wePicker2.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(wePicker2, "com/tencent/mm/wepicker/WePicker$setData$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        l lVar = wePicker.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
    }
}
