package p25;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.storage.d3;
import d05.z;
import d35.j1;
import gl.b2;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.r;
import lt4.d0;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.b0;
import ug0.l;
import us4.i;
import zk5.k0;

/* loaded from: classes.dex */
public final class e extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f323971d;

    /* renamed from: e */
    public final ArrayList f323972e;

    /* renamed from: f */
    public final g f323973f;

    /* renamed from: g */
    public HashSet f323974g;

    public e(AppCompatActivity activity) {
        o.g(activity, "activity");
        this.f323971d = activity;
        this.f323972e = new ArrayList();
        this.f323973f = h.a(d.f323970d);
        this.f323974g = new HashSet();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public j a(i scope, qb3.c request) {
        o.g(scope, "scope");
        o.g(request, "request");
        AppCompatActivity activity = this.f323971d;
        o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(j1.class);
        o.f(c1VarA, "get(...)");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        ArrayList arrayList = this.f323972e;
        int size = arrayList.size();
        int i16 = request.f335199b;
        if (i16 < size) {
            int size2 = arrayList.size();
            int size3 = request.f335200c + i16;
            if (size2 > size3) {
                dVar.f335203b = true;
            } else {
                size3 = arrayList.size();
            }
            ArrayList arrayList2 = new ArrayList();
            while (i16 < size3) {
                arrayList2.add(arrayList.get(i16));
                i16++;
            }
            for (d3 d3Var : zu4.e.f447591a.f(arrayList2)) {
                if (((int) d3Var.f61774x2) != 0) {
                    u25.d dVar2 = new u25.d(null, null, 0, 0, 0, 32, null, false, 223, null);
                    s25.h hVar = s25.j.G;
                    int i17 = s25.j.U;
                    String strH1 = d3Var.h1();
                    o.f(strH1, "getUsername(...)");
                    dVar.f335204c.add(u25.d.f369206i.a(this.f323971d, hVar.a(strH1, i17, 0), d3Var, i17, dVar2));
                }
            }
        }
        k0Var.g(dVar);
        return new r(k0Var);
    }

    @Override // qb3.f
    public int getPriority() {
        return 1;
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = this.f323972e;
        arrayList.clear();
        boolean booleanExtra = this.f323971d.getIntent().getBooleanExtra("KBlockOpenImFav", true);
        lt4.i iVarG = b2.M1.g(64, 64);
        zu4.d dVar = zu4.e.f447591a;
        lt4.i iVarD = iVarG.d(dVar.g());
        if (booleanExtra) {
            iVarD = iVarD.d(com.tencent.mm.contact.d.f61766g.a() ? b2.R1.q(65536L) : b2.I1.t("'%@openim'"));
        }
        d0 d0VarG = b2.G1.g(b0.c(b2.I1));
        d0VarG.f300464c = "MicroMsg.SelectContactFavorDataSource";
        d0VarG.f300465d = iVarD;
        d0VarG.f300467f = dVar.h();
        for (String str : d0VarG.a().l(((l) ((n) this.f323973f).getValue()).L2())) {
            if (!this.f323974g.contains(str)) {
                arrayList.add(str);
            }
        }
    }
}
