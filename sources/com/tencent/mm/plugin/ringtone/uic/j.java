package com.tencent.mm.plugin.ringtone.uic;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class j implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f149098d;

    public j(v vVar) {
        this.f149098d = vVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        yq4.f fVar;
        cm3.i iVarA;
        String str;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        if (i16 < 0 || i16 >= wxRecyclerAdapter.getItemCount() - wxRecyclerAdapter.W()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RingtoneDataUIC", "invalid position:" + i16, null);
            return;
        }
        int iX = wxRecyclerAdapter.X();
        v vVar = this.f149098d;
        if (i16 < iX) {
            Object obj = wxRecyclerAdapter.f20413i.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            if (((c75.w) obj) instanceof vl3.p) {
                AppCompatActivity activity = vVar.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((v) d05.z.f207384a.a(activity).a(v.class)).G3();
                return;
            }
            return;
        }
        int iX2 = i16 - wxRecyclerAdapter.X();
        vl3.f fVar2 = (vl3.f) ph5.n0.Y(wxRecyclerAdapter.getData(), iX2);
        if (fVar2 == null) {
            return;
        }
        AppCompatActivity activity2 = vVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        b3 b3Var = (b3) d05.z.f207384a.a(activity2).a(b3.class);
        b3Var.getClass();
        q80.z0.M0(b3Var, 7L, iX2, fVar2, 0L, 8, null);
        yq4.g gVar = ((vl3.g) fVar2).f384325d.f438786f;
        if (gVar == null || (fVar = gVar.f438729d) == null || (iVarA = xl3.d.a(fVar.f438718d)) == null) {
            return;
        }
        yq4.p0 p0Var = gVar.f438744v;
        int i17 = vVar.getActivity() instanceof RingtoneHistoryUI ? 26 : 25;
        long j16 = p0Var != null ? p0Var.f438799f : 0L;
        if (p0Var == null || (str = p0Var.f438800g) == null) {
            str = "";
        }
        vVar.E3(iVarA, 38, i17, j16, str, iX2);
    }
}
