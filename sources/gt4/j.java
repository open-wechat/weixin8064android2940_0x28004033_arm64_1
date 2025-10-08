package gt4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class j extends Handler {

    /* renamed from: q */
    public static final Object f255839q = new Object();

    /* renamed from: a */
    public boolean f255840a;

    /* renamed from: b */
    public boolean f255841b;

    /* renamed from: c */
    public Message f255842c;

    /* renamed from: d */
    public final f f255843d;

    /* renamed from: e */
    public boolean f255844e;

    /* renamed from: f */
    public i[] f255845f;

    /* renamed from: g */
    public int f255846g;

    /* renamed from: h */
    public i[] f255847h;

    /* renamed from: i */
    public int f255848i;

    /* renamed from: j */
    public final g f255849j;

    /* renamed from: k */
    public final h f255850k;

    /* renamed from: l */
    public k f255851l;

    /* renamed from: m */
    public final HashMap f255852m;

    /* renamed from: n */
    public c f255853n;

    /* renamed from: o */
    public c f255854o;

    /* renamed from: p */
    public final ArrayList f255855p;

    public j(Looper looper, k kVar, d dVar) {
        super(looper);
        this.f255840a = false;
        this.f255841b = false;
        this.f255843d = new f(null);
        this.f255846g = -1;
        g gVar = new g(this, null);
        this.f255849j = gVar;
        h hVar = new h(this, null);
        this.f255850k = hVar;
        this.f255852m = new HashMap();
        this.f255855p = new ArrayList();
        this.f255851l = kVar;
        a(gVar, null);
        a(hVar, null);
    }

    public final i a(c cVar, c cVar2) {
        i iVarA;
        if (this.f255841b) {
            k kVar = this.f255851l;
            StringBuilder sb6 = new StringBuilder("addStateInternal: E state=");
            sb6.append(cVar.getName());
            sb6.append(",parent=");
            sb6.append(cVar2 == null ? "" : cVar2.getName());
            kVar.e(sb6.toString());
        }
        HashMap map = this.f255852m;
        if (cVar2 != null) {
            iVarA = (i) map.get(cVar2);
            if (iVarA == null) {
                iVarA = a(cVar2, null);
            }
        } else {
            iVarA = null;
        }
        i iVar = (i) map.get(cVar);
        if (iVar == null) {
            iVar = new i(this, null);
            map.put(cVar, iVar);
        }
        i iVar2 = iVar.f255837b;
        if (iVar2 != null && iVar2 != iVarA) {
            throw new RuntimeException("state already added");
        }
        iVar.f255836a = cVar;
        iVar.f255837b = iVarA;
        iVar.f255838c = false;
        if (this.f255841b) {
            this.f255851l.e("addStateInternal: X stateInfo: " + iVar);
        }
        return iVar;
    }

    public final void b(int i16) {
        while (i16 <= this.f255846g) {
            if (this.f255841b) {
                this.f255851l.e("invokeEnterMethods: " + this.f255845f[i16].f255836a.getName());
            }
            this.f255845f[i16].f255836a.a();
            this.f255845f[i16].f255838c = true;
            i16++;
        }
    }

    public final int c() {
        int i16 = this.f255846g + 1;
        int i17 = i16;
        for (int i18 = this.f255848i - 1; i18 >= 0; i18--) {
            if (this.f255841b) {
                this.f255851l.e("moveTempStackToStateStack: i=" + i18 + ",j=" + i17);
            }
            this.f255845f[i17] = this.f255847h[i18];
            i17++;
        }
        this.f255846g = i17 - 1;
        if (this.f255841b) {
            this.f255851l.e("moveTempStackToStateStack: X mStateStackTop=" + this.f255846g + ",startingIndex=" + i16 + ",Top=" + this.f255845f[this.f255846g].f255836a.getName());
        }
        return i16;
    }

    public final void d(a aVar) {
        this.f255854o = (c) aVar;
        if (this.f255841b) {
            this.f255851l.e("transitionTo: destState=" + this.f255854o.getName());
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        c cVar;
        k kVar;
        i iVar;
        if (this.f255840a) {
            return;
        }
        if (this.f255841b) {
            this.f255851l.e("handleMessage: E msg.what=" + message.what);
        }
        this.f255842c = message;
        boolean z16 = this.f255844e;
        if (z16) {
            i iVar2 = this.f255845f[this.f255846g];
            if (this.f255841b) {
                this.f255851l.e("processMsg: " + iVar2.f255836a.getName());
            }
            if (message.what == -1 && message.obj == f255839q) {
                d(this.f255850k);
            } else {
                while (true) {
                    if (iVar2.f255836a.c(message)) {
                        break;
                    }
                    iVar2 = iVar2.f255837b;
                    if (iVar2 == null) {
                        this.f255851l.q(message);
                        break;
                    } else if (this.f255841b) {
                        this.f255851l.e("processMsg: " + iVar2.f255836a.getName());
                    }
                }
            }
            cVar = iVar2 != null ? iVar2.f255836a : null;
        } else {
            if (z16 || message.what != -2 || message.obj != f255839q) {
                throw new RuntimeException("StateMachine.handleMessage: The start method not called, received msg: " + message);
            }
            this.f255844e = true;
            b(0);
            cVar = null;
        }
        c cVar2 = this.f255845f[this.f255846g].f255836a;
        boolean z17 = this.f255851l.j(this.f255842c) && message.obj != f255839q;
        synchronized (this.f255843d) {
        }
        if (z17) {
            f fVar = this.f255843d;
            k kVar2 = this.f255851l;
            Message message2 = this.f255842c;
            kVar2.getClass();
            c cVar3 = this.f255854o;
            synchronized (fVar) {
                if (fVar.f255832a.size() < fVar.f255833b) {
                    fVar.f255832a.add(new e(kVar2, message2, "", cVar, cVar2, cVar3));
                } else {
                    e eVar = (e) fVar.f255832a.get(fVar.f255834c);
                    int i16 = fVar.f255834c + 1;
                    fVar.f255834c = i16;
                    if (i16 >= fVar.f255833b) {
                        fVar.f255834c = 0;
                    }
                    eVar.f255825a = kVar2;
                    eVar.f255826b = System.currentTimeMillis();
                    eVar.f255827c = message2 != null ? message2.what : 0;
                    eVar.f255828d = "";
                    eVar.f255829e = cVar;
                    eVar.f255830f = cVar2;
                    eVar.f255831g = cVar3;
                }
            }
        }
        c cVar4 = this.f255854o;
        if (cVar4 != null) {
            while (true) {
                if (this.f255841b) {
                    this.f255851l.e("handleMessage: new destination call exit/enter");
                }
                this.f255848i = 0;
                i iVar3 = (i) this.f255852m.get(cVar4);
                do {
                    i[] iVarArr = this.f255847h;
                    int i17 = this.f255848i;
                    this.f255848i = i17 + 1;
                    iVarArr[i17] = iVar3;
                    iVar3 = iVar3.f255837b;
                    if (iVar3 == null) {
                        break;
                    }
                } while (!iVar3.f255838c);
                if (this.f255841b) {
                    this.f255851l.e("setupTempStateStackWithStatesToEnter: X mTempStateStackCount=" + this.f255848i + ",curStateInfo: " + iVar3);
                }
                while (true) {
                    int i18 = this.f255846g;
                    if (i18 < 0 || (iVar = this.f255845f[i18]) == iVar3) {
                        break;
                    }
                    c cVar5 = iVar.f255836a;
                    if (this.f255841b) {
                        this.f255851l.e("invokeExitMethods: " + cVar5.getName());
                    }
                    cVar5.b();
                    i[] iVarArr2 = this.f255845f;
                    int i19 = this.f255846g;
                    iVarArr2[i19].f255838c = false;
                    this.f255846g = i19 - 1;
                }
                b(c());
                ArrayList arrayList = this.f255855p;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    Message message3 = (Message) arrayList.get(size);
                    if (this.f255841b) {
                        this.f255851l.e("moveDeferredMessageAtFrontOfQueue; what=" + message3.what);
                    }
                    sendMessageAtFrontOfQueue(message3);
                }
                arrayList.clear();
                c cVar6 = this.f255854o;
                if (cVar4 == cVar6) {
                    break;
                } else {
                    cVar4 = cVar6;
                }
            }
            this.f255854o = null;
        }
        if (cVar4 != null) {
            if (cVar4 == this.f255850k) {
                this.f255851l.g();
                if (this.f255851l.f255858f != null) {
                    getLooper().quit();
                    this.f255851l.f255858f = null;
                }
                removeCallbacksAndMessages(null);
                this.f255851l.f255857e = null;
                this.f255851l = null;
                this.f255842c = null;
                f fVar2 = this.f255843d;
                synchronized (fVar2) {
                    fVar2.f255832a.clear();
                }
                this.f255845f = null;
                this.f255847h = null;
                this.f255852m.clear();
                this.f255853n = null;
                this.f255854o = null;
                this.f255855p.clear();
                this.f255840a = true;
            } else if (cVar4 == this.f255849j) {
                this.f255851l.getClass();
            }
        }
        if (!this.f255841b || (kVar = this.f255851l) == null) {
            return;
        }
        kVar.e("handleMessage: X");
    }
}
