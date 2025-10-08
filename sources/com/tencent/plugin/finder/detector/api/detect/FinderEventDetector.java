package com.tencent.plugin.finder.detector.api.detect;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;
import sb5.d;
import sb5.f;
import sb5.k;
import sb5.m;
import ub5.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/plugin/finder/detector/api/detect/FinderEventDetector;", "Lsb5/m;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/plugin/finder/detector/api/detect/BaseEventDetector;", "<init>", "()V", "plugin-finder-detector_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class FinderEventDetector<T extends m> extends BaseEventDetector<T> {
    @Override // com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public Object q(a aVar, Map.Entry entry, FinderLiveErrorReportStruct finderLiveErrorReportStruct, Continuation continuation) {
        k eventDetectorAdapter;
        f fVar = (f) entry.getValue();
        if (fVar != null && (eventDetectorAdapter = ((m) fVar.f354649a).getEventDetectorAdapter()) != null) {
            String leakMsg = k(fVar, aVar);
            d dVar = (d) eventDetectorAdapter;
            o.g(leakMsg, "leakMsg");
            dVar.f354641c = leakMsg;
            dVar.f354642d = System.currentTimeMillis();
        }
        String str = z.f182616a;
        return f0.f319900a;
    }

    public boolean r(View view) {
        if (view != null) {
            String str = "isFloatMode view: " + view + " it.rootView = " + view.getRootView() + " layoutParams: " + view.getRootView().getLayoutParams();
            String str2 = this.f201844e;
            m2.j(str2, str, null);
            ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
            WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                m2.j(str2, "isFloatMode type = " + layoutParams2.type + " isShown: " + view.isShown(), null);
                if (layoutParams2.type > 99) {
                    return true;
                }
            }
        }
        return false;
    }
}
