package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class n implements eo1.a {

    /* renamed from: a */
    public final /* synthetic */ fo1.a f90167a;

    /* renamed from: b */
    public final /* synthetic */ h3 f90168b;

    /* renamed from: c */
    public final /* synthetic */ p f90169c;

    public n(p pVar, fo1.a aVar, h3 h3Var) {
        this.f90169c = pVar;
        this.f90167a = aVar;
        this.f90168b = h3Var;
    }

    @Override // eo1.a
    public void a(long j16, long j17) {
        Long lValueOf = Long.valueOf(j16);
        Long lValueOf2 = Long.valueOf(j17);
        fo1.a aVar = this.f90167a;
        m2.e("MicroMsg.ChooseMsgFileUIController", "item:%s onDownloadProgress offset:%d totalLen:%d", aVar, lValueOf, lValueOf2);
        synchronized (aVar) {
            aVar.f232277e = 2;
            aVar.f232275c = j16;
            aVar.f232276d = j17;
        }
        h3 h3Var = this.f90168b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.o) h3Var).f232304e.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }

    @Override // eo1.a
    public void b() {
        fo1.a aVar = this.f90167a;
        m2.e("MicroMsg.ChooseMsgFileUIController", "item:%s onExpireFail", aVar);
        u.a(this.f90169c.f90171a).f(aVar.f());
        synchronized (aVar) {
            aVar.f232277e = 4;
        }
        h3 h3Var = this.f90168b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.o) h3Var).f232304e.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }

    @Override // eo1.a
    public void c() {
        fo1.a aVar = this.f90167a;
        m2.e("MicroMsg.ChooseMsgFileUIController", "item:%s onDownloadFails", aVar);
        u.a(this.f90169c.f90171a).f(aVar.f());
        synchronized (aVar) {
            aVar.f232277e = 5;
        }
        h3 h3Var = this.f90168b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.o) h3Var).f232304e.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }

    @Override // eo1.a
    public void d(MsgFile msgFile) {
        fo1.a aVar = this.f90167a;
        m2.j("MicroMsg.ChooseMsgFileUIController", "item:%s onDownloadSuccess msgFile:%s", aVar, msgFile);
        p pVar = this.f90169c;
        u.a(pVar.f90171a).f(aVar.f());
        go1.b bVarA = u.a(pVar.f90171a);
        long jF = aVar.f();
        fo1.a aVar2 = this.f90167a;
        bVarA.d(jF, msgFile, aVar2, pVar.f90171a.f90180d.f90143e.indexOf(aVar2));
        if (u.a(pVar.f90171a).c()) {
            x3.h(new m(this));
        }
        pVar.f90171a.f90147b.m2();
        synchronized (aVar) {
            aVar.f232277e = 3;
        }
        h3 h3Var = this.f90168b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar3 = (fo1.a) ((fo1.o) h3Var).f232304e.getTag();
        if (aVar3.equals(aVar)) {
            aVar3.l(h3Var);
        }
    }

    @Override // eo1.a
    public void e() {
        fo1.a aVar = this.f90167a;
        m2.j("MicroMsg.ChooseMsgFileUIController", "item:%s onDownloadPause", aVar);
        u.a(this.f90169c.f90171a).f(aVar.f());
        synchronized (aVar) {
            aVar.f232277e = 0;
        }
        h3 h3Var = this.f90168b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.o) h3Var).f232304e.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }
}
