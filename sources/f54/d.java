package f54;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.storage.d3;
import ia0.f1;
import ja0.k0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f226015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f226016e;

    public d(d3 d3Var, s0 s0Var) {
        this.f226015d = d3Var;
        this.f226016e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/like/HalfScreenLikeItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        d3 d3Var = this.f226015d;
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 54);
        oq4.l.n(this.f226016e.f20431e, Scopes.PROFILE, ".ui.ContactInfoUI", intent, 213);
        ((f1) ((k0) n0.c(k0.class))).Ka(d3Var.h1(), 4L);
        y44.k kVar = y44.m.f429761f;
        String strH1 = d3Var.h1();
        o.f(strH1, "getUsername(...)");
        kVar.c(strH1, 201);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/like/HalfScreenLikeItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
