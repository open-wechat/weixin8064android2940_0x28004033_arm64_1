package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.map.lib.models.AccessibleTouchItem;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes11.dex */
public final class pu extends AccessibleTouchItem {

    /* renamed from: a, reason: collision with root package name */
    private an f32220a;

    /* renamed from: b, reason: collision with root package name */
    private tr f32221b;

    public pu(tr trVar, an anVar) {
        this.f32221b = trVar;
        this.f32220a = anVar;
    }

    private static Rect a(Rect rect) {
        if (rect == null) {
            return null;
        }
        int i16 = rect.left;
        int iO = rect.right;
        int iO2 = rect.top;
        int iO3 = rect.bottom;
        int i17 = (iO + i16) / 2;
        int i18 = (iO2 + iO3) / 2;
        int i19 = iO3 - iO2;
        if (iO - i16 < hn.o() * 40.0f) {
            float f16 = i17;
            int iO4 = (int) (f16 - (hn.o() * 20.0f));
            iO = (int) (f16 + (hn.o() * 20.0f));
            i16 = iO4;
        }
        if (i19 < hn.o() * 40.0f) {
            float f17 = i18;
            iO2 = (int) (f17 - (hn.o() * 20.0f));
            iO3 = (int) (f17 + (hn.o() * 20.0f));
        }
        return new Rect(i16, iO2, iO, iO3);
    }

    @Override // com.tencent.map.lib.models.AccessibleTouchItem
    public final Rect getBounds() {
        Rect rectJ;
        an anVar = this.f32220a;
        if (anVar == null || (rectJ = anVar.j()) == null) {
            return null;
        }
        int i16 = rectJ.left;
        int iO = rectJ.right;
        int iO2 = rectJ.top;
        int iO3 = rectJ.bottom;
        int i17 = (iO + i16) / 2;
        int i18 = (iO2 + iO3) / 2;
        int i19 = iO3 - iO2;
        if (iO - i16 < hn.o() * 40.0f) {
            float f16 = i17;
            int iO4 = (int) (f16 - (hn.o() * 20.0f));
            iO = (int) (f16 + (hn.o() * 20.0f));
            i16 = iO4;
        }
        if (i19 < hn.o() * 40.0f) {
            float f17 = i18;
            iO2 = (int) (f17 - (hn.o() * 20.0f));
            iO3 = (int) (f17 + (hn.o() * 20.0f));
        }
        return new Rect(i16, iO2, iO, iO3);
    }

    @Override // com.tencent.map.lib.models.AccessibleTouchItem
    public final String getContentDescription() {
        an anVar = this.f32220a;
        if (anVar == null) {
            return null;
        }
        return anVar.getContentDescription();
    }

    @Override // com.tencent.map.lib.models.AccessibleTouchItem
    public final void onClick() {
        tr trVar = this.f32221b;
        if (trVar != null) {
            TencentMap.OnMarkerClickListener onMarkerClickListenerU = trVar.U();
            an anVar = this.f32220a;
            if (anVar == null || onMarkerClickListenerU == null) {
                return;
            }
            onMarkerClickListenerU.onMarkerClick(anVar);
        }
    }
}
