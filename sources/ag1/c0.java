package ag1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;
import java.util.Vector;
import nt0.x1;
import p53.u0;

/* loaded from: classes14.dex */
public class c0 {

    /* renamed from: a */
    public final s f2989a;

    /* renamed from: b */
    public final String f2990b;

    /* renamed from: c */
    public final String f2991c;

    /* renamed from: d */
    public final String f2992d;

    /* renamed from: e */
    public final int f2993e;

    /* renamed from: f */
    public long f2994f = 0;

    /* renamed from: g */
    public long f2995g = 0;

    /* renamed from: h */
    public String f2996h = "";

    /* renamed from: i */
    public Vector f2997i = new Vector();

    /* renamed from: j */
    public final e3 f2998j = new e3(true);

    /* renamed from: k */
    public final long f2999k = qy1.d.g().i("clicfg_backup_send_cache_size", 31457280, false, true);

    /* renamed from: l */
    public final hg1.e0 f3000l = new d0(this);

    public c0(s sVar, zf1.h hVar) {
        String strC;
        this.f2990b = "";
        this.f2989a = sVar;
        String str = hVar.f444551a;
        this.f2991c = str;
        int i16 = hVar.f444554d;
        this.f2993e = i16;
        if (d3.E4(str)) {
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            strC = x1.d(str, str);
        } else {
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            strC = x1.c(str);
        }
        this.f2992d = strC;
        if (x8.K0(strC)) {
            Object[] objArr = new Object[2];
            objArr[0] = strC == null ? "" : strC;
            objArr[1] = str;
            m2.e("", "TagProcessor nickName is NullOrNil! nickName:%s, talker:%s", objArr);
            this.f2992d = str;
        }
        String str2 = "MicroMsg.BackupPackAndSend.tag." + i16 + "." + this.f2992d;
        this.f2990b = str2;
        m2.j(str2, "initTagNow [%d,%s,%s] [%s]", Integer.valueOf(i16), this.f2992d, str, c4.a());
    }

    public void a() {
        StringBuilder sb6 = new StringBuilder("MSG_");
        sb6.append(this.f2997i.size());
        sb6.append("_");
        sb6.append(this.f2991c);
        sb6.append("_");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        this.f2996h = sb6.toString();
        m2.j(this.f2990b, "chatMsgList:%d", Integer.valueOf(this.f2997i.size()));
        hg1.e0 e0Var = this.f3000l;
        e0 e0Var2 = new e0(this);
        String str = this.f2996h;
        LinkedList linkedList = new LinkedList(this.f2997i);
        byte[] bArr = this.f2989a.f3062d.f444538f;
        int i16 = hg1.a0.A;
        s.f3056r.a(new hg1.c0(e0Var2, linkedList, e0Var, str, bArr), linkedList.size() * 10240);
        this.f2997i = new Vector();
    }

    public void b(b0 b0Var) {
        if (this.f2997i.size() > 0) {
            a();
        }
        String str = this.f2996h;
        String str2 = this.f2990b;
        final a0 a0Var = new a0(str2, this.f2989a, this.f2991c, this.f2993e, this.f2994f, this.f2995g, str, this.f2992d, b0Var);
        this.f2995g = 0L;
        this.f2994f = 0L;
        r rVar = s.f3056r;
        m2.j(str2, "setTagEnd tagTextClientId:%s, index:%d", str, Long.valueOf(rVar.f3046b.get()));
        rVar.a(new q(new Runnable() { // from class: ag1.c0$$a
            @Override // java.lang.Runnable
            public final void run() {
                a0Var.run();
            }
        }), 0L);
    }

    public String toString() {
        return this.f2990b;
    }
}
