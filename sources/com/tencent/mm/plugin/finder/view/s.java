package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.al2;
import wq4.u06;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes9.dex */
public abstract class s extends y45.r {

    /* renamed from: o */
    public static final HashMap f124963o;

    /* renamed from: e */
    public final Context f124964e;

    /* renamed from: f */
    public final FinderObject f124965f;

    /* renamed from: g */
    public final e64.t f124966g;

    /* renamed from: h */
    public y45.q f124967h;

    /* renamed from: i */
    public boolean f124968i;

    /* renamed from: m */
    public final c65.c f124969m;

    /* renamed from: n */
    public p f124970n;

    static {
        new o(null);
        f124963o = new HashMap();
    }

    public s(Context context, FinderObject finderObject, e64.t pullDownParam) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(pullDownParam, "pullDownParam");
        this.f124964e = context;
        this.f124965f = finderObject;
        this.f124966g = pullDownParam;
        c65.c cVar = new c65.c();
        this.f124969m = cVar;
        cVar.keep(n.f124656d);
    }

    @Override // y45.r
    public void f() {
        p pVar;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        this.f429916d = false;
        p pVar2 = this.f124970n;
        if (pVar2 != null) {
            y80.e eVar = (y80.e) ((z80.e) bv4.n0.c(z80.e.class));
            Context context = this.f124964e;
            e64.p0 p0Var = (e64.p0) eVar.ya(context, 9, e64.p0.class);
            al2 al2Var = new al2();
            if (p0Var != null) {
                al2Var.set(1, p0Var.f219286d);
                al2Var.set(5, 106);
            }
            long jC = nt0.kc.c();
            kotlin.jvm.internal.o.g(context, "context");
            FinderObject feed = this.f124965f;
            kotlin.jvm.internal.o.g(feed, "feed");
            u06 u06Var = new u06();
            u06Var.set(0, Long.valueOf(feed.getId()));
            u06Var.set(4, feed.getObjectNonceId());
            u06Var.set(2, new xj6());
            u06Var.set(3, new yq4());
            FinderObjectDesc objectDesc = feed.getObjectDesc();
            u06Var.set(13, Integer.valueOf(objectDesc != null ? objectDesc.getMediaType() : 0));
            String username = feed.getUsername();
            if (username == null) {
                username = "";
            }
            u06Var.set(5, username);
            long j16 = pVar2.f124777a;
            u06Var.set(6, Long.valueOf(j16));
            String sessionBuffer = feed.getSessionBuffer();
            u06Var.set(8, sessionBuffer != null ? sessionBuffer : "");
            u06Var.set(16, Long.valueOf(j16));
            xj6 xj6Var = (xj6) u06Var.getCustom(2);
            if (xj6Var != null) {
                FinderObjectDesc objectDesc2 = feed.getObjectDesc();
                xj6Var.set(0, Integer.valueOf((objectDesc2 == null || (media = objectDesc2.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) ? 0 : finderMedia.getVideoDuration()));
                long j17 = jC - j16;
                pVar = pVar2;
                xj6Var.set(1, Integer.valueOf((int) (j17 / 1000)));
                xj6Var.set(2, Long.valueOf(j17));
                xj6Var.set(3, Long.valueOf(xj6Var.getLong(2)));
                xj6Var.set(4, Long.valueOf(xj6Var.getLong(2)));
                xj6Var.set(5, Long.valueOf(xj6Var.getLong(2)));
                xj6Var.set(6, Long.valueOf(j16));
                xj6Var.set(7, Long.valueOf(jC));
            } else {
                pVar = pVar2;
            }
            yq4 yq4Var = (yq4) u06Var.getCustom(3);
            if (yq4Var != null) {
                yq4Var.set(1, 0);
                xj6 xj6Var2 = (xj6) u06Var.getCustom(2);
                yq4Var.set(2, Integer.valueOf(xj6Var2 != null ? xj6Var2.getInteger(1) : 0));
                yq4Var.set(14, 0);
                yq4Var.set(3, Integer.valueOf(pVar.f124778b));
            }
            fk2.d4.f230249p0.c(u06Var, getTag());
            LinkedList linkedList = new LinkedList();
            linkedList.add(u06Var);
            fk2.k4.f230413a.b(linkedList, al2Var, 0);
            fk2.l0.b(fk2.o0.f230513q, al2Var, feed.getId(), 20, String.valueOf(jC - j16), 0L, null, null, null, 240, null);
        }
    }

    @Override // y45.r
    public void k(y45.q qVar) {
        this.f124967h = qVar;
    }

    public void l() {
        if (this.f124968i) {
            return;
        }
        this.f124968i = true;
        com.tencent.mm.sdk.platformtools.m2.j(getTag(), "checkFeedValidFromServer...", null);
        FinderObject finderObject = this.f124965f;
        g32.w3 w3Var = new g32.w3(finderObject.getId(), finderObject.getObjectNonceId(), 106, 2, "", true, null, null, 0L, null, false, false, null, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
        w3Var.f338752p = false;
        w3Var.j().s(new r(this)).m(this.f124969m);
    }

    public abstract void m(boolean z16);

    public final boolean n() {
        Boolean bool = (Boolean) f124963o.get(Long.valueOf(this.f124965f.getId()));
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void o(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        com.tencent.mm.sdk.platformtools.m2.j(getTag(), "resetFinderObject: ", null);
        String strEncodeToString = Base64.encodeToString(finderObject.toByteArray(), 0);
        y45.q qVar = this.f124967h;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(strEncodeToString);
            r54.x0 x0Var = (r54.x0) qVar;
            e64.o0 o0Var = x0Var.f342607a;
            LinkedList jumpInfos = o0Var.f219266g;
            kotlin.jvm.internal.o.f(jumpInfos, "jumpInfos");
            e64.j0 j0VarA = h64.a1.a(jumpInfos);
            String str = j0VarA != null ? j0VarA.f219189d : null;
            if (str == null) {
                str = "";
            }
            StringBuilder sb6 = new StringBuilder("onResetBusiBuf: jumpType:");
            sb6.append(str);
            sb6.append(" customParts:");
            s44.o0 o0Var2 = x0Var.f342608b;
            sb6.append(o0Var2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", sb6.toString(), null);
            if (s44.e.d(str) && !com.tencent.mm.sdk.platformtools.x8.K0(strEncodeToString)) {
                LinkedList jumpInfos2 = o0Var.f219266g;
                kotlin.jvm.internal.o.f(jumpInfos2, "jumpInfos");
                e64.j0 j0VarA2 = h64.a1.a(jumpInfos2);
                if (s44.e.d(j0VarA2 != null ? j0VarA2.f219189d : null)) {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(j0VarA2 != null ? j0VarA2.f219191f : null)) {
                        LinkedList jumpInfos3 = o0Var.f219266g;
                        kotlin.jvm.internal.o.f(jumpInfos3, "jumpInfos");
                        e64.j0 j0VarA3 = h64.a1.a(jumpInfos3);
                        if (j0VarA3 != null) {
                            j0VarA3.f219191f = strEncodeToString;
                        }
                    }
                }
                LinkedList jumps = o0Var.f219271o.f219052m;
                kotlin.jvm.internal.o.f(jumps, "jumps");
                e64.j0 j0VarA4 = h64.a1.a(jumps);
                if (s44.e.d(j0VarA4 != null ? j0VarA4.f219189d : null)) {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(j0VarA4 != null ? j0VarA4.f219191f : null)) {
                        LinkedList jumps2 = o0Var.f219271o.f219052m;
                        kotlin.jvm.internal.o.f(jumps2, "jumps");
                        e64.j0 j0VarA5 = h64.a1.a(jumps2);
                        if (j0VarA5 != null) {
                            j0VarA5.f219191f = strEncodeToString;
                        }
                    }
                }
                boolean z16 = o0Var2 instanceof s44.h0;
                b64.f fVar = x0Var.f342609c;
                if (z16) {
                    s44.o0 o0Var3 = ((h64.v0) ((s44.h0) o0Var2)).f259484c;
                    if (o0Var3 != null) {
                        String str2 = fVar.field_StatusID;
                        LinkedList jumpInfos4 = o0Var.f219266g;
                        kotlin.jvm.internal.o.f(jumpInfos4, "jumpInfos");
                        o0Var3.m(str2, h64.a1.a(jumpInfos4));
                    }
                } else {
                    String str3 = fVar.field_StatusID;
                    LinkedList jumpInfos5 = o0Var.f219266g;
                    kotlin.jvm.internal.o.f(jumpInfos5, "jumpInfos");
                    o0Var2.m(str3, h64.a1.a(jumpInfos5));
                }
                r44.f0 f0Var = r44.f0.f341985a;
                String field_UserName = fVar.field_UserName;
                kotlin.jvm.internal.o.f(field_UserName, "field_UserName");
                String field_StatusID = fVar.field_StatusID;
                kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
                r44.b.p(f0Var, field_UserName, field_StatusID, e54.z.a(fVar), 2, null, 0L, 0.0f, null, null, false, 1008, null);
                r54.e1 e1Var = x0Var.f342610d;
                e1Var.y(fVar);
                e1Var.z();
            }
        }
        this.f124967h = null;
    }
}
