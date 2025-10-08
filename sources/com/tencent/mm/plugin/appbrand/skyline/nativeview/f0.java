package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import android.view.MotionEvent;
import gl.d4;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0004\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Landroid/os/Bundle;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class f0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {
    static {
        new f0();
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        ga1.g gVarB;
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt(d4.COL_ID);
        SkylineNativeViewManager$InnerMotionEvent skylineNativeViewManager$InnerMotionEvent = (SkylineNativeViewManager$InnerMotionEvent) bundle.getParcelable("motion_event");
        Objects.toString(skylineNativeViewManager$InnerMotionEvent);
        if (skylineNativeViewManager$InnerMotionEvent == null || (gVarB = k0.f83707a.b(i16)) == null) {
            return;
        }
        List list = skylineNativeViewManager$InnerMotionEvent.f83689g;
        int size = list.size();
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[size];
        for (int i17 = 0; i17 < size; i17++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Number) list.get(i17)).intValue();
            pointerProperties.toolType = 1;
            pointerPropertiesArr[i17] = pointerProperties;
        }
        List list2 = skylineNativeViewManager$InnerMotionEvent.f83690h;
        int size2 = list2.size();
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[size2];
        for (int i18 = 0; i18 < size2; i18++) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.x = ((Number) list2.get(i18)).floatValue();
            pointerCoords.y = ((Number) skylineNativeViewManager$InnerMotionEvent.f83691i.get(i18)).floatValue();
            pointerCoordsArr[i18] = pointerCoords;
        }
        long j16 = skylineNativeViewManager$InnerMotionEvent.f83688f;
        MotionEvent motionEventObtain = MotionEvent.obtain(j16, j16, skylineNativeViewManager$InnerMotionEvent.f83686d, list.size(), pointerPropertiesArr, pointerCoordsArr, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
        kotlin.jvm.internal.o.f(motionEventObtain, "obtain(...)");
        gVarB.onTouchEvent(motionEventObtain);
    }
}
