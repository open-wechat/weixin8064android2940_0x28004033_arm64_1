package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.m96;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f89021d;

    /* renamed from: e */
    public final /* synthetic */ int f89022e;

    /* renamed from: f */
    public final /* synthetic */ String f89023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, int i16, String str2, Continuation continuation) {
        super(2, continuation);
        this.f89021d = str;
        this.f89022e = i16;
        this.f89023f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f89021d, this.f89022e, this.f89023f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Integer numValueOf;
        String strN;
        String str = this.f89021d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n nVar = n.f89012d;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        try {
            Object objInvoke = nVar.invoke();
            h0Var.f292782d = objInvoke;
            if (objInvoke == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] preloadVideo tmplParams not exist", null);
                return f0Var;
            }
            try {
                lh4.a aVar2 = (lh4.a) new o(h0Var).invoke(str, objInvoke);
                q qVar = q.f89041a;
                q.f89044d.add(new g(str, this.f89022e, this.f89023f, aVar2));
                String ManifestUrl = aVar2.f298191b.f405266e;
                kotlin.jvm.internal.o.f(ManifestUrl, "ManifestUrl");
                String strA = lh4.a0.a(ManifestUrl);
                if (x8.K0(q.f89046f) || !kotlin.jvm.internal.o.b(q.f89046f, strA)) {
                    kotlin.jvm.internal.o.g(strA, "<set-?>");
                    q.f89046f = strA;
                    numValueOf = 1;
                } else {
                    numValueOf = Integer.valueOf(q.f89045e);
                }
                int iIntValue = numValueOf.intValue();
                q.f89045e = iIntValue;
                if (iIntValue == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] preloadVideo JsStatus.SHOULD_INIT", null);
                    String initFilePath = ((m96) h0Var.f292782d).f404786g;
                    kotlin.jvm.internal.o.f(initFilePath, "initFilePath");
                    try {
                        strN = w6.N(initFilePath);
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizVideoPreloadLogic", e16, "", new Object[0]);
                        strN = "";
                    }
                    if (strN != null) {
                        q.f89045e = 2;
                        j3 j3Var = j3.f88961a;
                        m mVar = m.f88998d;
                        Iterator it = j3Var.f().D.iterator();
                        while (it.hasNext() && !((lh4.z) it.next()).d(1, aVar2, strN, mVar)) {
                        }
                    }
                } else if (iIntValue == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] preloadVideo jsStatus.INIT_ING", null);
                } else if (iIntValue == 3) {
                    q.a(qVar);
                }
                com.tencent.mm.plugin.webview.webcompt.f1.f177608e.f();
            } catch (Exception unused) {
            }
            return f0Var;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizVideoPreloadLogic", "[TRACE_VIDEO_PRELOAD] preloadVideo exception = " + e17, null);
            return f0Var;
        }
    }
}
