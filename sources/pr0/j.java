package pr0;

import android.content.Context;
import com.tencent.mm.mj_publisher.finder.widgets.picker.MJCustomTimePicker;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final wy0.f f330167a;

    /* renamed from: b, reason: collision with root package name */
    public final d f330168b;

    /* renamed from: c, reason: collision with root package name */
    public Date f330169c;

    public j(Context context, Calendar initDate, Calendar startDate, Calendar endDate, wy0.f listener) {
        o.g(context, "context");
        o.g(initDate, "initDate");
        o.g(startDate, "startDate");
        o.g(endDate, "endDate");
        o.g(listener, "listener");
        this.f330167a = listener;
        d dVar = new d(context);
        this.f330168b = dVar;
        int i16 = initDate.get(11);
        i16 = i16 < 0 ? 0 : i16;
        i16 = i16 > 23 ? 23 : i16;
        int i17 = initDate.get(12);
        i17 = i17 < 0 ? 0 : i17;
        i17 = i17 > 59 ? 59 : i17;
        MJCustomTimePicker mJCustomTimePicker = dVar.f330159f;
        if (mJCustomTimePicker != null) {
            mJCustomTimePicker.f65614n = i16;
            mJCustomTimePicker.f65615o = i17;
        }
        int i18 = startDate.get(11);
        i18 = i18 < 0 ? 0 : i18;
        i18 = i18 > 23 ? 23 : i18;
        int i19 = startDate.get(12);
        i19 = i19 < 0 ? 0 : i19;
        i19 = i19 > 59 ? 59 : i19;
        MJCustomTimePicker mJCustomTimePicker2 = dVar.f330159f;
        if (mJCustomTimePicker2 != null) {
            mJCustomTimePicker2.f65610g = i18;
            mJCustomTimePicker2.f65611h = i19;
        }
        int i26 = endDate.get(11);
        i26 = i26 < 0 ? 0 : i26;
        int i27 = i26 <= 23 ? i26 : 23;
        int i28 = endDate.get(12);
        int i29 = i28 >= 0 ? i28 : 0;
        int i36 = i29 <= 59 ? i29 : 59;
        MJCustomTimePicker mJCustomTimePicker3 = dVar.f330159f;
        if (mJCustomTimePicker3 != null) {
            mJCustomTimePicker3.f65612i = i27;
            mJCustomTimePicker3.f65613m = i36;
        }
        h hVar = new h(this);
        if (mJCustomTimePicker3 != null) {
            mJCustomTimePicker3.setTimeSelectChangeListener(hVar);
        }
        i iVar = new i(this);
        MJCustomTimePicker mJCustomTimePicker4 = dVar.f330159f;
        if (mJCustomTimePicker4 != null) {
            mJCustomTimePicker4.setOnTimeSelectListener(iVar);
        }
    }
}
