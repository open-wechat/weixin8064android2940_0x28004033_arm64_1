package jm3;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f281278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f281279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f281280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f281281g;

    public j(Context context, di5.q qVar, c0 c0Var, h0 h0Var) {
        this.f281278d = context;
        this.f281279e = qVar;
        this.f281280f = c0Var;
        this.f281281g = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        new km3.n(this.f281278d, new i(this.f281279e, this.f281280f, this.f281281g)).show();
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
