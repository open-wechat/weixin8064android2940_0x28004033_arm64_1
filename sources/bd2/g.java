package bd2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import d05.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import s65.m0;

/* loaded from: classes3.dex */
public final class g extends m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f14470a;

    public g(q qVar) {
        this.f14470a = qVar;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        q qVar = this.f14470a;
        if (qVar.f14498l) {
            Context contextB = qVar.b();
            z zVar = z.f207384a;
            if (!(contextB instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            u uVar = ((v) zVar.a((AppCompatActivity) contextB).a(v.class)).f14525i;
            ArrayList sideBarDataList = qVar.f14495i;
            uVar.getClass();
            kotlin.jvm.internal.o.g(sideBarDataList, "sideBarDataList");
            HashSet hashSet = new HashSet();
            h3 h3Var = (h3) n0.X(exposedHolders);
            int adapterPosition = h3Var != null ? h3Var.getAdapterPosition() : 1000;
            Iterator it = exposedHolders.iterator();
            int adapterPosition2 = -1;
            while (it.hasNext()) {
                h3 h3Var2 = (h3) it.next();
                if (h3Var2.getAdapterPosition() > adapterPosition2 && h3Var2.getAdapterPosition() >= 0) {
                    adapterPosition2 = h3Var2.getAdapterPosition();
                }
                if (h3Var2.getAdapterPosition() < adapterPosition && h3Var2.getAdapterPosition() >= 0) {
                    adapterPosition = h3Var2.getAdapterPosition();
                }
            }
            if (adapterPosition <= adapterPosition2) {
                while (true) {
                    hashSet.add(Integer.valueOf(adapterPosition));
                    if (adapterPosition == adapterPosition2) {
                        break;
                    } else {
                        adapterPosition++;
                    }
                }
            }
            ah0.v.K("SideBarReport", true, new r(hashSet, uVar, uVar.f14519j, sideBarDataList));
        }
    }
}
