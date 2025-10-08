package j03;

import com.tencent.mm.sdk.platformtools.m2;
import yt4.h0;
import yt4.l0;

/* loaded from: classes10.dex */
public class v implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f275370a;

    public v(p pVar) {
        this.f275370a = pVar;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        h0 h0Var = h0.STORAGE;
        p pVar = this.f275370a;
        if (!zBooleanValue) {
            pVar.getClass();
            if (h0Var.f439632d == h0Var.f439632d) {
                pVar.p(Boolean.FALSE);
                return;
            }
            return;
        }
        pVar.getClass();
        if (h0Var.f439632d == h0Var.f439632d) {
            pVar.f275348n = false;
            if (pVar.i()) {
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "checkPermissionAndQuery: hadMediaStorage", null);
                pVar.o();
            } else {
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "checkPermissionAndQuery: not hadMediaStorage", null);
                pVar.p(Boolean.TRUE);
            }
        }
    }
}
