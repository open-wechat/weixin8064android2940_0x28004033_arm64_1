package wk1;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import sj1.z;
import wq4.vs3;

/* loaded from: classes6.dex */
public final class d implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f392756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TransferRequestInfo f392757b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f392758c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f392759d;

    public d(g gVar, TransferRequestInfo transferRequestInfo, z zVar, c0 c0Var) {
        this.f392756a = gVar;
        this.f392757b = transferRequestInfo;
        this.f392758c = zVar;
        this.f392759d = c0Var;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo result) {
        LinkedList linkedList;
        o.g(result, "result");
        vs3 vs3Var = result.f88509f;
        StringBuilder sb6 = new StringBuilder("[transferRequest-");
        sb6.append(this.f392756a.f());
        sb6.append("] onResult errCode: ");
        sb6.append(result.f88507d);
        sb6.append(", errMsg: ");
        sb6.append(result.f88508e);
        sb6.append(", result: ");
        sb6.append(vs3Var != null ? Integer.valueOf(vs3Var.f412794d) : null);
        sb6.append(", isRetry: ");
        TransferRequestInfo transferRequestInfo = this.f392757b;
        sb6.append(transferRequestInfo.f88504q);
        sb6.append(", header.size: ");
        sb6.append((vs3Var == null || (linkedList = vs3Var.f412797g) == null) ? null : Integer.valueOf(linkedList.size()));
        sb6.append(", resp_json: ");
        sb6.append(vs3Var != null ? vs3Var.f412796f : null);
        sb6.append(", errMsg: ");
        sb6.append(vs3Var != null ? vs3Var.f412795e : null);
        m2.j("MicroMsg.BaseTransferRequest", sb6.toString(), null);
        result.f88510g = !this.f392759d.f292771d;
        result.f88511h = transferRequestInfo.f88504q;
        z zVar = this.f392758c;
        if (zVar != null) {
            zVar.b(result);
        }
    }
}
