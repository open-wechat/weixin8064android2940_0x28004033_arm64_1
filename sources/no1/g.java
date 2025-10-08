package no1;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.j;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public ro1.h f312997a;

    /* renamed from: b, reason: collision with root package name */
    public oo1.e f312998b;

    /* renamed from: c, reason: collision with root package name */
    public l f312999c;
    private uo1.a mImageReaderWrapper;

    public final void a(uo1.c view, String userName) {
        o.g(view, "view");
        o.g(userName, "userName");
        m2.j("MicroMsg.MTR.OpenVoiceRenderLogic", "weiranli: bind texture view name ".concat(userName), null);
        uo1.e eVar = c().f347629i;
        synchronized (eVar) {
            if (eVar.f374637g) {
                m2.j("MicroMsg.MTR.RenderTargetHolder", "already closed", null);
                return;
            }
            uo1.b bVar = (uo1.b) eVar.f374635e.get(userName);
            if (bVar != null) {
                m2.s("MicroMsg.MTR.RenderTargetHolder", "arrayMap already has " + userName + " key", null);
                if (o.b(bVar.a(), view)) {
                    m2.j("MicroMsg.MTR.RenderTargetHolder", "already has same targetHolder register", null);
                    return;
                }
                eVar.b(bVar);
            }
            uo1.b bVar2 = new uo1.b(userName, new WeakReference(view), null, null, false, 28, null);
            bVar2.f374632e = true;
            eVar.f374635e.put(userName, bVar2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof no1.d
            if (r0 == 0) goto L13
            r0 = r8
            no1.d r0 = (no1.d) r0
            int r1 = r0.f312992g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f312992g = r1
            goto L18
        L13:
            no1.d r0 = new no1.d
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f312990e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f312992g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.f312989d
            no1.g r7 = (no1.g) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            ro1.h r8 = r6.c()
            oh5.l r2 = r6.f312999c
            if (r2 != 0) goto L66
            java.lang.String r2 = "MicroMsg.MTR.OpenVoiceRenderLogic"
            java.lang.String r4 = "getCameraSurfaceTexture: create camera texture"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r5)
            to1.l r2 = to1.m.f366161e
            to1.m r2 = to1.m.f366162f
            to1.f r4 = r8.f347626f
            th5.l r2 = r4.plus(r2)
            no1.e r4 = new no1.e
            r4.<init>(r8, r7, r5)
            r0.f312989d = r6
            r0.f312992g = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r2, r4, r0)
            if (r8 != r1) goto L60
            return r1
        L60:
            r7 = r6
        L61:
            r2 = r8
            oh5.l r2 = (oh5.l) r2
            r7.f312999c = r2
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: no1.g.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ro1.h c() {
        m2.j("MicroMsg.MTR.OpenVoiceRenderLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        ro1.h hVar = this.f312997a;
        if (hVar != null && hVar.f347625e) {
            return hVar;
        }
        m2.j("MicroMsg.MTR.OpenVoiceRenderLogic", "real init", null);
        ro1.h hVar2 = new ro1.h();
        this.f312997a = hVar2;
        return hVar2;
    }

    public final void d(int i16, String callbackName) {
        o.g(callbackName, "callbackName");
        oo1.e eVar = this.f312998b;
        if (eVar != null) {
            HashMap map = eVar.f321171c;
            HashMap map2 = (HashMap) map.get(Integer.valueOf(i16));
            if (map2 == null) {
                map.remove(Integer.valueOf(i16));
                return;
            }
            map2.containsKey(callbackName);
            map2.remove(callbackName);
            if (map2.isEmpty()) {
                map.remove(Integer.valueOf(i16));
            }
        }
    }

    public final void e(int i16, String callbackName, j callback) {
        o.g(callbackName, "callbackName");
        o.g(callback, "callback");
        oo1.e eVar = this.f312998b;
        if (eVar != null) {
            HashMap map = eVar.f321171c;
            HashMap map2 = (HashMap) map.get(Integer.valueOf(i16));
            if (map2 == null) {
                map.put(Integer.valueOf(i16), c1.h(new l(callbackName, callback)));
            } else {
                map2.containsKey(callbackName);
                map2.put(callbackName, callback);
            }
        }
    }

    public final void f(uo1.c view, String userName) {
        o.g(view, "view");
        o.g(userName, "userName");
        uo1.b bVar = null;
        m2.j("MicroMsg.MTR.OpenVoiceRenderLogic", "weiranli: unbind texture view name ".concat(userName), null);
        uo1.e eVar = c().f347629i;
        synchronized (eVar) {
            uo1.b bVar2 = (uo1.b) eVar.f374635e.get(userName);
            if (bVar2 != null) {
                if (!o.b(bVar2.a(), view)) {
                    bVar2 = null;
                }
                if (bVar2 != null) {
                    m2.j("MicroMsg.MTR.RenderTargetHolder", "unbindOutputView " + view + ", " + userName, null);
                    bVar2.f374632e = false;
                    eVar.b(bVar2);
                    bVar = (uo1.b) eVar.f374635e.remove(userName);
                }
            }
            if (bVar == null) {
                m2.o("MicroMsg.MTR.RenderTargetHolder", "unbindOutputView not match current", new Object[0]);
            }
        }
    }
}
