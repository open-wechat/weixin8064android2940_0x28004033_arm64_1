package cp0;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.maas.base.MJID;

/* loaded from: classes12.dex */
public final class x5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f205110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJID f205111e;

    public x5(q6 q6Var, MJID mjid) {
        this.f205110d = q6Var;
        this.f205111e = mjid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iW;
        int iY;
        q6 q6Var = this.f205110d;
        RecyclerView.LayoutManager layoutManager = q6Var.j4().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (iW = linearLayoutManager.w()) > (iY = linearLayoutManager.y())) {
            return;
        }
        while (true) {
            androidx.recyclerview.widget.h3 h3VarO0 = q6Var.j4().o0(iW);
            dp0.e eVar = h3VarO0 instanceof dp0.e ? (dp0.e) h3VarO0 : null;
            if (eVar != null) {
                MJID segmentID = this.f205111e;
                kotlin.jvm.internal.o.g(segmentID, "segmentID");
                if (kotlin.jvm.internal.o.b(eVar.f215261i, segmentID) && eVar.f215261i != null) {
                    v5 v5Var = (v5) eVar.f215256d;
                    v5Var.getClass();
                    pq0.a0 a0VarO4 = v5Var.f205079a.o4();
                    oq0.p pVarM = a0VarO4 != null ? a0VarO4.m(segmentID) : null;
                    if ((pVarM != null ? pVarM.f321409a : null) != null) {
                        eVar.i().setRotation(pVarM.f321410b);
                        eVar.i().setImageBitmap(pVarM.f321409a);
                    }
                }
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }
}
