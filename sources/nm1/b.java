package nm1;

import android.database.Cursor;
import android.os.Looper;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import gm1.t0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import om1.l;
import om1.m;
import rg0.j1;

/* loaded from: classes4.dex */
public class b implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public List f312724d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f312725e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final int f312726f = 5;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f312727g = new q3(Looper.getMainLooper());

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f312728h = new a(this);

    public b() {
        j1.b().c();
        if (t0.Ma().f254520n == null) {
            t0.Ma().f254520n = new m(j1.u().f345459f);
        }
        m mVar = t0.Ma().f254520n;
        mVar.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = mVar.f320889d.a("select * from ShareCardSyncItemInfo where retryCount < 10", null, 2);
        while (cursorA.moveToNext()) {
            l lVar = new l();
            lVar.convertFrom(cursorA);
            arrayList.add(lVar);
        }
        cursorA.close();
        arrayList.size();
        new ArrayList();
        m2.j("MicroMsg.ShareCardBatchGetCardMgr", "scsmgr <init>, init pending list size = %d", Integer.valueOf(arrayList.size()));
        j1.n().f345592b.a(1132, this);
    }

    public void a() {
        m2.j("MicroMsg.ShareCardBatchGetCardMgr", "doShareCardSyncNetScene", null);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i16 = iCurrentTimeMillis - this.f312725e;
        int i17 = this.f312726f;
        if (i17 <= 0) {
            i17 = 5;
        }
        if (i16 < i17) {
            m2.j("MicroMsg.ShareCardBatchGetCardMgr", "sync interval is " + i16, null);
            q3 q3Var = this.f312727g;
            Runnable runnable = this.f312728h;
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, i17 * 1000);
        }
        this.f312725e = iCurrentTimeMillis;
    }

    public void b() {
        cm1.l lVar;
        if (this.f312724d == null) {
            return;
        }
        for (int i16 = 0; i16 < ((ArrayList) this.f312724d).size(); i16++) {
            WeakReference weakReference = (WeakReference) ((ArrayList) this.f312724d).get(i16);
            if (weakReference != null && (lVar = (cm1.l) weakReference.get()) != null) {
                lVar.X0();
            }
        }
    }

    public void c(cm1.l lVar) {
        if (this.f312724d == null) {
            this.f312724d = new ArrayList();
        }
        if (lVar != null) {
            this.f312724d.add(new WeakReference(lVar));
        }
    }

    public void d(cm1.l lVar) {
        cm1.l lVar2;
        if (this.f312724d == null || lVar == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f312724d.size(); i16++) {
            WeakReference weakReference = (WeakReference) this.f312724d.get(i16);
            if (weakReference != null && (lVar2 = (cm1.l) weakReference.get()) != null && lVar2.equals(lVar)) {
                this.f312724d.remove(weakReference);
                return;
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ShareCardBatchGetCardMgr", "scsmgr onSceneEnd, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 0 && i17 == 0) {
            s.e.a(n1Var);
            throw null;
        }
        m2.e("MicroMsg.ShareCardBatchGetCardMgr", "scsmgr onSceneEnd fail, stop batch get, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        s.e.a(n1Var);
        throw null;
    }
}
