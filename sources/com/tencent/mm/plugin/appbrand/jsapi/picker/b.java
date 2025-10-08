package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandDatePickerV2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f77828d;

    public b(e eVar) {
        this.f77828d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        e eVar = this.f77828d;
        AppBrandDatePickerV2 appBrandDatePickerV2 = (AppBrandDatePickerV2) eVar.c(AppBrandDatePickerV2.class);
        if (appBrandDatePickerV2 == null) {
            eVar.d("fail cant init view", null);
            return;
        }
        ke1.b bVar = eVar.f288792d;
        bVar.setOnResultListener(new c(eVar));
        if (eVar.f77837n != null) {
            appBrandDatePickerV2.f86528g = new Date(eVar.f77837n.longValue());
        }
        if (eVar.f77838o != null) {
            appBrandDatePickerV2.f86529h = new Date(eVar.f77838o.longValue());
        }
        int i16 = eVar.f77839p;
        int i17 = eVar.f77840q;
        int i18 = eVar.f77841r;
        boolean z16 = eVar.f77836m.ordinal() >= d.f77830e.ordinal();
        boolean z17 = eVar.f77836m.ordinal() >= d.f77831f.ordinal();
        boolean z18 = eVar.f77836m.ordinal() >= d.f77832g.ordinal();
        appBrandDatePickerV2.f86533o = z18;
        appBrandDatePickerV2.f86534p = z17;
        Calendar calendar = Calendar.getInstance();
        calendar.set(i16, i17 - 1, i18);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(appBrandDatePickerV2.f86528g);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(appBrandDatePickerV2.f86529h);
        ke1.e eVar2 = new ke1.e(appBrandDatePickerV2);
        Context context = appBrandDatePickerV2.f86527f;
        uy0.b bVar2 = new uy0.b(context, eVar2);
        ke1.d dVar = new ke1.d(appBrandDatePickerV2);
        vy0.a aVar = bVar2.f376849a;
        aVar.f387156c = dVar;
        aVar.f387159f = false;
        aVar.f387160g = new boolean[]{z16, z17, z18, false, false, false};
        aVar.f387161h = calendar;
        bVar2.b(calendar2, calendar3);
        bVar2.f376849a.f387168o = context.getResources().getDimensionPixelSize(R.dimen.a7c);
        xy0.g gVar = appBrandDatePickerV2.f86526e;
        bVar2.a(gVar);
        gVar.g(context.getResources().getDimensionPixelSize(R.dimen.f36949pc));
        context.getResources().getDimensionPixelSize(R.dimen.a7c);
        gVar.f428318p.getClass();
        Object obj = u3.j.f369215a;
        gVar.f428318p.f(u3.f.a(context, R.color.BW_0_Alpha_0_1));
        gVar.h(0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn), 0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
        Iterator it = ((ArrayList) gVar.e()).iterator();
        while (it.hasNext()) {
            WheelView wheelView = (WheelView) it.next();
            wheelView.e(u3.f.a(context, R.color.BW_0_Alpha_0_9));
            wheelView.f68199d = context.getResources().getDimensionPixelSize(R.dimen.f36506cn);
            wheelView.invalidate();
            wheelView.setBackgroundColor(u3.f.a(context, R.color.f35335f));
        }
        ArrayList arrayList = (ArrayList) gVar.e();
        if (arrayList.size() == 1) {
            ((WheelView) arrayList.get(0)).setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn), 0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
        } else if (arrayList.size() == 2) {
            ((WheelView) arrayList.get(0)).setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn), context.getResources().getDimensionPixelSize(R.dimen.f36506cn), context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
            ((WheelView) arrayList.get(1)).setPadding(context.getResources().getDimensionPixelSize(R.dimen.f36506cn), context.getResources().getDimensionPixelSize(R.dimen.f36506cn), 0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
        } else if (arrayList.size() == 3) {
            ((WheelView) arrayList.get(0)).setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn), context.getResources().getDimensionPixelSize(R.dimen.f36462bl), context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
            ((WheelView) arrayList.get(1)).setPadding(context.getResources().getDimensionPixelSize(R.dimen.f36462bl), context.getResources().getDimensionPixelSize(R.dimen.f36506cn), context.getResources().getDimensionPixelSize(R.dimen.f36462bl), context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
            ((WheelView) arrayList.get(2)).setPadding(context.getResources().getDimensionPixelSize(R.dimen.f36462bl), context.getResources().getDimensionPixelSize(R.dimen.f36506cn), 0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
        }
        bVar.setHeader(eVar.f77860h);
        bVar.i();
    }
}
