package is;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.k;
import oh5.f0;

/* loaded from: classes.dex */
public final class b implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f272239d;

    public b(String str) {
        this.f272239d = str;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        m2.j("MicroMsg.AppMsg.AppMsgAttachSyncDownloadFSC", "cancelDownloadAppMsgRecordAttach " + this.f272239d, null);
        return f0.f319900a;
    }
}
