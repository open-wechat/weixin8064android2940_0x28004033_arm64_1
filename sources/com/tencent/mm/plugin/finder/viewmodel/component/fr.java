package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.a94;
import wq4.d94;
import wq4.v84;
import wq4.x72;

/* loaded from: classes2.dex */
public final class fr implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gl.dd f126392a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hr f126393b;

    public fr(gl.dd ddVar, hr hrVar) {
        this.f126392a = ddVar;
        this.f126393b = hrVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        d94 d94Var;
        d94 d94Var2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        gl.dd ddVar = this.f126392a;
        if (fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "result == null id " + ddVar.field_id + " content " + com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content), null);
        } else {
            int i16 = fVar.f66520a;
            hr hrVar = this.f126393b;
            if (i16 == 0 && fVar.f66521b == 0) {
                StringBuilder sb6 = new StringBuilder("get mega video detail success, id = ");
                g32.d4 d4Var = hrVar.f126587h;
                sb6.append(d4Var != null ? Long.valueOf(d4Var.f235422t) : null);
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, sb6.toString(), null);
                x72 x72Var = new x72();
                com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MegaVideoDetailResponse");
                x72Var.set(0, (v84) ((a94) fVar2).getCustom(1));
                com.tencent.mm.protobuf.f fVar3 = fVar.f66523d;
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MegaVideoDetailResponse");
                x72Var.set(1, (FinderContact) ((a94) fVar3).getCustom(2));
                int i17 = hrVar.f126583d == 1 ? 7 : 5;
                v84 v84Var = (v84) x72Var.getCustom(0);
                if (v84Var != null && (d94Var = (d94) v84Var.getCustom(18)) != null) {
                    long j16 = d94Var.getLong(0);
                    v84 v84Var2 = (v84) x72Var.getCustom(0);
                    String string = (v84Var2 == null || (d94Var2 = (d94) v84Var2.getCustom(18)) == null) ? null : d94Var2.getString(1);
                    int i18 = hrVar.f126583d;
                    Activity context = hrVar.getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                    g32.w3 w3Var = new g32.w3(j16, string, i17, i18, "", true, null, null, 0L, null, false, false, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
                    hrVar.f126586g = w3Var;
                    w3Var.j().s(new er(ddVar, hrVar));
                }
            } else {
                hr.B3(hrVar, fVar.f66521b);
            }
        }
        return oh5.f0.f319900a;
    }
}
