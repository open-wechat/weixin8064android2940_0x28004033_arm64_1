package gt2;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import ft2.n2;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;

/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f255749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f255750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f255751f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f255752g;

    public d(n nVar, e eVar, long j16, s sVar) {
        this.f255749d = nVar;
        this.f255750e = eVar;
        this.f255751f = j16;
        this.f255752g = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar;
        String strA;
        List list;
        boolean z16;
        LinkedList linkedListF;
        o oVar;
        o oVar2;
        if (this.f255749d.f255809e) {
            m2.j(this.f255750e.f255753a, "start: skip, controller[" + this.f255749d.hashCode() + "] isCancelled", null);
            return;
        }
        try {
            this.f255750e.e("\u3010start\u3011run start", this.f255751f);
            strA = this.f255752g.f255814c.a();
            list = (List) ((HashMap) this.f255750e.f255757e).get(strA);
            z16 = true;
            if (list != null && this.f255749d.f255806b != null) {
                this.f255750e.e("\u3010start\u3011Post data with cache in ", this.f255751f);
                this.f255749d.b(list, true);
            }
            n nVar = this.f255749d;
            if (nVar.f255806b != null && (oVar2 = nVar.f255806b) != null) {
                oVar2.c();
            }
            e.b(this.f255750e, this.f255749d, this.f255752g);
            e eVar2 = this.f255750e;
            eVar2.getClass();
            Uri uri = n2.f233458e;
            linkedListF = ft2.m2.f233455a.f();
            m2.j(eVar2.f255753a, "loadPrivateAlbumData: " + linkedListF.size(), null);
            this.f255750e.getClass();
        } catch (Throwable th6) {
            try {
                m2.n(this.f255750e.f255753a, th6, "start err!", new Object[0]);
                this.f255749d.getClass();
                eVar = this.f255750e;
            } finally {
                this.f255749d.getClass();
                m2.j(this.f255750e.f255753a, "\u3010start\u3011runnable end", null);
            }
        }
        if (this.f255749d.f255809e) {
            m2.j(this.f255750e.f255753a, "\u3010start\u3011: skip post data", null);
            return;
        }
        if (list == null || this.f255749d.f255806b != null || this.f255749d.f255807c != null) {
            if (list == null) {
                e eVar3 = this.f255750e;
                s sVar = this.f255752g;
                List listF = eVar3.f(sVar.f255812a, sVar.f255813b, n0.T0(linkedListF), this.f255749d);
                if (this.f255749d.f255809e) {
                    m2.j(this.f255750e.f255753a, "\u3010start\u3011: skip notifyPostDataFinish data", null);
                    return;
                }
                this.f255750e.e("\u3010start\u3011Post new data in ", this.f255751f);
                ((HashMap) this.f255750e.f255757e).put(strA, listF);
                n nVar2 = this.f255749d;
                if (this.f255750e.f255762j) {
                    z16 = false;
                }
                nVar2.b(listF, z16);
                n nVar3 = this.f255749d;
                if (nVar3.f255806b != null && (oVar = nVar3.f255806b) != null) {
                    oVar.a();
                }
            } else {
                m2.j(this.f255750e.f255753a, "\u3010start\u3011No data changed", null);
            }
        }
        this.f255752g.f255812a.getClass();
        if (!this.f255750e.f255754b && !this.f255749d.f255809e) {
            e eVar4 = this.f255750e;
            n nVar4 = this.f255749d;
            s sVar2 = this.f255752g;
            e.a(eVar4, nVar4, sVar2.f255812a, sVar2.f255813b, this.f255751f);
        }
        this.f255749d.getClass();
        eVar = this.f255750e;
        m2.j(eVar.f255753a, "\u3010start\u3011runnable end", null);
    }
}
