package hc0;

import android.view.View;
import bv4.w;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import rd5.t0;

@cv4.b
/* loaded from: classes9.dex */
public final class i extends w implements jc0.i {
    public de5.b aa(um4.a options) {
        o.g(options, "options");
        if (!options.f374390a) {
            return null;
        }
        View view = options.f374392c;
        Integer numValueOf = Integer.valueOf(options.f374393d);
        String viewId = options.f374394e.toString();
        MMFragmentActivity mMFragmentActivity = options.f374395f;
        long j16 = options.f374391b;
        o.g(viewId, "viewId");
        if (j16 <= 0) {
            return null;
        }
        WeakReference weakReference = new WeakReference(view);
        WeakReference weakReference2 = new WeakReference(mMFragmentActivity);
        ((t0) t0.f344539d).k(new tm4.h(weakReference2, weakReference, numValueOf, viewId), j16, "wcpay_report_check_btn_no_response");
        return null;
    }
}
