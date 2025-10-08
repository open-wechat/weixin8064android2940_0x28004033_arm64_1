package ak2;

import com.tencent.mm.sdk.platformtools.m2;
import dk2.j;
import java.util.ArrayList;
import oh5.l;
import wq4.yk2;
import xd2.m;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a */
    public yk2 f4086a;

    /* renamed from: b */
    public int f4087b;

    /* renamed from: c */
    public ArrayList f4088c;

    /* renamed from: d */
    public l f4089d;

    /* renamed from: e */
    public String f4090e;

    /* renamed from: f */
    public int f4091f;

    public c() {
        yk2 yk2Var = new yk2();
        this.f4086a = yk2Var;
        this.f4087b = yk2Var.getInteger(4);
        this.f4088c = new ArrayList();
        this.f4090e = "";
    }

    public final m a() {
        int size = this.f4088c.size();
        int i16 = this.f4087b;
        boolean z16 = false;
        if (i16 >= 0 && i16 < size) {
            z16 = true;
        }
        if (z16) {
            return (m) this.f4088c.get(i16);
        }
        return null;
    }

    public final void b(int i16) {
        tb2.e eVar;
        j jVar = null;
        m2.j("FinderReplayLiveData", "set curPos:" + i16, null);
        m mVarA = a();
        if (mVarA != null && (eVar = mVarA.f422691e) != null) {
            jVar = (j) eVar.a(j.class);
        }
        if (jVar != null) {
            jVar.A = i16;
        }
        this.f4087b = i16;
    }

    public final void c(l lVar) {
        m2.o("FinderReplayLiveData", "fromFloatInfo:" + this.f4089d + " -> " + lVar, new Object[0]);
        this.f4089d = lVar;
    }
}
