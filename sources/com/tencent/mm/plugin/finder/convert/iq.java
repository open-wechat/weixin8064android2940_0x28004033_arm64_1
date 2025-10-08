package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class iq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra f98025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kr2 f98026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98027f;

    public iq(com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var, c75.s0 s0Var) {
        this.f98025d = raVar;
        this.f98026e = kr2Var;
        this.f98027f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        kr2 kr2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderPrivateMsgNotifyConvert$onBindViewHolder$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f98025d;
        c75.s0 s0Var = this.f98027f;
        if (raVar != null && (kr2Var = this.f98026e) != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.q2.i(q2Var, "7", raVar, kr2Var, 2, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Re(context2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderPrivateMsgNotifyConvert$onBindViewHolder$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
