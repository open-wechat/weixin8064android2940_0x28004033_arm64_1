package f22;

import androidx.lifecycle.c1;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d05.u;
import dl2.t;
import dz0.w6;
import fk2.f3;
import g32.l1;
import hi2.z;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.d0;
import qp2.j;
import to2.d2;
import wq4.al2;
import wq4.d51;
import wq4.vr2;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class a extends hi2.c {

    /* renamed from: e */
    public final int f225713e;

    /* renamed from: f */
    public final long f225714f;

    /* renamed from: g */
    public final Long f225715g;

    /* renamed from: h */
    public final String f225716h;

    /* renamed from: i */
    public final int f225717i;

    /* renamed from: m */
    public final al2 f225718m;

    /* renamed from: n */
    public final String f225719n;

    /* renamed from: o */
    public final String f225720o;

    /* renamed from: p */
    public final int f225721p;

    /* renamed from: q */
    public final ws3 f225722q;

    /* renamed from: r */
    public final d2 f225723r;

    public a(int i16, long j16, Long l16, String str, int i17, g gVar, al2 al2Var, String str2, String key, int i18, ws3 ws3Var) {
        o.g(key, "key");
        this.f225713e = i16;
        this.f225714f = j16;
        this.f225715g = l16;
        this.f225716h = str;
        this.f225717i = i17;
        this.f225718m = al2Var;
        this.f225719n = str2;
        this.f225720o = key;
        this.f225721p = i18;
        this.f225722q = ws3Var;
        c1 c1VarA = u.f207372a.e(w6.class).a(d2.class);
        o.f(c1VarA, "get(...)");
        this.f225723r = (d2) c1VarA;
        this.f261782d = gVar;
    }

    @Override // hi2.c
    public hi2.a f(f fVar) {
        d51 resp = (d51) fVar;
        o.g(resp, "resp");
        boolean z16 = this.f261782d == null;
        this.f261782d = resp.getByteString(2);
        LinkedList<FinderObject> list = resp.getList(1);
        o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (FinderObject finderObject : list) {
            m mVarC = n0.c(f3.class);
            o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            o.d(finderObject);
            al2 al2Var = this.f225718m;
            f3Var.se(finderObject, al2Var != null ? al2Var.getInteger(5) : 0, null);
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 64);
            FinderTopicFeedUI.F.put(Long.valueOf(finderItemA.getId()), finderItemA);
            arrayList.add(t.f214868a.p(finderItemA));
        }
        m2.j("Finder.ActivityCgiSource", "handleResp incrementList:" + arrayList + ", innerTabType: " + this.f225717i + ", mediaTabType: " + this.f225721p, null);
        g gVar = this.f261782d;
        b bVar = new b(arrayList, gVar == null, gVar);
        bVar.f225724k = (vr2) resp.getCustom(5);
        bVar.f261751i = resp.getInteger(3);
        if (z16) {
            String str = this.f225720o;
            if (!x8.K0(str)) {
                this.f225723r.B3(str, arrayList, (vr2) resp.getCustom(5));
            }
        }
        return bVar;
    }

    @Override // hi2.c, hi2.a0, iq1.m
    /* renamed from: getKey */
    public z getF116354h() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f225717i);
        sb6.append('_');
        sb6.append(this.f225721p);
        return new z(sb6.toString());
    }

    @Override // hi2.c
    public j h() {
        return new l1(this.f225713e, this.f225714f, this.f225715g, this.f225716h, this.f225717i, this.f261782d, this.f225718m, this.f225719n, this.f225721p, this.f225722q);
    }
}
