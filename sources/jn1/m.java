package jn1;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastActivity f281400d;

    public m(ScreenCastActivity screenCastActivity) {
        this.f281400d = screenCastActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/cast/ui/ScreenCastActivity$initBtnListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (wm1.n.f393561e == null) {
            wm1.n.f393561e = new cn1.o();
        }
        cn1.o oVar = wm1.n.f393561e;
        if (oVar != null) {
            gn1.c cVar = oVar.f25418r;
            int i16 = cVar == null ? -1 : l.f281399a[cVar.ordinal()];
            boolean z16 = true;
            ScreenCastActivity screenCastActivity = this.f281400d;
            if (i16 == 1) {
                i1 i1Var = new i1((Context) screenCastActivity, 1, true);
                i1Var.f198461i = new h(screenCastActivity);
                i1Var.f198469q = new i(screenCastActivity);
                i1Var.u();
            } else if (i16 != 2) {
                if (i16 == 3) {
                    Button button = screenCastActivity.f90107e;
                    if (button != null) {
                        button.setText(screenCastActivity.getString(R.string.i2a));
                    }
                    Button button2 = screenCastActivity.f90107e;
                    if (button2 != null) {
                        button2.setOnClickListener(new j(screenCastActivity));
                    }
                } else if (i16 == 4 || i16 == 5) {
                    m2.j("MicroMsg.CastReportHelper", "markClickStartScreenCastRetry", null);
                    g0.INSTANCE.B(1634L, 5L, 1L);
                    int i17 = screenCastActivity.f90114o + 1;
                    screenCastActivity.f90114o = i17;
                    if (i17 < 5) {
                        if (wm1.n.f393561e == null) {
                            wm1.n.f393561e = new cn1.o();
                        }
                        cn1.o oVar2 = wm1.n.f393561e;
                        if (oVar2 != null) {
                            m2.j("MicroMsg.ScreenCastManager", "retryConnect " + oVar2.f25401a, null);
                            oVar2.b();
                        }
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        m2.j("MicroMsg.ScreenCastActivity", "error happened", null);
                    } else {
                        Button button3 = screenCastActivity.f90107e;
                        if (button3 != null) {
                            button3.setText(screenCastActivity.getString(R.string.i2a));
                        }
                        Button button4 = screenCastActivity.f90107e;
                        if (button4 != null) {
                            button4.setOnClickListener(new k(screenCastActivity));
                        }
                    }
                } else {
                    m2.j("MicroMsg.CastReportHelper", "markClickStartScreenCastBtnReport", null);
                    g0.INSTANCE.B(1634L, 4L, 1L);
                    int i18 = ScreenCastActivity.f90106r;
                    screenCastActivity.M6();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$initBtnListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
