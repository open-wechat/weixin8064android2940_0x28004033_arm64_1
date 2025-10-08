package ip4;

import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import ct4.f0;
import ct4.r;
import ct4.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wk5.i0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lip4/j;", "Lct4/f0;", "Lip4/k;", "Lft4/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class j extends f0<k, ft4.b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(z zVar, ft4.b bVar, Continuation continuation) {
        vv.b bVar2 = (vv.b) h().i("send_msg_params");
        m2.j("MicroMsg.SendFilePPC.SendFileMsgPreProcessPPC", "preprocess " + bVar2.f386251b, null);
        if (!x8.K0(bVar2.f386251b)) {
            String strE = x8.K0(bVar2.f386252c) ? t0.e(t0.j(), w6.r(bVar2.f386251b), w6.o(bVar2.f386251b)) : t0.e(t0.j(), bVar2.f386252c, "");
            if (w6.d(bVar2.f386251b, strE, true) <= 0) {
                return new a("SendFileMsgPreProcessPPC: Error copy file");
            }
            String str = bVar2.f386251b;
            String absolutePath = a3.f181960a.getCacheDir().getAbsolutePath();
            o.f(absolutePath, "getAbsolutePath(...)");
            if (i0.x(str, absolutePath, false, 2, null) && bVar2.f386253d) {
                w6.h(bVar2.f386251b);
                m2.j("MicroMsg.SendFilePPC.SendFileMsgPreProcessPPC", "preprocess delete temp file " + bVar2.f386251b, null);
            }
            h().l("file_save_path", strE);
        }
        return new i();
    }
}
