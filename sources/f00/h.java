package f00;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.concurrent.ConcurrentHashMap;
import rn0.q;
import sn0.g0;
import ug0.o;

/* loaded from: classes13.dex */
public final class h extends ug0.g {

    /* renamed from: i, reason: collision with root package name */
    public static final d f224760i = new d(null);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f224761f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f224762g;

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f224763h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f224761f = oh5.h.a(new g(service));
        this.f224762g = new ConcurrentHashMap();
        this.f224763h = new ConcurrentHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I3(com.tencent.mm.storage.i8 r7, java.lang.String r8, h00.b r9, i00.a r10, kotlin.coroutines.Continuation r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof f00.f
            if (r0 == 0) goto L13
            r0 = r11
            f00.f r0 = (f00.f) r0
            int r1 = r0.f224758n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f224758n = r1
            goto L18
        L13:
            f00.f r0 = new f00.f
            r0.<init>(r6, r11)
        L18:
            java.lang.Object r11 = r0.f224756i
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f224758n
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r7 = r0.f224754e
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.f224753d
            f00.h r7 = (f00.h) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lbd
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3e:
            java.lang.Object r7 = r0.f224754e
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.f224753d
            f00.h r7 = (f00.h) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8c
        L4b:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.concurrent.ConcurrentHashMap r11 = r6.f224762g
            boolean r2 = r11.containsKey(r8)
            if (r2 == 0) goto La5
            java.lang.Object r2 = r11.get(r8)
            g00.g r2 = (g00.g) r2
            if (r2 == 0) goto La5
            boolean r11 = r2.f234501h
            if (r11 == 0) goto L77
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "file is downloading mediaId: "
            r7.<init>(r9)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r8 = 0
            java.lang.String r9 = "MicroMsg.FileMsgDownloadHelperFSC"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r7, r8)
            return r3
        L77:
            java.lang.String r11 = "<set-?>"
            kotlin.jvm.internal.o.g(r9, r11)
            r2.f234494a = r9
            r0.f224753d = r6
            r0.f224754e = r8
            r0.f224758n = r5
            java.lang.Object r7 = r2.e(r7, r8, r10, r0)
            if (r7 != r1) goto L8b
            return r1
        L8b:
            r7 = r6
        L8c:
            java.util.concurrent.ConcurrentHashMap r7 = r7.f224762g
            boolean r9 = r7.containsKey(r8)
            if (r9 == 0) goto La1
            java.lang.Object r9 = r7.get(r8)
            g00.g r9 = (g00.g) r9
            if (r9 == 0) goto La1
            java.util.ArrayList r9 = r9.f234503j
            r9.clear()
        La1:
            r7.remove(r8)
            return r3
        La5:
            g00.g r2 = new g00.g
            r2.<init>(r9)
            r11.put(r8, r2)
            r0.f224753d = r6
            r0.f224754e = r8
            r0.f224755f = r2
            r0.f224758n = r4
            java.lang.Object r7 = r2.e(r7, r8, r10, r0)
            if (r7 != r1) goto Lbc
            return r1
        Lbc:
            r7 = r6
        Lbd:
            java.util.concurrent.ConcurrentHashMap r7 = r7.f224762g
            boolean r9 = r7.containsKey(r8)
            if (r9 == 0) goto Ld2
            java.lang.Object r9 = r7.get(r8)
            g00.g r9 = (g00.g) r9
            if (r9 == 0) goto Ld2
            java.util.ArrayList r9 = r9.f234503j
            r9.clear()
        Ld2:
            r7.remove(r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: f00.h.I3(com.tencent.mm.storage.i8, java.lang.String, h00.b, i00.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String J3(String str, long j16) {
        i8 i8VarL = g0.U0.l(str, j16);
        if (i8VarL == null) {
            m2.e("MicroMsg.FileMsgDownloadHelperFSC", "tryDownloadFile: msgInfo is null", null);
            return "";
        }
        q qVarU = q.u(i8VarL.X1());
        String str2 = qVarU != null ? qVarU.f347459o : null;
        return str2 == null ? "" : str2;
    }
}
