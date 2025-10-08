package fm1;

import android.os.Looper;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import rg0.j1;

/* loaded from: classes4.dex */
public class j0 implements com.tencent.mm.modelbase.u0, ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final Map f231693d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f231694e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public String f231695f;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f231696g;

    /* renamed from: h, reason: collision with root package name */
    public gm1.d0 f231697h;

    public j0() {
        j1.n().f345592b.a(1058, this);
        this.f231696g = new q3(Looper.getMainLooper());
    }

    public void a(String str, i0 i0Var) {
        synchronized (this.f231693d) {
            try {
                if (((HashMap) this.f231693d).get(str) != null) {
                    ((Set) ((HashMap) this.f231693d).get(str)).remove(i0Var);
                }
            } catch (Exception unused) {
            }
        }
        synchronized (this.f231694e) {
            this.f231694e.remove(str);
        }
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        Set set;
        String str;
        if (!z16) {
            return true;
        }
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p pVarD = ru0.p.d();
        if (pVarD != null) {
            pVarD.k(this);
        }
        synchronized (this.f231693d) {
            set = (Set) ((HashMap) this.f231693d).get(this.f231695f);
        }
        if (set == null || set.size() == 0) {
            m2.e("MicroMsg.CardShopLBSManager", "onGetLocation, already cancelled, no need to doScene", null);
            return false;
        }
        synchronized (this.f231694e) {
            str = (String) this.f231694e.get(this.f231695f);
        }
        gm1.d0 d0Var = new gm1.d0(this.f231695f, f16, f17, str);
        if (j1.n().f345592b.h(d0Var, 0)) {
            this.f231697h = d0Var;
        } else {
            m2.e("MicroMsg.CardShopLBSManager", "doScene fail, callback immediate", null);
            this.f231696g.post(new h0(this, this.f231695f, false, null));
        }
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        this.f231697h = null;
        gm1.d0 d0Var = (gm1.d0) n1Var;
        String str2 = d0Var.f254395f;
        m2.j("MicroMsg.CardShopLBSManager", "onSceneEnd, reqCardTpId = %s, errType = %d, errCode = %d", str2, Integer.valueOf(i16), Integer.valueOf(i17));
        q3 q3Var = this.f231696g;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.CardShopLBSManager", "onSceneEnd, cardshoplbs fail", null);
            q3Var.post(new h0(this, str2, false, null));
        } else {
            ArrayList arrayList = d0Var.f254396g;
            if (arrayList != null) {
                arrayList.size();
            }
            q3Var.post(new h0(this, str2, true, arrayList));
        }
    }
}
