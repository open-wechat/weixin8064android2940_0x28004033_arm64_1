package com.tencent.mm.chatroom.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes7.dex */
public final class w4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f61597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f61598b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d5 f61599c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f61600d;

    public w4(com.tencent.mm.ui.widget.dialog.r3 r3Var, View view, d5 d5Var, int i16) {
        this.f61597a = r3Var;
        this.f61598b = view;
        this.f61599c = d5Var;
        this.f61600d = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f61597a;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        tl.a aVarB = tl.a.b(fVar.f66522c);
        View view = this.f61598b;
        if (aVarB != null) {
            aVarB.c(view.getContext(), null, null);
        } else if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            d5 d5Var = this.f61599c;
            List list = d5Var.f61193e;
            int i16 = this.f61600d;
            ((gl.o9) list.get(i16)).field_state = 1;
            ((gl.o9) d5Var.f61193e.get(i16)).updateToDB(rg0.j1.u().f345459f, true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 23L, 1L, true);
        } else {
            tw4.e1.r(view.getContext(), view.getContext().getString(R.string.f45768bw), view.getContext().getString(R.string.f46545yv));
        }
        return oh5.f0.f319900a;
    }
}
