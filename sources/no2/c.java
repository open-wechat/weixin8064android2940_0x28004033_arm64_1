package no2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f313001d;

    public c(l lVar) {
        this.f313001d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f313001d;
        int height = lVar.f313015c.getHeight();
        int height2 = lVar.f313016d.getHeight();
        int width = lVar.f313018f.getWidth();
        int i16 = oj.h(lVar.f313014b).x;
        lVar.f313022j = width;
        lVar.f313023k = i16 - width;
        lVar.f313024l = height;
        lVar.f313025m = height2;
        m2.j(lVar.f313013a, "totalDistance:" + lVar.f313022j + ", targetBodyWidth:" + lVar.f313023k + ", targetBodyMarginTop:" + lVar.f313024l + " targetBodyMarginBottom:" + lVar.f313025m, null);
    }
}
