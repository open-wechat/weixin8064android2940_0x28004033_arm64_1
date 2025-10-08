package com.tencent.mm.plugin.ringtone.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f149055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f149056e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ArrayList arrayList, View view) {
        super(2);
        this.f149055d = arrayList;
        this.f149056e = view;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        int iIntValue = ((Number) obj).intValue();
        vl3.g item = (vl3.g) obj2;
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("onClick position:");
        sb6.append(iIntValue);
        sb6.append(", checked:");
        sb6.append(item.f384329h);
        sb6.append(", total:");
        ArrayList arrayList = this.f149055d;
        sb6.append(arrayList.size());
        sb6.append(", total checked:");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((vl3.g) obj3).f384329h) {
                arrayList2.add(obj3);
            }
        }
        sb6.append(arrayList2.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneAddTingUIC", sb6.toString(), null);
        if (arrayList.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((vl3.g) it.next()).f384329h) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        View view = this.f149056e;
        if (z16) {
            view.setEnabled(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneAddTingUIC", "set add tv disable", null);
        } else {
            view.setEnabled(true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneAddTingUIC", "set add tv enable", null);
        }
        return oh5.f0.f319900a;
    }
}
