package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes3.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f177815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177816e;

    public g(ExtDeviceWXLoginUI extDeviceWXLoginUI, String str) {
        this.f177816e = extDeviceWXLoginUI;
        this.f177815d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtDeviceWXLoginUI extDeviceWXLoginUI = this.f177816e;
        if (extDeviceWXLoginUI.f177787y != null) {
            int i16 = extDeviceWXLoginUI.f177784v;
            int i17 = 0;
            if (i16 == 0) {
                extDeviceWXLoginUI.f177788z.setVisibility(8);
            } else if (i16 == 1) {
                extDeviceWXLoginUI.f177788z.setText(extDeviceWXLoginUI.f177785w);
                extDeviceWXLoginUI.f177788z.setVisibility(0);
            } else if (i16 == 2) {
                extDeviceWXLoginUI.f177788z.setVisibility(8);
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_MULTI_DEVICE_NOT_KICK_OUT_SHOWN_BOOLEAN_SYNC;
                if (!r2VarD.o(y2Var, false)) {
                    View viewFindViewById = extDeviceWXLoginUI.findViewById(R.id.mz9);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI", "updateTipsArea", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI", "updateTipsArea", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    j1.u().d().x(y2Var, Boolean.TRUE);
                }
            }
            String str = this.f177815d;
            if (x8.K0(str)) {
                extDeviceWXLoginUI.f177787y.setVisibility(8);
            } else {
                extDeviceWXLoginUI.f177787y.setVisibility(0);
                extDeviceWXLoginUI.f177787y.setText(str);
            }
            if (extDeviceWXLoginUI.f177788z.getVisibility() == 0 || !x8.K0(str)) {
                int iB = is4.a.b(extDeviceWXLoginUI, 292) - extDeviceWXLoginUI.C.getMeasuredHeight();
                if (extDeviceWXLoginUI.f177786x.getVisibility() == 0) {
                    iB = (iB - is4.a.b(extDeviceWXLoginUI, 28)) - extDeviceWXLoginUI.f177786x.getMeasuredHeight();
                }
                if (extDeviceWXLoginUI.C.getVisibility() == 0) {
                    iB = (iB - is4.a.b(extDeviceWXLoginUI, 4)) - extDeviceWXLoginUI.C.getMeasuredHeight();
                }
                if (extDeviceWXLoginUI.A.getVisibility() == 0) {
                    iB = (iB - is4.a.b(extDeviceWXLoginUI, 4)) - extDeviceWXLoginUI.A.getMeasuredHeight();
                }
                if (extDeviceWXLoginUI.f177788z.getVisibility() == 0) {
                    iB -= is4.a.b(extDeviceWXLoginUI, 12);
                }
                if (extDeviceWXLoginUI.f177787y.getVisibility() == 0) {
                    iB -= is4.a.b(extDeviceWXLoginUI, 12);
                }
                if (extDeviceWXLoginUI.O6(iB, 14, str) || extDeviceWXLoginUI.O6(iB, 13, str) || extDeviceWXLoginUI.O6(iB, 12, str)) {
                    return;
                }
                float fB = is4.a.b(extDeviceWXLoginUI, 12);
                extDeviceWXLoginUI.f177788z.setTextSize(0, fB);
                extDeviceWXLoginUI.f177787y.setTextSize(0, fB);
                int iB2 = iB / is4.a.b(extDeviceWXLoginUI, 12);
                int measuredWidth = extDeviceWXLoginUI.f177787y.getMeasuredWidth();
                if (extDeviceWXLoginUI.f177787y.getVisibility() == 0) {
                    int iMeasureText = (int) extDeviceWXLoginUI.f177787y.getPaint().measureText(str);
                    if (measuredWidth > 0) {
                        i17 = 0 + (iMeasureText / measuredWidth);
                        if (iMeasureText % measuredWidth > 0) {
                            i17++;
                        }
                    }
                }
                if (iB2 > i17) {
                    extDeviceWXLoginUI.f177788z.setMaxLines(iB2 - i17);
                } else {
                    extDeviceWXLoginUI.f177787y.setMaxLines(iB2 - 1);
                    extDeviceWXLoginUI.f177788z.setMaxLines(1);
                }
            }
        }
    }
}
