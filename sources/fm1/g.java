package fm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;

/* loaded from: classes13.dex */
public class g implements com.tencent.mm.modelbase.u0 {

    /* renamed from: g, reason: collision with root package name */
    public int f231668g;

    /* renamed from: h, reason: collision with root package name */
    public int f231669h;

    /* renamed from: i, reason: collision with root package name */
    public int f231670i;

    /* renamed from: m, reason: collision with root package name */
    public int f231671m;

    /* renamed from: d, reason: collision with root package name */
    public List f231665d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public String f231666e = "";

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f231667f = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final int f231672n = 60;

    /* renamed from: o, reason: collision with root package name */
    public boolean f231673o = false;

    /* renamed from: p, reason: collision with root package name */
    public final e4 f231674p = new e4(new d(this), false);

    /* renamed from: q, reason: collision with root package name */
    public final e4 f231675q = new e4(new e(this), false);

    public void a(String str) {
        if (this.f231673o) {
            m2.e("MicroMsg.CardCodeMgr", "doGetCardCodes(), is doing get codes", null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.CardCodeMgr", "doGetCardCodes(), mCardId is empty!", null);
            return;
        }
        m2.j("MicroMsg.CardCodeMgr", "doGetCardCodes() do get codes, card id " + str, null);
        this.f231673o = true;
        this.f231666e = str;
        j1.n().f345592b.g(new gm1.j0(str));
    }

    public String b() {
        LinkedList linkedList = this.f231667f;
        if (linkedList == null || linkedList.size() == 0) {
            m2.e("MicroMsg.CardCodeMgr", "getCode, codes is empty", null);
            return "";
        }
        if (this.f231668g >= linkedList.size()) {
            m2.e("MicroMsg.CardCodeMgr", "getCode, all codes has show! ", null);
            a(this.f231666e);
            return "";
        }
        if (this.f231670i >= linkedList.size() - this.f231668g) {
            m2.j("MicroMsg.CardCodeMgr", "do request code, because the request_count >= than (codes.size() - show_count)", null);
            a(this.f231666e);
        }
        m2.j("MicroMsg.CardCodeMgr", "getCode, show_count:" + this.f231668g + " request_count:" + this.f231670i + " codes size:" + linkedList.size(), null);
        int i16 = this.f231668g;
        this.f231668g = i16 + 1;
        return (String) linkedList.get(i16);
    }

    public boolean c() {
        LinkedList linkedList = this.f231667f;
        if (linkedList == null || linkedList.size() == 0) {
            m2.e("MicroMsg.CardCodeMgr", "getCode, codes is empty", null);
            return true;
        }
        if (this.f231668g < linkedList.size()) {
            return false;
        }
        m2.e("MicroMsg.CardCodeMgr", "getCode, all codes has show! ", null);
        return true;
    }

    public void d() {
        f();
        m2.j("MicroMsg.CardCodeMgr", "startRefreshCodeTimer() refresh_interval:" + this.f231671m, null);
        int i16 = this.f231671m;
        e4 e4Var = this.f231675q;
        if (i16 > 0) {
            long j16 = i16 * 1000;
            e4Var.c(j16, j16);
            m2.j("MicroMsg.CardCodeMgr", "start refresh code timer!", null);
        } else {
            long j17 = this.f231672n * 1000;
            e4Var.c(j17, j17);
            m2.e("MicroMsg.CardCodeMgr", "not to start refresh code timer!", null);
        }
    }

    public void e() {
        m2.j("MicroMsg.CardCodeMgr", "stopRequestCodeTimer!", null);
        e4 e4Var = this.f231674p;
        if (!e4Var.e()) {
            e4Var.d();
        }
        m2.j("MicroMsg.CardCodeMgr", "startRequestCodeTimer() request_time:" + this.f231669h, null);
        if (this.f231669h <= 0 || TextUtils.isEmpty(this.f231666e)) {
            m2.e("MicroMsg.CardCodeMgr", "not to start request code timer!", null);
            return;
        }
        long j16 = this.f231669h * 1000;
        e4Var.c(j16, j16);
        m2.j("MicroMsg.CardCodeMgr", "start request code timer!", null);
    }

    public void f() {
        m2.j("MicroMsg.CardCodeMgr", "stopRefreshCodeTimer()!", null);
        e4 e4Var = this.f231675q;
        if (e4Var.e()) {
            return;
        }
        e4Var.d();
    }

    public void g(f fVar) {
        f fVar2;
        if (this.f231665d == null || fVar == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f231665d.size(); i16++) {
            WeakReference weakReference = (WeakReference) this.f231665d.get(i16);
            if (weakReference != null && (fVar2 = (f) weakReference.get()) != null && fVar2.equals(fVar)) {
                this.f231665d.remove(weakReference);
                return;
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        f fVar;
        f fVar2;
        m2.j("MicroMsg.CardCodeMgr", "onSceneEnd, errType = " + i16 + " errCode = " + i17, null);
        int i18 = 0;
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof gm1.j0) {
                this.f231673o = false;
                m2.e("MicroMsg.CardCodeMgr", "get codes failed  for card id " + this.f231666e, null);
                m2.j("MicroMsg.CardCodeMgr", "onFail()", null);
                if (this.f231665d == null) {
                    return;
                }
                while (i18 < ((ArrayList) this.f231665d).size()) {
                    WeakReference weakReference = (WeakReference) ((ArrayList) this.f231665d).get(i18);
                    if (weakReference != null && (fVar = (f) weakReference.get()) != null) {
                        fVar.j1(i17, str);
                    }
                    i18++;
                }
                return;
            }
            return;
        }
        if (n1Var instanceof gm1.j0) {
            this.f231673o = false;
            m2.e("MicroMsg.CardCodeMgr", "get codes success for card id " + this.f231666e, null);
            gm1.j0 j0Var = (gm1.j0) n1Var;
            this.f231669h = j0Var.f254441g;
            this.f231670i = j0Var.f254442h;
            this.f231671m = j0Var.f254443i;
            if (j0Var.f254440f != null) {
                LinkedList linkedList = this.f231667f;
                linkedList.clear();
                linkedList.addAll(j0Var.f254440f);
                this.f231668g = 0;
            }
            m2.j("MicroMsg.CardCodeMgr", "onSuccess()", null);
            if (this.f231665d != null) {
                while (i18 < ((ArrayList) this.f231665d).size()) {
                    WeakReference weakReference2 = (WeakReference) ((ArrayList) this.f231665d).get(i18);
                    if (weakReference2 != null && (fVar2 = (f) weakReference2.get()) != null) {
                        fVar2.onSuccess();
                    }
                    i18++;
                }
            }
            e();
            if (this.f231671m != 0) {
                d();
            }
        }
    }
}
