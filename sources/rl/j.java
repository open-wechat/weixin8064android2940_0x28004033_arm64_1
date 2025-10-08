package rl;

import com.tencent.mm.ipcinvoker.r;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f346817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.mm.biz.b f346818e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f346819f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, com.tencent.wechat.mm.biz.b bVar, r rVar) {
        super(0);
        this.f346817d = z16;
        this.f346818e = bVar;
        this.f346819f = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r8 = this;
            java.lang.String r0 = ""
            com.tencent.mm.ipcinvoker.r r1 = r8.f346819f
            r2 = 0
            com.tencent.wechat.mm.biz.b r3 = r8.f346818e
            boolean r4 = r8.f346817d
            if (r4 == 0) goto L28
            java.lang.String r5 = r3.f203049e
            r6 = 1
            if (r5 != 0) goto L12
            r7 = r6
            goto L13
        L12:
            r7 = r2
        L13:
            if (r7 == 0) goto L16
            goto L28
        L16:
            if (r1 == 0) goto L5b
            com.tencent.mm.brandService.GetBizResponse r2 = new com.tencent.mm.brandService.GetBizResponse
            java.lang.String r4 = "biz"
            kotlin.jvm.internal.o.f(r5, r4)
            boolean r3 = r3.f203057p
            r2.<init>(r6, r5, r3, r0)
            r1.a(r2)
            goto L5b
        L28:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getBizForPublish failed, ret="
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = " resp.biz="
            r5.append(r4)
            java.lang.String r3 = r3.f203049e
            if (r3 != 0) goto L3d
            java.lang.String r3 = "null"
        L3d:
            r5.append(r3)
            r3 = 44
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4 = 0
            java.lang.String r5 = "GetPersonalCenterBizTask"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r3, r4)
            if (r1 == 0) goto L5b
            com.tencent.mm.brandService.GetBizResponse r3 = new com.tencent.mm.brandService.GetBizResponse
            java.lang.String r4 = "getBiz failed"
            r3.<init>(r2, r0, r2, r4)
            r1.a(r3)
        L5b:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.j.invoke():java.lang.Object");
    }
}
