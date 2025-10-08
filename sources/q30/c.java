package q30;

import bv4.n0;
import c30.i;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import d30.c0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c implements e30.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f332818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f332819b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f332820c;

    public c(e0 e0Var, h0 h0Var, String str) {
        this.f332818a = e0Var;
        this.f332819b = h0Var;
        this.f332820c = str;
    }

    @Override // e30.a
    public void a(e30.b event) {
        o.g(event, "event");
        if (event.f218101b == e30.c.f218104e) {
            e30.e eVar = event.f218102c;
            if ((eVar != null ? eVar.f218122a : null) == e30.f.f218124d) {
                int iL = (int) w6.l((String) this.f332819b.f292782d);
                e0 e0Var = this.f332818a;
                e0Var.D(iL);
                e0Var.z(e0Var.f66879d);
                e0Var.m(this.f332820c);
                ((i) ((c0) n0.c(c0.class))).getClass();
                c2.ya().a7(Long.valueOf(e0Var.f66876a), e0Var);
                m2.j("MicroMsg.ImgDownload.MsgImgSyncDownloadFSC", "update mid imgInfo: " + e0Var.f66891p + ", " + e0Var.f66889n + ' ' + e0Var.f66876a + ' ' + e0Var.f66878c + ' ' + e0Var.f66879d + ' ' + e0Var.f66880e, null);
            }
        }
    }
}
