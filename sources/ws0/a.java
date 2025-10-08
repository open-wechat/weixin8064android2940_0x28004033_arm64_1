package ws0;

import com.tencent.mars.cdn.CdnLogic;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CdnLogic.C2CDownloadRequest f416837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CdnLogic.C2CDownloadRequest c2CDownloadRequest) {
        super(1);
        this.f416837d = c2CDownloadRequest;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CdnLogic.cancelTask(this.f416837d.fileKey);
        return f0.f319900a;
    }
}
