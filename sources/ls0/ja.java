package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.material.MJMaterialPack;

/* loaded from: classes15.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb f299728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.material.g f299729e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(vb vbVar, com.tencent.maas.material.g gVar) {
        super(1);
        this.f299728d = vbVar;
        this.f299729e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.p it = (di5.p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MJCamoSession mJCamoSession = this.f299728d.f300092i;
        if (mJCamoSession != null) {
            mJCamoSession.C(this.f299729e, new com.tencent.maas.camstudio.r(it) { // from class: ls0.wa

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ di5.p f300141a;

                {
                    kotlin.jvm.internal.o.g(it, "function");
                    this.f300141a = it;
                }

                @Override // com.tencent.maas.camstudio.r
                public final /* synthetic */ void a(MJMaterialPack mJMaterialPack, MJError mJError) {
                    this.f300141a.invoke(mJMaterialPack, mJError);
                }
            });
        }
        return oh5.f0.f319900a;
    }
}
