package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ring_recommend_tipsStruct;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import tw4.u7;

/* loaded from: classes7.dex */
public final class k2 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a3 f149108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f149109b;

    public k2(a3 a3Var, o3 o3Var) {
        this.f149108a = a3Var;
        this.f149109b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        a3 a3Var = this.f149108a;
        AppCompatActivity activity = a3Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((a2) zVar.a(activity).a(a2.class)).C3(true, 2048L, 80);
        a3Var.f149024w = true;
        AppCompatActivity activity2 = a3Var.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((a2) zVar.a(activity2).a(a2.class)).B3();
        u7.h(a3Var.getActivity(), is4.a.r(a3Var.getActivity(), R.string.iwo));
        this.f149109b.z();
        ring_recommend_tipsStruct ring_recommend_tipsstruct = new ring_recommend_tipsStruct();
        ring_recommend_tipsstruct.f60243d = 2L;
        ring_recommend_tipsstruct.k();
    }
}
