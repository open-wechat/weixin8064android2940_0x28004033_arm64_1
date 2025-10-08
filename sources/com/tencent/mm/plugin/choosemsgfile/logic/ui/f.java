package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class f implements eo1.a {

    /* renamed from: a */
    public final /* synthetic */ fo1.a f90151a;

    /* renamed from: b */
    public final /* synthetic */ h3 f90152b;

    /* renamed from: c */
    public final /* synthetic */ h f90153c;

    public f(h hVar, fo1.a aVar, h3 h3Var) {
        this.f90153c = hVar;
        this.f90151a = aVar;
        this.f90152b = h3Var;
    }

    @Override // eo1.a
    public void a(long j16, long j17) {
        Long lValueOf = Long.valueOf(j16);
        Long lValueOf2 = Long.valueOf(j17);
        fo1.a aVar = this.f90151a;
        m2.e("MicroMsg.ChooseMsgFileListUIController", "item:%s onDownloadProgress offset:%d totalLen:%d", aVar, lValueOf, lValueOf2);
        synchronized (aVar) {
            aVar.f232277e = 2;
            aVar.f232275c = j16;
            aVar.f232276d = j17;
        }
        h3 h3Var = this.f90152b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.r) h3Var).f232317d.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }

    @Override // eo1.a
    public void b() {
        fo1.a aVar = this.f90151a;
        m2.e("MicroMsg.ChooseMsgFileListUIController", "item:%s onExpireFail", aVar);
        l.a(this.f90153c.f90155a).f(aVar.f());
        synchronized (aVar) {
            aVar.f232277e = 4;
        }
        h3 h3Var = this.f90152b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.r) h3Var).f232317d.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }

    @Override // eo1.a
    public void c() {
        fo1.a aVar = this.f90151a;
        m2.e("MicroMsg.ChooseMsgFileListUIController", "item:%s onDownloadFails", aVar);
        l.a(this.f90153c.f90155a).f(aVar.f());
        synchronized (aVar) {
            aVar.f232277e = 5;
        }
        h3 h3Var = this.f90152b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.r) h3Var).f232317d.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }

    @Override // eo1.a
    public void d(MsgFile msgFile) {
        fo1.a aVar = this.f90151a;
        m2.j("MicroMsg.ChooseMsgFileListUIController", "item:%s onDownloadSuccess msgFile:%s", aVar, msgFile);
        h hVar = this.f90153c;
        l.a(hVar.f90155a).f(aVar.f());
        go1.b bVarA = l.a(hVar.f90155a);
        long jF = aVar.f();
        fo1.a aVar2 = this.f90151a;
        bVarA.d(jF, msgFile, aVar2, hVar.f90155a.f90163d.f90143e.indexOf(aVar2));
        if (l.a(hVar.f90155a).c()) {
            x3.h(new e(this));
        }
        hVar.f90155a.f90147b.m2();
        synchronized (aVar) {
            aVar.f232277e = 3;
        }
        h3 h3Var = this.f90152b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar3 = (fo1.a) ((fo1.r) h3Var).f232317d.getTag();
        if (aVar3.equals(aVar)) {
            aVar3.l(h3Var);
        }
    }

    @Override // eo1.a
    public void e() {
        fo1.a aVar = this.f90151a;
        m2.j("MicroMsg.ChooseMsgFileListUIController", "item:%s onDownloadPause", aVar);
        l.a(this.f90153c.f90155a).f(aVar.f());
        synchronized (aVar) {
            aVar.f232277e = 0;
        }
        h3 h3Var = this.f90152b;
        if (h3Var == null) {
            return;
        }
        fo1.a aVar2 = (fo1.a) ((fo1.r) h3Var).f232317d.getTag();
        if (aVar2.equals(aVar)) {
            aVar2.l(h3Var);
        }
    }
}
