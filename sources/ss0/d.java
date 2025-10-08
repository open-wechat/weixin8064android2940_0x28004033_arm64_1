package ss0;

import com.tencent.maas.export.MJExportManager;
import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d implements com.tencent.maas.export.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f358550a;

    /* renamed from: b, reason: collision with root package name */
    public final MJExportManager f358551b;

    /* renamed from: c, reason: collision with root package name */
    public final long f358552c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f358553d;

    /* renamed from: e, reason: collision with root package name */
    public final String f358554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TemplateBackgroundWork f358555f;

    public d(TemplateBackgroundWork templateBackgroundWork, String workTagId, MJExportManager mjExportManager, long j16, di5.l lVar, int i16, kotlin.jvm.internal.i iVar) {
        lVar = (i16 & 8) != 0 ? null : lVar;
        o.g(workTagId, "workTagId");
        o.g(mjExportManager, "mjExportManager");
        this.f358555f = templateBackgroundWork;
        this.f358550a = workTagId;
        this.f358551b = mjExportManager;
        this.f358552c = j16;
        this.f358553d = lVar;
        this.f358554e = "MicroMsg.TemplateBackgroundWork";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.maas.export.c r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onFail: workTagId="
            r0.<init>(r1)
            java.lang.String r1 = r4.f358550a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = r4.f358554e
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            if (r5 == 0) goto L24
            com.tencent.maas.export.c r0 = com.tencent.maas.export.c.f29511b
            boolean r0 = r5.equals(r0)
            r2 = 1
            r0 = r0 ^ r2
            if (r0 != r2) goto L24
            goto L25
        L24:
            r2 = 0
        L25:
            if (r2 == 0) goto L51
            java.lang.String r5 = r5.f29512a
            boolean r5 = kotlin.jvm.internal.o.b(r5, r1)
            if (r5 == 0) goto L51
            ss0.b r5 = new ss0.b
            com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork r0 = r4.f358555f
            r5.<init>(r0, r4)
            r0.getClass()
            rd5.u0 r1 = rd5.t0.f344539d
            ss0.j r2 = new ss0.j
            r2.<init>(r0, r5)
            java.lang.String r5 = "sns_template_background_thread"
            rd5.t0 r1 = (rd5.t0) r1
            r1.h(r2, r5)
            di5.l r5 = r4.f358553d
            if (r5 == 0) goto L51
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.invoke(r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ss0.d.a(com.tencent.maas.export.c):void");
    }
}
