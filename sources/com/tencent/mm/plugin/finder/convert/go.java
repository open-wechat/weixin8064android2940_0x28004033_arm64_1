package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Vector;

/* loaded from: classes2.dex */
public final class go implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gl.dd f97890d;

    /* renamed from: e */
    public final /* synthetic */ ho f97891e;

    /* renamed from: f */
    public final /* synthetic */ TextView f97892f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f97893g;

    public go(gl.dd ddVar, ho hoVar, TextView textView, c75.s0 s0Var) {
        this.f97890d = ddVar;
        this.f97891e = hoVar;
        this.f97892f = textView;
        this.f97893g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMsgFollowApplyConvert$setAccept$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        gl.dd mention = this.f97890d;
        String field_username = mention.field_username;
        kotlin.jvm.internal.o.f(field_username, "field_username");
        f3Var.Je(field_username, 1, nt0.kc.e());
        ho hoVar = this.f97891e;
        TextView textView = this.f97892f;
        c75.s0 s0Var = this.f97893g;
        hoVar.C(textView, s0Var);
        Vector vector = dl2.z.f214882a;
        kotlin.jvm.internal.o.g(mention, "mention");
        dl2.z.f214882a.add(Long.valueOf(mention.field_id));
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        rg0.j1.d().g(new g32.b5(mention, 1, ((jz) d05.z.f207384a.a((MMActivity) context).a(jz.class)).J3(), hoVar.f97963h.f99265a));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMsgFollowApplyConvert$setAccept$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
