package tz3;

import android.content.Context;
import com.tencent.mm.autogen.events.SnsVideoMenuEvent;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.fx;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import nz3.p;
import tz3.a0;
import tz3.e0;

/* loaded from: classes4.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public nz3.p f368335a;

    /* renamed from: b, reason: collision with root package name */
    public t0 f368336b;

    /* renamed from: c, reason: collision with root package name */
    public Context f368337c;

    /* renamed from: d, reason: collision with root package name */
    public q2 f368338d;

    /* renamed from: e, reason: collision with root package name */
    public final FlexibleShareHelper$menuEventListener$1 f368339e;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1] */
    public e0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f368339e = new IListener<SnsVideoMenuEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1
            {
                this.__eventId = 413312424;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1");
                SnsVideoMenuEvent event = (SnsVideoMenuEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1");
                o.g(event, "event");
                fx fxVar = event.f52191g;
                int i16 = fxVar.f212870a;
                String str = fxVar.f212873d;
                e0 e0Var = this.f159309d;
                p pVarA = e0.a(e0Var);
                String strC1 = pVarA != null ? pVarA.c1() : null;
                boolean z16 = false;
                if (x8.D0(str, strC1)) {
                    m2.j("MicroMsg.FlexibleShareHelper", hashCode() + " menu local id[" + str + " cur:" + strC1 + " opcode:" + i16 + ' ', null);
                    SnsMethodCalculate.markStartTimeMs("access$getJob$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
                    q2 q2Var = e0Var.f368338d;
                    SnsMethodCalculate.markEndTimeMs("access$getJob$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
                    if (q2Var != null && q2Var.a()) {
                        z16 = true;
                    }
                    if (z16) {
                        m2.e("MicroMsg.FlexibleShareHelper", "repeat job,ignore", null);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1");
                    } else {
                        q2 q2VarD = l.d(y0.b(), null, null, new a0(event, e0Var, null), 3, null);
                        SnsMethodCalculate.markStartTimeMs("access$setJob$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
                        e0Var.f368338d = q2VarD;
                        SnsMethodCalculate.markEndTimeMs("access$setJob$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1");
                    }
                    z16 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1");
                return z16;
            }
        };
    }

    public static final /* synthetic */ nz3.p a(e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        nz3.p pVar = e0Var.f368335a;
        SnsMethodCalculate.markEndTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        return pVar;
    }

    public final Object b(int i16, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("handleResourceDownload", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        nz3.p pVar = this.f368335a;
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("handleResourceDownload", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
            return "";
        }
        Object objC = c(i16, pVar.W0(), continuation);
        SnsMethodCalculate.markEndTimeMs("handleResourceDownload", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        return objC;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(int r10, wq4.q84 r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            java.lang.String r0 = "handleResourceDownload"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r12 instanceof tz3.z
            if (r2 == 0) goto L1a
            r2 = r12
            tz3.z r2 = (tz3.z) r2
            int r3 = r2.f368424f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f368424f = r3
            goto L1f
        L1a:
            tz3.z r2 = new tz3.z
            r2.<init>(r9, r12)
        L1f:
            java.lang.Object r12 = r2.f368422d
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f368424f
            java.lang.String r5 = ""
            r6 = 1
            java.lang.String r7 = "MicroMsg.FlexibleShareHelper"
            r8 = 0
            if (r4 == 0) goto L3e
            if (r4 != r6) goto L33
            kotlin.ResultKt.throwOnFailure(r12)
            goto L84
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r10
        L3e:
            kotlin.ResultKt.throwOnFailure(r12)
            nz3.p r12 = r9.f368335a
            if (r12 != 0) goto L49
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        L49:
            java.lang.String r12 = r12.c1()
            java.lang.String r11 = com.tencent.mm.plugin.sns.model.d7.o(r12, r11)
            boolean r12 = com.tencent.mm.vfs.w6.k(r11)
            if (r12 == 0) goto L6c
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "fileExists:"
            r10.<init>(r12)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r10, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r11
        L6c:
            java.lang.String r11 = "requestFullDownload start"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r11, r8)
            tz3.t0 r11 = r9.f368336b
            if (r11 == 0) goto L87
            r2.f368424f = r6
            com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView r11 = (com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView) r11
            java.lang.Object r12 = r11.t(r10, r2)
            if (r12 != r3) goto L84
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L84:
            java.lang.String r12 = (java.lang.String) r12
            goto L88
        L87:
            r12 = r8
        L88:
            java.lang.String r10 = "requestFullDownload finish"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r10, r8)
            boolean r10 = com.tencent.mm.vfs.w6.k(r12)
            if (r10 != 0) goto Lac
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r12)
            java.lang.String r11 = " file not exist!"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r7, r10, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        Lac:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: tz3.e0.c(int, wq4.q84, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(Context context, t0 downloader, nz3.p info) {
        SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(downloader, "downloader");
        kotlin.jvm.internal.o.g(info, "info");
        this.f368335a = info;
        this.f368337c = context;
        this.f368336b = downloader;
        alive();
        SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        dead();
        this.f368335a = null;
        this.f368337c = null;
        this.f368336b = null;
        q2 q2Var = this.f368338d;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f368338d = null;
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
    }
}
