package b25;

import com.tencent.mm.storage.i8;
import java.util.LinkedHashMap;
import java.util.Map;
import ph5.q0;
import qr.x0;

/* loaded from: classes3.dex */
public final class w implements l43.k, z15.l {

    /* renamed from: a */
    public final i8 f11436a;

    /* renamed from: b */
    public final v55.s f11437b;

    /* renamed from: c */
    public l43.v f11438c;

    public w(i8 msgInfo, v55.s fileDescriptor) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(fileDescriptor, "fileDescriptor");
        this.f11436a = msgInfo;
        this.f11437b = fileDescriptor;
        this.f11438c = l43.v.f295722d;
    }

    @Override // l43.k
    public d53.c a() {
        String id6 = getId();
        String strC = e().a(q43.l.f333084f).c();
        if (strC == null) {
            strC = "";
        }
        return new d53.c(id6, strC, f(), null, 0L, false, 40, null);
    }

    @Override // l43.k
    public void b(l43.v level) {
        kotlin.jvm.internal.o.g(level, "level");
        this.f11438c = level;
    }

    @Override // z15.l
    public i8 c() {
        return this.f11436a;
    }

    @Override // l43.k
    public b53.i d() {
        return null;
    }

    @Override // l43.k
    public q43.f e() {
        String mediaId = getId();
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        Map linkedHashMap = new LinkedHashMap();
        q43.l lVar = q43.l.f333084f;
        v55.w wVar = v55.w.f378983h;
        v55.s sVar = this.f11437b;
        linkedHashMap.put(lVar, v55.s.a(sVar, wVar, false, 2, null));
        q43.l lVar2 = q43.l.f333083e;
        linkedHashMap.put(lVar2, v55.s.a(sVar, v55.w.f378982g, false, 2, null));
        linkedHashMap.put(q43.l.f333086h, v55.s.a(sVar, v55.w.f378984i, false, 2, null));
        if ((60 & 1) != 0) {
            linkedHashMap = q0.f327432d;
        }
        Map map = linkedHashMap;
        String previewPath = (60 & 4) != 0 ? "" : null;
        String detectPath = (60 & 8) != 0 ? "" : null;
        q43.l detectType = (60 & 16) != 0 ? q43.l.f333082d : null;
        q43.a loadStrategy = (60 & 32) != 0 ? new q43.a() : null;
        kotlin.jvm.internal.o.g(previewPath, "previewPath");
        kotlin.jvm.internal.o.g(detectPath, "detectPath");
        kotlin.jvm.internal.o.g(detectType, "detectType");
        kotlin.jvm.internal.o.g(loadStrategy, "loadStrategy");
        q43.l lVar3 = u.f11434a[this.f11438c.ordinal()] == 1 ? lVar2 : lVar;
        q43.f fVar = new q43.f(map, mediaId, previewPath, detectPath, null, loadStrategy, 16, null);
        String str = (String) fVar.f333063a.get(lVar3);
        fVar.f333066d = str != null ? str : "";
        fVar.f333067e = lVar3;
        fVar.f333068f = new v(this);
        return fVar;
    }

    @Override // l43.k
    public String f() {
        int i16 = u.f11434a[this.f11438c.ordinal()];
        v55.s sVar = this.f11437b;
        return i16 == 1 ? v55.s.a(sVar, v55.w.f378989q, false, 2, null) : v55.s.a(sVar, v55.w.f378988p, false, 2, null);
    }

    public final e30.d g() {
        l30.c cVar = u.f11434a[this.f11438c.ordinal()] == 1 ? l30.c.f295462h : l30.c.f295461g;
        try {
            bv4.m mVarC = bv4.n0.c(x0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            return x0.Kf((x0) mVarC, this.f11436a, cVar, false, 4, null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // l43.k
    public String getId() {
        return String.valueOf(this.f11436a.getMsgId());
    }

    @Override // l43.k
    public l43.v getLevel() {
        return this.f11438c;
    }

    @Override // l43.k
    public l43.t getType() {
        return l43.t.f295719g;
    }

    public final e30.d h() {
        l30.c cVar = u.f11434a[this.f11438c.ordinal()] == 1 ? l30.c.f295464m : l30.c.f295463i;
        try {
            bv4.m mVarC = bv4.n0.c(x0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            return x0.Kf((x0) mVarC, this.f11436a, cVar, false, 4, null);
        } catch (Exception unused) {
            return null;
        }
    }
}
