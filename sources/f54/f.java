package f54;

import android.content.Context;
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
import r44.f0;

/* loaded from: classes7.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d3 f226017d;

    /* renamed from: e */
    public final /* synthetic */ s0 f226018e;

    /* renamed from: f */
    public final /* synthetic */ z54.b f226019f;

    /* renamed from: g */
    public final /* synthetic */ g f226020g;

    public f(d3 d3Var, s0 s0Var, z54.b bVar, g gVar) {
        this.f226017d = d3Var;
        this.f226018e = s0Var;
        this.f226019f = bVar;
        this.f226020g = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/like/LikeHistoryItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        d3 d3Var = this.f226017d;
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 54);
        s0 s0Var = this.f226018e;
        oq4.l.n(s0Var.f20431e, Scopes.PROFILE, ".ui.ContactInfoUI", intent, 213);
        ((f1) ((k0) n0.c(k0.class))).Ka(d3Var.h1(), 4L);
        y44.k kVar = y44.m.f429761f;
        String strH1 = d3Var.h1();
        o.f(strH1, "getUsername(...)");
        kVar.c(strH1, 201);
        String str = this.f226019f.f442003d;
        b64.f fVarR = f0.f341985a.H().r(str);
        g gVar = this.f226020g;
        if (fVarR != null) {
            String strA = tf1.a.a();
            o.f(strA, "username(...)");
            gVar.n(strA, fVarR, null);
        } else {
            Context context = s0Var.f20431e;
            o.f(context, "getContext(...)");
            gVar.p(context, str, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/like/LikeHistoryItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
