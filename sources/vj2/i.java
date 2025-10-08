package vj2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hi3.o f383407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CdnLogic.C2CDownloadRequest f383408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(hi3.o oVar, CdnLogic.C2CDownloadRequest c2CDownloadRequest) {
        super(1);
        this.f383407d = oVar;
        this.f383408e = c2CDownloadRequest;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder("preloadTemplate cancel. id:");
        hi3.o oVar = this.f383407d;
        sb6.append(oVar.f261957b);
        sb6.append(" version:");
        sb6.append(oVar.f261960e);
        m2.j("ShootComposingTemplateManager", sb6.toString(), null);
        CdnLogic.cancelTask(this.f383408e.fileKey);
        return f0.f319900a;
    }
}
