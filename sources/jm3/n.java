package jm3;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import nt0.w1;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f281307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f281308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f281309f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f281310g;

    public n(di5.q qVar, c0 c0Var, String str, h0 h0Var) {
        this.f281307d = qVar;
        this.f281308e = c0Var;
        this.f281309f = str;
        this.f281310g = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Boolean boolValueOf = Boolean.valueOf(this.f281308e.f292771d);
        String strS = this.f281309f;
        if (strS.length() == 0) {
            strS = w1.s();
        }
        kotlin.jvm.internal.o.f(strS, "ifEmpty(...)");
        this.f281307d.invoke(boolValueOf, strS, this.f281310g.f292782d);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
