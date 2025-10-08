package ss0;

import com.tencent.maas.export.MJExportManager;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ls0.g5;

/* loaded from: classes4.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f358563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJExportManager f358564e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, MJExportManager mJExportManager) {
        super(0);
        this.f358563d = str;
        this.f358564e = mJExportManager;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("doWork: start ");
        String workTagId = this.f358563d;
        sb6.append(workTagId);
        m2.j("MicroMsg.TemplateBackgroundWork", sb6.toString(), null);
        g5 g5Var = g5.f299614a;
        o.g(workTagId, "workTagId");
        MJExportManager mJExportManager = this.f358564e;
        if (mJExportManager == null) {
            return null;
        }
        g5Var.v();
        return mJExportManager.c(new com.tencent.maas.export.c(workTagId));
    }
}
