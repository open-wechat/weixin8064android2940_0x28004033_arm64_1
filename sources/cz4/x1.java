package cz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class x1 implements rn0.i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f207281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f207282e;

    public x1(i8 i8Var, a2 a2Var) {
        this.f207281d = i8Var;
        this.f207282e = a2Var;
    }

    @Override // rn0.i1
    public boolean C3() {
        return false;
    }

    @Override // rn0.i1
    public void d2(rn0.h1 job) {
        kotlin.jvm.internal.o.g(job, "job");
        if (job == rn0.h1.del) {
            w1 w1Var = new w1();
            i8 i8Var = this.f207281d;
            w1Var.f440592d = i8Var.getMsgId();
            w1Var.f440597i = i8Var.V0();
            a2 a2Var = this.f207282e;
            a2Var.f207064m.remove(w1Var);
            AppCompatActivity activity = a2Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            h0 h0Var = (h0) d05.z.f207384a.a(activity).a(h0.class);
            yy4.h hVar = new yy4.h(null, null, null, null, null, null, null, null, i8Var.getMsgId(), null, null, 0L, 3839, null);
            h0Var.getClass();
            h0Var.f207124n.remove(hVar);
            h0Var.f207123m.remove(hVar);
            xy4.g gVar = h0Var.f207127q;
            if (gVar != null) {
                ArrayList arrayList = h0Var.f207124n;
                kotlin.jvm.internal.o.g(arrayList, "<set-?>");
                gVar.f428419f = arrayList;
            }
            xy4.g gVar2 = h0Var.f207127q;
            if (gVar2 != null) {
                gVar2.notifyDataSetChanged();
            }
        }
    }

    @Override // rn0.i1
    public void o6(rn0.h1 job) {
        kotlin.jvm.internal.o.g(job, "job");
    }

    @Override // rn0.i1
    public boolean w1() {
        return false;
    }

    @Override // rn0.i1
    public boolean x6() {
        return true;
    }

    @Override // rn0.i1
    public void z1(Bundle bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
    }

    @Override // rn0.i1
    public void z6(rn0.h1 job) {
        xy4.n nVarC3;
        kotlin.jvm.internal.o.g(job, "job");
        a2 a2Var = this.f207282e;
        com.tencent.mm.sdk.platformtools.m2.j(a2Var.f207058d, "[requestExitSelectedMode] %s del ", Thread.currentThread(), job);
        if (job != rn0.h1.del || (nVarC3 = a2Var.C3()) == null) {
            return;
        }
        nVarC3.notifyDataSetChanged();
    }
}
