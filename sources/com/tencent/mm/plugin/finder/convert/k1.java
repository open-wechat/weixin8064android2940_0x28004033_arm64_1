package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import wq4.al2;
import wq4.ft0;
import wq4.n04;

/* loaded from: classes2.dex */
public final class k1 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98162a;

    public k1(c75.s0 s0Var) {
        this.f98162a = s0Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        ArrayList arrayList;
        n04 n04Var;
        ft0 ft0Var;
        kotlin.jvm.internal.o.g(view, "view");
        sf2.y0 y0Var = (sf2.y0) this.f98162a.f20435i;
        if (y0Var == null || (arrayList = y0Var.A) == null || (n04Var = (n04) ph5.n0.X(arrayList)) == null || (ft0Var = (ft0) n04Var.getCustom(2)) == null) {
            return 0L;
        }
        return ft0Var.getLong(0);
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        ArrayList<n04> arrayList;
        String string;
        String string2;
        kotlin.jvm.internal.o.g(view, "view");
        c75.s0 s0Var = this.f98162a;
        sf2.y0 y0Var = (sf2.y0) s0Var.f20435i;
        if (z16) {
            ArrayList arrayList2 = y0Var.A;
            if ((arrayList2 == null || arrayList2.isEmpty()) || (arrayList = y0Var.A) == null) {
                return;
            }
            for (n04 n04Var : arrayList) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
                int adapterPosition = s0Var.getAdapterPosition();
                ft0 ft0Var = (ft0) n04Var.getCustom(2);
                if (ft0Var == null || (string = ft0Var.getString(1)) == null) {
                    string = "";
                }
                ft0 ft0Var2 = (ft0) n04Var.getCustom(2);
                f3Var.rf(al2VarJ3, false, adapterPosition, string, (ft0Var2 == null || (string2 = ft0Var2.getString(4)) == null) ? "" : string2);
            }
        }
    }
}
