package com.tencent.mm.vfs;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final n7 f199782d = new n7();

    public n7() {
        super(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        oh5.l next;
        r ctx = (r) obj;
        q2 fs5 = (q2) obj2;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(fs5, "fs");
        if (!(fs5 instanceof u3)) {
            return Boolean.FALSE;
        }
        oh5.l lVar = null;
        for (q2 q2Var : e8.b(fs5, null)) {
            if (q2Var instanceof h4) {
                wk5.t tVar = p7.f199813a;
                h4 h4Var = (h4) q2Var;
                String mRealBasePath = h4Var.f199661e;
                kotlin.jvm.internal.o.f(mRealBasePath, "mRealBasePath");
                boolean z16 = false;
                wk5.m mVarA = tVar.a(mRealBasePath, 0);
                if (mVarA != null) {
                    wk5.q qVar = (wk5.q) mVarA;
                    if (qVar.a().size() >= 2) {
                        String str = (String) qVar.a().get(1);
                        if (lVar == null) {
                            Iterator it = ctx.f199834a.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = 0;
                                    break;
                                }
                                next = it.next();
                                oh5.l lVar2 = (oh5.l) next;
                                if (kotlin.jvm.internal.o.b(lVar2.f319907d, str) || kotlin.jvm.internal.o.b(lVar2.f319908e, str)) {
                                    break;
                                }
                            }
                            lVar = next;
                            if (lVar == null) {
                                com.tencent.mm.sdk.platformtools.m2.s("VFS.VFSRuleChecker", "Account not found, path: " + h4Var.f199661e, null);
                            }
                        } else {
                            Object obj3 = lVar.f319907d;
                            if (kotlin.jvm.internal.o.b(obj3, str)) {
                                continue;
                            } else {
                                Object obj4 = lVar.f319908e;
                                if (!kotlin.jvm.internal.o.b(obj4, str)) {
                                    String str2 = "Cross account migration found: " + str + " <-> (" + ((String) obj3) + '/' + ((String) obj4);
                                    if (vs4.c.a()) {
                                        z16 = true;
                                    } else {
                                        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                                    }
                                    if (z16) {
                                        throw new AssertionError(str2);
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.e("VFS.VFSRuleChecker", str2, null);
                                    return Boolean.FALSE;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return Boolean.TRUE;
    }
}
