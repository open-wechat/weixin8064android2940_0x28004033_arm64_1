package js;

import com.tencent.mm.sdk.platformtools.m2;
import hu0.j1;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class h implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f283309d;

    public h(a0 a0Var) {
        this.f283309d = a0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        m2.j("MicroMsg.AppMsg.SendFileTask", this.f283309d.j() + " cancelDownloadFlow:" + ((j1) obj), null);
        return f0.f319900a;
    }
}
