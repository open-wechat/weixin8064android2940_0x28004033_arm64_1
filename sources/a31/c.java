package a31;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import es2.z;

/* loaded from: classes9.dex */
public class c extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f872n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f873o;

    public c(g gVar, String str) {
        this.f873o = gVar;
        this.f872n = str;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteWeAppTask";
    }

    @Override // fs2.c
    public boolean i() {
        String str = this.f872n;
        m2.j("MicroMsg.FTS.FTS5SearchWeAppLogic", "delete we app info id=%s", str);
        h hVar = this.f873o.f881f;
        int[] iArr = es2.d.f223657d;
        hVar.e0(iArr, str);
        ((d0) ((z) n0.c(z.class))).Ka(1).e0(iArr, str);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{id: %s}", this.f872n);
    }
}
