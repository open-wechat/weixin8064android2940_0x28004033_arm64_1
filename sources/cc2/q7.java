package cc2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import wq4.rz3;

/* loaded from: classes.dex */
public final class q7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22588d;

    public q7(e8 e8Var) {
        this.f22588d = e8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        vh0.g gVar;
        rz3 rz3Var;
        g4Var.clear();
        e8 e8Var = this.f22588d;
        p8 p8Var = e8Var.f22221v;
        String str = p8Var.f22515a;
        StringBuilder sb6 = new StringBuilder("prepareAnchorZeroMenuItems: business(LiveCommonSlice::class.java).liveFinderObject.id:");
        FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
        sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
        sb6.append(" hlsUrl:");
        vh0.i iVar = ((zd2.x0) p8Var.c(zd2.x0.class)).f444319s;
        sb6.append((iVar == null || (gVar = iVar.f381704b) == null || (rz3Var = gVar.f381695o) == null) ? null : rz3Var.f409457z);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        Iterator it = ((ArrayList) e8Var.f22214o).iterator();
        while (it.hasNext()) {
            ((dc2.g) it.next()).t(g4Var);
        }
    }
}
