package g94;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.q3;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class m extends bv4.w implements h94.v {

    /* renamed from: d */
    public t f236882d;

    /* renamed from: e */
    public p f236883e;

    public p aa() {
        p pVar = this.f236883e;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f236883e;
                if (pVar == null) {
                    pVar = new p();
                    this.f236883e = pVar;
                }
            }
        }
        return pVar;
    }

    public final t da() {
        t tVar = this.f236882d;
        if (tVar != null) {
            return tVar;
        }
        synchronized (this) {
            t tVar2 = this.f236882d;
            if (tVar2 != null) {
                return tVar2;
            }
            t tVar3 = new t();
            this.f236882d = tVar3;
            return tVar3;
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        ot4.d.b(new l(this, null), "TopStory.InitTopStoryCacheFolderTask");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        t tVar = this.f236882d;
        if (tVar != null) {
            q3 q3Var = tVar.f236897a;
            q3Var.removeCallbacksAndMessages(null);
            q3Var.quit();
            this.f236882d = null;
        }
        p pVar = this.f236883e;
        if (pVar != null) {
            pVar.getClass();
            this.f236883e = null;
        }
        j94.c cVar = j94.c.f278689q;
        if (cVar != null) {
            if (cVar.f278694h != null) {
                j1.d().d(j94.c.f278689q.f278694h);
                j94.c.f278689q.f278694h = null;
            }
            if (j94.c.f278689q.f278695i != null) {
                j1.d().d(j94.c.f278689q.f278695i);
                j94.c.f278689q.f278695i = null;
            }
            j1.d().s(2748, j94.c.f278689q);
            j94.c.f278689q = null;
        }
    }
}
