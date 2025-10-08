package wd2;

import android.text.format.DateFormat;
import com.tencent.mm.R;
import java.util.Calendar;
import nt0.kc;

/* loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(x3 x3Var) {
        super(0);
        this.f390829d = x3Var;
    }

    @Override // di5.a
    public Object invoke() {
        x3 x3Var = this.f390829d;
        if (x3Var.a4()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(kc.c());
            calendar.set(5, calendar.get(5) + 8);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, "refreshInOneWeekTime: after one week, date=" + calendar.getTime() + ", timeInMills=" + calendar.getTimeInMillis(), null);
            x3Var.J1 = (int) (calendar.getTimeInMillis() / ((long) 1000));
            x3Var.T3().setText(x3Var.getActivity().getResources().getString(R.string.mq8, DateFormat.format(x3Var.getActivity().getResources().getString(R.string.f47982fc2), calendar.getTimeInMillis())));
        }
        x3.f4(this.f390829d, 1, 12, 0, null, null, 24, null);
        return oh5.f0.f319900a;
    }
}
