package rf2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.h;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a */
    public final Database f344919a;

    /* renamed from: b */
    public final String f344920b;

    /* renamed from: c */
    public final Table f344921c;

    /* renamed from: d */
    public final Table f344922d;

    /* renamed from: e */
    public final int f344923e;

    /* renamed from: f */
    public final int f344924f;

    /* renamed from: g */
    public final oh5.g f344925g;

    public e(Database db6) {
        o.g(db6, "db");
        this.f344919a = db6;
        this.f344920b = "FinderLiveShopMsgStorage";
        this.f344923e = 604800;
        this.f344924f = 86400;
        this.f344925g = h.a(a.f344907d);
        Table table = db6.getTable("FinderLiveShopSessionInfo", cj0.b.f23960b);
        o.f(table, "getTable(...)");
        this.f344921c = table;
        Table table2 = db6.getTable("FinderLiveShopMsg", cj0.a.f23947b);
        o.f(table2, "getTable(...)");
        this.f344922d = table2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(rf2.e r4, wq4.o3 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof rf2.b
            if (r0 == 0) goto L16
            r0 = r6
            rf2.b r0 = (rf2.b) r0
            int r1 = r0.f344911g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f344911g = r1
            goto L1b
        L16:
            rf2.b r0 = new rf2.b
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.f344909e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f344911g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f344908d
            rf2.e r4 = (rf2.e) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L86
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = r5.f406212e
            java.lang.String r2 = "msg_session_id"
            kotlin.jvm.internal.o.f(r6, r2)
            cj0.d r6 = r4.c(r6)
            if (r6 != 0) goto Lc0
            wq4.zm1 r6 = new wq4.zm1
            r6.<init>()
            java.lang.String r5 = r5.f406212e
            r6.set(r3, r5)
            com.tencent.mm.modelbase.l r5 = new com.tencent.mm.modelbase.l
            r5.<init>()
            r2 = 14005(0x36b5, float:1.9625E-41)
            r5.f66577d = r2
            java.lang.String r2 = "/cgi-bin/micromsg-bin/finderlivegetpersonalmsgsessioninfo"
            r5.f66576c = r2
            r5.f66574a = r6
            wq4.an1 r6 = new wq4.an1
            r6.<init>()
            r5.f66575b = r6
            com.tencent.mm.modelbase.o r5 = r5.a()
            java.lang.Class<pp2.b5> r6 = pp2.b5.class
            bv4.m r6 = bv4.n0.c(r6)
            pp2.b5 r6 = (pp2.b5) r6
            q42.e r6 = (q42.e) r6
            com.tencent.mm.modelbase.i r6 = r6.aa()
            r6.k(r5)
            r0.f344908d = r4
            r0.f344911g = r3
            java.lang.Object r6 = ch0.h.b(r6, r0)
            if (r6 != r1) goto L86
            goto Lc2
        L86:
            com.tencent.mm.modelbase.f r6 = (com.tencent.mm.modelbase.f) r6
            java.lang.String r5 = r4.f344920b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[createSessionOnReceiveNewMsg] cgi errCode ="
            r0.<init>(r1)
            int r1 = r6.f66521b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r1)
            com.tencent.mm.protobuf.f r5 = r6.f66523d
            wq4.an1 r5 = (wq4.an1) r5
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r3)
            wq4.fw1 r5 = (wq4.fw1) r5
            if (r5 == 0) goto Lbb
            md2.k4 r0 = md2.k4.f304092a
            com.tencent.mm.protobuf.f r6 = r6.f66523d
            wq4.an1 r6 = (wq4.an1) r6
            r1 = 2
            java.lang.String r6 = r6.getString(r1)
            java.lang.String r1 = "createSessionOnReceiveNewMsg"
            cj0.d r1 = r0.h3(r1, r5, r6)
        Lbb:
            if (r1 == 0) goto Lc0
            r4.d(r1)
        Lc0:
            oh5.f0 r1 = oh5.f0.f319900a
        Lc2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rf2.e.a(rf2.e, wq4.o3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cj0.d b(long j16, String myUserName, int i16) {
        o.g(myUserName, "myUserName");
        String str = this.f344920b;
        m2.j(str, "[getSessionInfo] liveId = " + j16 + ", myUserName = " + myUserName + ", roleType = " + i16, null);
        try {
            Table table = this.f344921c;
            if (table != null) {
                return (cj0.d) table.getFirstObject(cj0.b.f23964f.eq(j16).and(cj0.b.f23963e.eq(myUserName)).and(cj0.b.f23965g.eq(i16)));
            }
            o.o("sessionTable");
            throw null;
        } catch (Exception e16) {
            m2.j(str, "[getSessionInfo] by liveId+toUserName, e:" + e16.getMessage(), null);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cj0.d c(String sessionId) {
        o.g(sessionId, "sessionId");
        try {
            Table table = this.f344921c;
            if (table != null) {
                return (cj0.d) table.getFirstObject(cj0.b.f23961c.eq(sessionId));
            }
            o.o("sessionTable");
            throw null;
        } catch (Exception e16) {
            m2.j(this.f344920b, "[getSessionInfo] by sessionId, e:" + e16.getMessage(), null);
            return null;
        }
    }

    public final void d(cj0.d session) {
        Long l16;
        String str = this.f344920b;
        o.g(session, "session");
        try {
            String str2 = session.f23979a;
            boolean z16 = false;
            if (!(str2 == null || str2.length() == 0)) {
                String str3 = session.f23981c;
                if (!(str3 == null || str3.length() == 0)) {
                    String str4 = session.f23980b;
                    if (!(str4 == null || str4.length() == 0) && ((l16 = session.f23982d) == null || l16.longValue() != 0)) {
                        int i16 = session.f23983e;
                        if (1 <= i16 && i16 < 4) {
                            z16 = true;
                        }
                    }
                }
            }
            if (!z16) {
                m2.j(str, "[insertSession] invalid, session = " + session, null);
            } else {
                session.f23984f = kc.e();
                Table table = this.f344921c;
                if (table != null) {
                    table.insertOrReplaceObject(session);
                } else {
                    o.o("sessionTable");
                    throw null;
                }
            }
        } catch (Exception e16) {
            m2.j(str, "[insertSession] e:" + e16.getMessage(), null);
        }
    }

    public final boolean e(cj0.c cVar) {
        String str = cVar.f23969b;
        if (str == null || str.length() == 0) {
            return false;
        }
        String str2 = cVar.f23971d;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        String str3 = cVar.f23970c;
        if ((str3 == null || str3.length() == 0) || cVar.f23973f == null) {
            return false;
        }
        Long l16 = cVar.f23972e;
        return l16 == null || l16.longValue() != 0;
    }

    public final void f(String clientMsgId) {
        o.g(clientMsgId, "clientMsgId");
        try {
            cj0.c cVar = new cj0.c();
            cVar.f23975h = Boolean.TRUE;
            Table table = this.f344922d;
            if (table != null) {
                table.updateObject((Table) cVar, (Field<Table>) cj0.a.f23955j, cj0.a.f23958m.eq(clientMsgId));
            } else {
                o.o("msgTable");
                throw null;
            }
        } catch (Exception e16) {
            m2.j(this.f344920b, "[updateMsgRead] e:" + e16.getMessage(), null);
        }
    }
}
