package j12;

import ah0.a0;
import ah0.b0;
import ah0.v;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.plugin.finder.profile.uic.j2;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import d05.p0;
import dz0.d2;
import dz0.pa;
import gl.d4;
import ht4.e0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.g0;
import kotlinx.coroutines.flow.h2;
import oh5.f0;
import ph5.d0;
import ph5.n0;
import ph5.z;
import rg0.j1;
import wq4.ew1;
import wq4.r14;
import wq4.rt0;
import wq4.z61;

/* loaded from: classes9.dex */
public final class t extends p0 implements k12.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f276027d = oh5.h.a(new s(this));

    /* renamed from: e, reason: collision with root package name */
    public final q3 f276028e;

    /* renamed from: f, reason: collision with root package name */
    public final t12.a f276029f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f276030g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f276031h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f276032i;

    /* renamed from: m, reason: collision with root package name */
    public final rj.l f276033m;

    /* renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap f276034n;

    /* renamed from: o, reason: collision with root package name */
    public String f276035o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f276036p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f276037q;

    public t() {
        q3 q3Var = new q3("FinderAccountManager.Notify");
        q3Var.setLogging(false);
        this.f276028e = q3Var;
        this.f276029f = new t12.a();
        this.f276030g = new ConcurrentHashMap();
        this.f276031h = oh5.h.a(r.f276025d);
        this.f276032i = oh5.h.a(p.f276020d);
        this.f276033m = new rj.l(20);
        this.f276034n = new ConcurrentHashMap();
        this.f276035o = "";
        this.f276037q = new ArrayList();
    }

    @Override // k12.a
    public String A() {
        return A3();
    }

    @Override // k12.a
    public z61 A2() {
        Object next;
        k12.b bVar = k12.b.f285577e;
        ew1 ew1Var = (ew1) bVar.u1().e().getCustom(18);
        z61 z61Var = ew1Var != null ? (z61) ew1Var.getCustom(5) : null;
        if (z61Var != null) {
            return z61Var;
        }
        LinkedList list = bVar.u1().d().getList(24);
        kotlin.jvm.internal.o.f(list, "getFinder_config_item(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((rt0) next).getString(0), "joinlive_visible_info")) {
                break;
            }
        }
        rt0 rt0Var = (rt0) next;
        if (rt0Var == null) {
            return null;
        }
        z61 z61Var2 = new z61();
        com.tencent.mm.protobuf.g byteString = rt0Var.getByteString(1);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            return null;
        }
        try {
            z61Var2.parseFrom(bArrG);
            return z61Var2;
        } catch (Exception e16) {
            m2.m("safeParser", "", e16);
            return null;
        }
    }

    public final String A3() {
        String str = this.f276035o;
        if (!(str.length() == 0)) {
            return str;
        }
        String strV = j1.u().d().v(y2.USERINFO_MY_FINDER_USERNAME_STRING_SYNC, "");
        kotlin.jvm.internal.o.f(strV, "getString(...)");
        return strV;
    }

    @Override // k12.a
    public boolean B0(q12.f accountPublicInfo, q12.j source) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(accountPublicInfo, "accountPublicInfo");
        kotlin.jvm.internal.o.g(source, "source");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = q12.f.f332214e;
        long j16 = accountPublicInfo.f332215d;
        if (!atomicLong.compareAndSet(j16, 1 + j16)) {
            m2.e("Finder.AccountManager", "[replaceAccountPublicInfo] replace accountPublicInfo modifyVersion[" + j16 + "] has invalid. current modifyVersion is " + q12.c.O1.get(), null);
            return false;
        }
        p3().getClass();
        r6 r6Var = ((v12.a) ((oh5.n) this.f276032i).getValue()).f377803a;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (r6Var.l()) {
                r6Var.k();
            }
            byte[] byteArray = accountPublicInfo.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            s6.c(r6Var, byteArray);
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(objM311constructorimpl);
        if (zM318isSuccessimpl) {
            q12.e eVar = new q12.e();
            eVar.parseFrom(accountPublicInfo.toByteArray());
            m2.j("Finder.AccountManager", "[replaceAccountPublicInfo] COST=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms source=" + source, null);
            q12.h hVarP3 = p3();
            hVarP3.getClass();
            hVarP3.f332218e = eVar;
            v.V(new q12.g(hVarP3, eVar));
            q12.h hVarP32 = p3();
            ((h2) ((oh5.n) hVarP32.f207368d).getValue()).e(hVarP32);
        }
        return zM318isSuccessimpl;
    }

    public final v12.b B3() {
        return (v12.b) ((oh5.n) this.f276031h).getValue();
    }

    @Override // d05.d
    /* renamed from: C3, reason: merged with bridge method [inline-methods] */
    public q12.h p3() {
        return (q12.h) ((oh5.n) this.f276027d).getValue();
    }

    @Override // k12.a
    public String D2(Context context) {
        String strM0;
        int i16;
        int i17 = 1;
        if (kotlin.jvm.internal.o.b(context, a3.f181960a)) {
            strM0 = m0();
        } else {
            strM0 = context != null ? (String) this.f276034n.get(Integer.valueOf(context.hashCode())) : null;
            if (strM0 != null && strM0.length() != 0) {
                i17 = 0;
            }
            if (i17 != 0) {
                strM0 = m0();
                i16 = 2;
            } else {
                i16 = 3;
            }
            i17 = i16;
        }
        m2.j("Finder.AccountManager", "getSelfFinderUsername, case:" + i17 + ", finalUsername:" + strM0, null);
        return strM0;
    }

    @Override // k12.a
    public boolean E() {
        return this.f276036p;
    }

    @Override // k12.a
    public void F(q12.j source) {
        kotlin.jvm.internal.o.g(source, "source");
        ConcurrentHashMap concurrentHashMap = this.f276030g;
        HashSet hashSet = new HashSet(concurrentHashMap.values());
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Iterator it = m1(true).iterator();
            while (it.hasNext()) {
                B3().delete((q12.b) it.next(), new String[0]);
            }
            concurrentHashMap.clear();
            this.f276028e.post(new o(hashSet, this, source));
            a0 a0Var = new a0(Boolean.TRUE, System.currentTimeMillis() - jCurrentTimeMillis, false, 4, null);
            U0("");
            m2.s("Finder.AccountManager", "[deleteAllAccount] source=" + source + ' ' + hashSet + ' ' + a0Var, null);
        } catch (Throwable th6) {
            System.currentTimeMillis();
            throw th6;
        }
    }

    @Override // k12.a
    public boolean H1(String finderUsername) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        return (m0().length() > 0) && kotlin.jvm.internal.o.b(m0(), finderUsername);
    }

    @Override // k12.a
    public q12.b J1(boolean z16) {
        return r0(A3(), z16);
    }

    @Override // k12.a
    public q12.i O2(String finderUserName) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        return (q12.i) this.f276033m.get(finderUserName);
    }

    @Override // k12.a
    public boolean P2(q12.c account, q12.j source) {
        q12.b bVar;
        ContentValues contentValues;
        boolean zB;
        kotlin.jvm.internal.o.g(account, "account");
        kotlin.jvm.internal.o.g(source, "source");
        Set set = source.f332245d;
        String str = account.field_username;
        if (str == null || str.length() == 0) {
            return false;
        }
        AtomicLong atomicLong = q12.c.O1;
        AtomicLong atomicLong2 = q12.c.O1;
        long j16 = account.N1;
        if (!atomicLong2.compareAndSet(j16, 1 + j16)) {
            m2.e("Finder.AccountManager", "[replaceFinderAccount] replace account modifyVersion[" + j16 + "] has invalid. current modifyVersion is " + atomicLong2.get(), null);
            return false;
        }
        g0 g0Var = new g0();
        g0Var.f292780d = -1L;
        kotlin.jvm.internal.o.d(str);
        q12.b bVarR0 = r0(str, true);
        if (bVarR0 == null) {
            bVarR0 = new q12.b();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (!set.isEmpty()) {
                HashSet hashSet = new HashSet(set);
                hashSet.add(d4.COL_USERNAME);
                List listQ0 = n0.Q0(hashSet);
                bVar = new q12.b();
                ContentValues contentValuesConvertTo = account.convertTo();
                e0 e0Var = q12.b.M1;
                bVar.convertFrom(new q12.k(contentValuesConvertTo, q12.b.M1, listQ0));
            } else {
                bVar = account;
            }
            v12.b bVarB3 = B3();
            String field_username = bVar.field_username;
            kotlin.jvm.internal.o.f(field_username, "field_username");
            long jX0 = bVarB3.x0(field_username);
            g0Var.f292780d = jX0;
            boolean zInsert = jX0 < 0 ? B3().insert(bVar) : B3().update(g0Var.f292780d, bVar);
            String field_username2 = bVar.field_username;
            kotlin.jvm.internal.o.f(field_username2, "field_username");
            q12.b bVarR02 = r0(field_username2, false);
            if (bVarR02 != null) {
                ConcurrentHashMap concurrentHashMap = this.f276030g;
                String field_username3 = bVar.field_username;
                kotlin.jvm.internal.o.f(field_username3, "field_username");
                concurrentHashMap.put(field_username3, bVarR02);
            }
            Boolean boolValueOf = Boolean.valueOf(zInsert);
            a0 a0Var = new a0(boolValueOf, System.currentTimeMillis() - jCurrentTimeMillis, false, 4, null);
            q12.b bVarR03 = r0(str, true);
            if (bVarR03 == null) {
                bVarR03 = new q12.b();
            }
            String head = "[replaceFinderAccount] cost=" + a0Var + " rowId=" + g0Var.f292780d + " ret=" + boolValueOf.booleanValue() + " source=" + source;
            kotlin.jvm.internal.o.g(head, "head");
            StringBuilder sb6 = new StringBuilder();
            try {
                kotlin.jvm.internal.o.b(bVarR0.getClass().getCanonicalName(), bVarR03.getClass().getCanonicalName());
                sb6.append(head);
                sb6.append("\n");
                sb6.append(" ============================= db item ===============================");
                sb6.append("\n");
                sb6.append("| class: " + bVarR03.getClass().getCanonicalName());
                sb6.append("\n");
                ContentValues contentValuesConvertTo2 = bVarR0.convertTo();
                ContentValues contentValuesConvertTo3 = bVarR03.convertTo();
                String[] columns = bVarR0.getDBInfo().f264827c;
                kotlin.jvm.internal.o.f(columns, "columns");
                Iterator it = z.u0(columns).iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    Object obj = contentValuesConvertTo2.get(str2);
                    Object obj2 = contentValuesConvertTo3.get(str2);
                    ContentValues contentValues2 = contentValuesConvertTo2;
                    if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                        contentValues = contentValuesConvertTo3;
                        zB = ((byte[]) obj).length == ((byte[]) obj2).length && kotlin.jvm.internal.o.b(z2.b((byte[]) obj2), z2.b((byte[]) obj));
                    } else {
                        contentValues = contentValuesConvertTo3;
                        zB = kotlin.jvm.internal.o.b(obj, obj2);
                    }
                    if (zB) {
                        Iterator it5 = it;
                        if (obj instanceof byte[]) {
                            sb6.append("| ");
                            sb6.append(str2 + ": ");
                            sb6.append(z2.b((byte[]) obj));
                            sb6.append("\n");
                        } else {
                            sb6.append("| ");
                            sb6.append(str2 + ": ");
                            sb6.append(tp2.a.a(obj2 != null ? obj2.toString() : null, 30));
                            sb6.append("\n");
                        }
                        contentValuesConvertTo2 = contentValues2;
                        contentValuesConvertTo3 = contentValues;
                        it = it5;
                    } else {
                        Iterator it6 = it;
                        a0 a0Var2 = a0Var;
                        if ((obj instanceof byte[]) || (obj2 instanceof byte[])) {
                            sb6.append("* ");
                            sb6.append(str2 + ": ");
                            sb6.append(obj instanceof byte[] ? z2.b((byte[]) obj) : "@null");
                            sb6.append(" => ");
                            sb6.append(obj2 instanceof byte[] ? z2.b((byte[]) obj2) : "@null");
                            sb6.append("\n");
                        } else {
                            sb6.append("* ");
                            sb6.append(str2 + ": ");
                            sb6.append(tp2.a.a(obj != null ? obj.toString() : null, 30));
                            sb6.append(" => ");
                            sb6.append(tp2.a.a(obj2 != null ? obj2.toString() : null, 30));
                            sb6.append("\n");
                        }
                        contentValuesConvertTo2 = contentValues2;
                        contentValuesConvertTo3 = contentValues;
                        it = it6;
                        a0Var = a0Var2;
                    }
                }
                a0 a0Var3 = a0Var;
                sb6.append(" ============================== " + new a0(f0.f319900a, System.currentTimeMillis() - jCurrentTimeMillis, false, 4, null) + " ==============================");
                String string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                m2.j("Finder.AccountManager", string, null);
                this.f276028e.post(new q(this, g0Var, bVarR03, source));
                return ((Boolean) a0Var3.f3250a).booleanValue();
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // k12.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Q0(int r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof j12.l
            if (r0 == 0) goto L13
            r0 = r10
            j12.l r0 = (j12.l) r0
            int r1 = r0.f276012f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f276012f = r1
            goto L18
        L13:
            j12.l r0 = new j12.l
            r0.<init>(r8, r10)
        L18:
            r5 = r0
            java.lang.Object r10 = r5.f276010d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f276012f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L50
            goto L49
        L28:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L30:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L50
            r12.e r1 = new r12.e     // Catch: java.lang.Throwable -> L50
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L50
            r9 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f276012f = r2     // Catch: java.lang.Throwable -> L50
            r2 = r9
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L50
            if (r10 != r0) goto L49
            return r0
        L49:
            wq4.ic2 r10 = (wq4.ic2) r10     // Catch: java.lang.Throwable -> L50
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L50
            goto L5b
        L50:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r9)
        L5b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j12.t.Q0(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // k12.a
    public void U0(String finderUsername) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_MY_FINDER_USERNAME_STRING_SYNC;
        String strV = r2VarD.v(y2Var, "");
        j1.u().d().x(y2Var, finderUsername);
        m2.s("Finder.AccountManager", "[setDefaultAccount] finderUsername=" + finderUsername + " rawDefaultUsername=" + strV, null);
        if (kotlin.jvm.internal.o.b(strV, finderUsername)) {
            return;
        }
        for (p12.c cVar : p3().f332221h) {
            kotlin.jvm.internal.o.d(strV);
            cVar.a(finderUsername, strV);
        }
    }

    @Override // k12.a
    public void V2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!B3().f377804d.m()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                StringBuilder sb6 = new StringBuilder("[initialize] accountPublicInfo=[");
                q12.e eVar = p3().f332218e;
                kotlin.jvm.internal.o.g(eVar, "<this>");
                String string = b0.b(eVar).toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                sb6.append(string);
                sb6.append(']');
                m2.j("Finder.AccountManager", sb6.toString(), null);
                if (p3().f332218e.getInteger(1) != 2) {
                    q12.f fVar = new q12.f();
                    if (this.f276029f.a(fVar)) {
                        m2.j("Finder.AccountManager", "[initialize] successfully upgrade!(" + p3().f332218e.getInteger(1) + " to 2)", null);
                        fVar.set(1, 2);
                        B0(fVar, q12.j.f332226e);
                    } else {
                        m2.e("Finder.AccountManager", "[initialize] failure upgrade!(" + p3().f332218e.getInteger(1) + ')', null);
                    }
                }
                m2.j("Finder.AccountManager.onUpgrade", "COST=" + new a0(f0.f319900a, System.currentTimeMillis() - jCurrentTimeMillis, false, 4, null), null);
                List<q12.b> listJ0 = k12.a.J0(this, false, 1, null);
                StringBuilder sb7 = new StringBuilder("[initialize] accounts=");
                ArrayList arrayList = new ArrayList(d0.q(listJ0, 10));
                for (q12.b bVar : listJ0) {
                    StringBuilder sb8 = new StringBuilder("nickname=");
                    sb8.append(bVar.field_nickname);
                    sb8.append(" user_flag=");
                    r14 r14Var = bVar.field_prepareFinder;
                    sb8.append(r14Var != null ? Integer.valueOf(r14Var.getInteger(1)) : null);
                    sb8.append(" username=");
                    sb8.append(bVar.field_username);
                    sb8.append(' ');
                    arrayList.add(sb8.toString());
                }
                sb7.append(arrayList);
                sb7.append(' ');
                m2.j("Finder.AccountManager", sb7.toString(), null);
            } catch (Throwable th6) {
                System.currentTimeMillis();
                throw th6;
            }
        }
        m2.j("Finder.AccountManager", "contextWithFinderUsername", null);
        g05.e eVar2 = g05.e.f234759a;
        m mVar = new m(this);
        ArrayList arrayList2 = g05.e.f234760b;
        synchronized (arrayList2) {
            arrayList2.add(mVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // k12.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Y(q12.a r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof j12.j
            if (r0 == 0) goto L13
            r0 = r10
            j12.j r0 = (j12.j) r0
            int r1 = r0.f276006f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f276006f = r1
            goto L18
        L13:
            j12.j r0 = new j12.j
            r0.<init>(r8, r10)
        L18:
            r5 = r0
            java.lang.Object r10 = r5.f276004d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f276006f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L50
            goto L49
        L28:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L30:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L50
            r12.a r1 = new r12.a     // Catch: java.lang.Throwable -> L50
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L50
            r9 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f276006f = r2     // Catch: java.lang.Throwable -> L50
            r2 = r9
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L50
            if (r10 != r0) goto L49
            return r0
        L49:
            wq4.kv0 r10 = (wq4.kv0) r10     // Catch: java.lang.Throwable -> L50
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L50
            goto L5b
        L50:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r9)
        L5b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j12.t.Y(q12.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // k12.a
    public void Z(Context context, String currentUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(currentUsername, "currentUsername");
        this.f276034n.put(Integer.valueOf(context.hashCode()), currentUsername);
    }

    @Override // k12.a
    public boolean h(String finderUsername) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        return k12.a.T(this, finderUsername, false, 2, null) != null;
    }

    @Override // k12.a
    public com.tencent.mm.modelbase.i i0(int i16) {
        return new r12.e(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // k12.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String i3(java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r4 = this;
            java.lang.Class<r53.i3> r0 = r53.i3.class
            wg0.a r0 = rg0.j1.s(r0)
            r53.i3 r0 = (r53.i3) r0
            r1 = 0
            if (r0 == 0) goto L19
            com.tencent.mm.plugin.messenger.foundation.u1 r0 = (com.tencent.mm.plugin.messenger.foundation.u1) r0
            com.tencent.mm.storage.o3 r0 = r0.fa()
            if (r0 == 0) goto L19
            r2 = 1
            com.tencent.mm.storage.d3 r0 = r0.n(r5, r2)
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 == 0) goto L30
            long r2 = r0.f61774x2
            int r2 = (int) r2
            if (r2 == 0) goto L30
            java.lang.String r2 = r0.l2()
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L30
            java.lang.String r0 = r0.l2()
            goto L47
        L30:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r2 != 0) goto L3b
            if (r6 != 0) goto L39
            goto L45
        L39:
            r0 = r6
            goto L47
        L3b:
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.h1()
            goto L43
        L42:
            r0 = r1
        L43:
            if (r0 != 0) goto L47
        L45:
            java.lang.String r0 = ""
        L47:
            if (r7 == 0) goto L6c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "getDisplayName username "
            r7.<init>(r2)
            r7.append(r5)
            java.lang.String r5 = " nickname "
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = " displayName:"
            r7.append(r5)
            r7.append(r0)
            java.lang.String r5 = r7.toString()
            java.lang.String r6 = "Finder.AccountManager"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r1)
        L6c:
            kotlin.jvm.internal.o.d(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j12.t.i3(java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    @Override // k12.a
    public q12.b k3(boolean z16) {
        return r0(m0(), z16);
    }

    @Override // k12.a
    public void l0(String finderUsername, String source) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(source, "source");
        this.f276035o = finderUsername;
        m2.j("Finder.AccountManager", "[setCurFinderUserName] source=" + source + " finderUsername=" + finderUsername, null);
    }

    @Override // k12.a
    public String m0() {
        String string = u1().getString(0);
        return string == null ? "" : string;
    }

    @Override // k12.a
    public List m1(boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List arrayList;
        ConcurrentHashMap concurrentHashMap = this.f276030g;
        if (z16) {
            Collection collectionValues = concurrentHashMap.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            Collection collection = collectionValues;
            arrayList = new ArrayList(d0.q(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((q12.b) it.next()).clone());
            }
        } else {
            arrayList = ph5.p0.f327427d;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        v12.b bVarB3 = B3();
        bVarB3.getClass();
        LinkedList<q12.b> linkedList = new LinkedList();
        Cursor all = bVarB3.getAll();
        try {
            if (all.moveToFirst()) {
                while (!all.isAfterLast()) {
                    q12.b bVar = new q12.b();
                    bVar.convertFrom(all);
                    String str = bVar.field_username;
                    if (!(str == null || str.length() == 0)) {
                        linkedList.add(bVar);
                        all.moveToNext();
                    }
                }
            }
            ai5.b.a(all, null);
            for (q12.b bVar2 : linkedList) {
                String field_username = bVar2.field_username;
                kotlin.jvm.internal.o.f(field_username, "field_username");
                concurrentHashMap.put(field_username, bVar2.clone());
            }
            return linkedList;
        } finally {
        }
    }

    @Override // k12.a
    public void q2(q12.j source) {
        kotlin.jvm.internal.o.g(source, "source");
        try {
            m2.s("Finder.AccountManager", "[deleteAccountPublicInfo] source=" + source + ' ' + new a0(Boolean.valueOf(((v12.a) ((oh5.n) this.f276032i).getValue()).f377803a.l()), System.currentTimeMillis() - System.currentTimeMillis(), false, 4, null), null);
        } catch (Throwable th6) {
            System.currentTimeMillis();
            throw th6;
        }
    }

    @Override // k12.a
    public q12.b r0(String username, boolean z16) {
        q12.b bVar;
        q12.b bVarClone;
        kotlin.jvm.internal.o.g(username, "username");
        System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = this.f276030g;
        try {
            if (!z16 || (bVar = (q12.b) concurrentHashMap.get(username)) == null) {
                bVar = new q12.b();
            }
            String str = bVar.field_username;
            if (str == null || str.length() == 0) {
                bVar.field_username = username;
                if (B3().get(bVar, d4.COL_USERNAME)) {
                    concurrentHashMap.put(username, bVar);
                    bVarClone = bVar.clone();
                } else {
                    bVarClone = null;
                }
            } else {
                bVarClone = bVar.clone();
            }
            return bVarClone;
        } finally {
            System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // k12.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object r2(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof j12.k
            if (r0 == 0) goto L13
            r0 = r10
            j12.k r0 = (j12.k) r0
            int r1 = r0.f276009f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f276009f = r1
            goto L18
        L13:
            j12.k r0 = new j12.k
            r0.<init>(r8, r10)
        L18:
            r5 = r0
            java.lang.Object r10 = r5.f276007d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f276009f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L4f
            goto L48
        L28:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L30:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L4f
            com.tencent.mm.modelbase.i r1 = r8.z1(r9)     // Catch: java.lang.Throwable -> L4f
            r9 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f276009f = r2     // Catch: java.lang.Throwable -> L4f
            r2 = r9
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L4f
            if (r10 != r0) goto L48
            return r0
        L48:
            wq4.o61 r10 = (wq4.o61) r10     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L4f
            goto L5a
        L4f:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r9)
        L5a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j12.t.r2(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // k12.a
    public void s0(String username, q12.j source) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(source, "source");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            q12.b bVarT = k12.a.T(this, username, false, 2, null);
            boolean zDelete = bVarT != null ? B3().delete(bVarT, new String[0]) : false;
            if (zDelete) {
                q12.b bVar = (q12.b) this.f276030g.remove(username);
                if (bVar == null) {
                    return;
                } else {
                    this.f276028e.post(new n(this, bVar, source));
                }
            }
            Boolean boolValueOf = Boolean.valueOf(zDelete);
            m2.s("Finder.AccountManager", "[deleteAccount] username=" + username + " source=" + source + " ret=" + boolValueOf.booleanValue() + ' ' + new a0(boolValueOf, System.currentTimeMillis() - jCurrentTimeMillis, false, 4, null), null);
        } finally {
            System.currentTimeMillis();
        }
    }

    @Override // k12.a
    public ArrayList s2() {
        return this.f276037q;
    }

    @Override // k12.a
    public q12.e u1() {
        return p3().f332218e;
    }

    @Override // k12.a
    public boolean u2() {
        return m0().length() > 0;
    }

    @Override // k12.a
    public void w3(String finderUserName, q12.i info) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(info, "info");
        this.f276033m.put(finderUserName, info);
        ((d2) ((pa) bv4.n0.c(pa.class))).getClass();
        rj.l lVar = n2.f117144s;
        j2 j2Var = (j2) lVar.get(finderUserName);
        if (j2Var != null) {
            j2Var.f116966i = info;
            return;
        }
        j2 j2Var2 = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
        j2Var2.f116966i = info;
    }

    @Override // k12.a
    public void x1(boolean z16) {
        this.f276036p = z16;
        m2.j("Finder.AccountManager", "setEnableFinderGetCommentList :" + z16, null);
    }

    @Override // k12.a
    public com.tencent.mm.modelbase.i z1(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new r12.c(source);
    }

    @Override // k12.a
    public List z3(boolean z16) {
        System.currentTimeMillis();
        try {
            List<q12.b> listM1 = m1(z16);
            ArrayList arrayList = new ArrayList(d0.q(listM1, 10));
            for (q12.b bVar : listM1) {
                ConcurrentHashMap concurrentHashMap = this.f276030g;
                String field_username = bVar.field_username;
                kotlin.jvm.internal.o.f(field_username, "field_username");
                concurrentHashMap.put(field_username, bVar);
                arrayList.add(bVar.field_username);
            }
            System.currentTimeMillis();
            return arrayList;
        } catch (Throwable th6) {
            System.currentTimeMillis();
            throw th6;
        }
    }
}
