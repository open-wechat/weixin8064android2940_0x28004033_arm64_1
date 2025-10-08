package jm2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

@cv4.b
/* loaded from: classes2.dex */
public final class v extends bv4.w implements g0 {

    /* renamed from: e, reason: collision with root package name */
    public x f281198e;

    /* renamed from: f, reason: collision with root package name */
    public x f281199f;

    /* renamed from: g, reason: collision with root package name */
    public x f281200g;

    /* renamed from: h, reason: collision with root package name */
    public s f281201h;

    /* renamed from: d, reason: collision with root package name */
    public String f281197d = "";

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f281202i = new HashMap();

    public final boolean aa(int i16) {
        if (i16 != 1 && i16 != 35) {
            if (i16 == 3) {
                x xVar = this.f281198e;
                if (xVar == null) {
                    kotlin.jvm.internal.o.o("followRecorder");
                    throw null;
                }
                boolean z16 = !xVar.f281232a.isEmpty();
                if (this.f281199f != null) {
                    return z16 | (!r3.f281232a.isEmpty());
                }
                kotlin.jvm.internal.o.o("noSeeAuthorRecorder");
                throw null;
            }
            if (i16 != 4) {
                return false;
            }
        }
        if (this.f281199f != null) {
            return !r5.f281232a.isEmpty();
        }
        kotlin.jvm.internal.o.o("noSeeAuthorRecorder");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void da(int r4, java.lang.String r5, boolean r6) {
        /*
            r3 = this;
            java.lang.String r0 = "finderUserName"
            kotlin.jvm.internal.o.g(r5, r0)
            r3.requireAccountInitialized()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "recordClean type:"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = "  finderUserName: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = " isClean:"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Finder.FeedCleaner"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r0 = 1
            if (r4 == r0) goto L4c
            r0 = 2
            if (r4 == r0) goto L41
            r0 = 3
            if (r4 == r0) goto L36
            goto L51
        L36:
            jm2.x r4 = r3.f281200g
            if (r4 == 0) goto L3b
            goto L50
        L3b:
            java.lang.String r4 = "noSeeFriend"
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L41:
            jm2.x r4 = r3.f281199f
            if (r4 == 0) goto L46
            goto L50
        L46:
            java.lang.String r4 = "noSeeAuthorRecorder"
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L4c:
            jm2.x r4 = r3.f281198e
            if (r4 == 0) goto L5f
        L50:
            r2 = r4
        L51:
            if (r2 == 0) goto L5e
            java.util.Set r4 = r2.f281232a
            if (r6 == 0) goto L5b
            r4.add(r5)
            goto L5e
        L5b:
            r4.remove(r5)
        L5e:
            return
        L5f:
            java.lang.String r4 = "followRecorder"
            kotlin.jvm.internal.o.o(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.v.da(int, java.lang.String, boolean):void");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("Finder.FeedCleaner", "onAccountInit", null);
        String strM0 = k12.b.f285577e.m0();
        this.f281197d = strM0;
        HashMap map = this.f281202i;
        if (map.containsKey(strM0)) {
            Object obj = map.get(this.f281197d);
            kotlin.jvm.internal.o.d(obj);
            this.f281201h = (s) obj;
        }
        s sVar = this.f281201h;
        if (sVar != null) {
            this.f281198e = sVar.f281181b;
            this.f281199f = sVar.f281182c;
            this.f281200g = sVar.f281183d;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f281198e = new x();
            this.f281199f = new x();
            x xVar = new x();
            this.f281200g = xVar;
            String str = this.f281197d;
            x xVar2 = this.f281198e;
            if (xVar2 == null) {
                kotlin.jvm.internal.o.o("followRecorder");
                throw null;
            }
            x xVar3 = this.f281199f;
            if (xVar3 == null) {
                kotlin.jvm.internal.o.o("noSeeAuthorRecorder");
                throw null;
            }
            s sVar2 = new s(str, xVar2, xVar3, xVar);
            map.put(this.f281197d, sVar2);
            this.f281201h = sVar2;
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("Finder.FeedCleaner", "onAccountRelease", null);
    }
}
