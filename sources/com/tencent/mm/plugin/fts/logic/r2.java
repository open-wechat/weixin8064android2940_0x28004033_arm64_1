package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class r2 {

    /* renamed from: a, reason: collision with root package name */
    public long f129405a;

    /* renamed from: b, reason: collision with root package name */
    public String f129406b;

    /* renamed from: c, reason: collision with root package name */
    public long f129407c;

    /* renamed from: d, reason: collision with root package name */
    public String f129408d;

    /* renamed from: e, reason: collision with root package name */
    public int f129409e;

    /* renamed from: f, reason: collision with root package name */
    public String f129410f;

    /* renamed from: g, reason: collision with root package name */
    public String f129411g;

    public r2(x2 x2Var, FTS5SearchServiceNotifyLogic$1 fTS5SearchServiceNotifyLogic$1) {
    }

    public void a() {
        if ("gh_3dfda90e39d6".equals(this.f129406b)) {
            this.f129409e = 57;
            String str = this.f129408d;
            this.f129410f = str;
            if (!x8.K0(str)) {
                mq4.u uVarA = mq4.u.a(this.f129410f);
                this.f129411g = uVarA.f306270a;
                StringBuilder sb6 = new StringBuilder();
                if (uVarA.f306271b == 0) {
                    sb6.append(uVarA.f306274e);
                    sb6.append(" ");
                    sb6.append(uVarA.f306272c);
                    sb6.append(" ");
                } else {
                    sb6.append(uVarA.f306273d);
                    sb6.append(" ");
                    if (!uVarA.f306276g) {
                        sb6.append(uVarA.f306274e);
                        sb6.append(" ");
                        sb6.append(uVarA.f306275f);
                        sb6.append(" ");
                    }
                    sb6.append(uVarA.f306278i);
                    sb6.append(" ");
                    sb6.append(uVarA.f306279j);
                    sb6.append(" ");
                    sb6.append(uVarA.f306280k);
                    sb6.append(" ");
                    List list = uVarA.f306281l;
                    if (list != null) {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            mq4.t tVar = (mq4.t) it.next();
                            tVar.getClass();
                            sb6.append(tVar.f306268b);
                            sb6.append(" ");
                        }
                    }
                }
                this.f129410f = sb6.toString();
            }
        } else {
            this.f129406b = "notifymessage";
            this.f129409e = 56;
            String str2 = this.f129408d;
            this.f129410f = str2;
            this.f129411g = w2.a(str2).f129483a;
            if (!x8.K0(this.f129410f)) {
                w2 w2VarA = w2.a(this.f129410f);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(w2VarA.f129484b);
                sb7.append(" ");
                List list2 = w2VarA.f129485c;
                if (list2 != null) {
                    Iterator it5 = ((ArrayList) list2).iterator();
                    while (it5.hasNext()) {
                        sb7.append(((v2) it5.next()).f129478a);
                        sb7.append(" ");
                    }
                }
                this.f129410f = sb7.toString();
            }
        }
        this.f129408d = null;
    }
}
