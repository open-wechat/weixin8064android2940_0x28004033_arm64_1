package g02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.f3;
import hu0.j1;
import kotlin.coroutines.Continuation;
import vz1.s1;

/* loaded from: classes10.dex */
public final class g implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f234593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f234594e;

    public g(String str, kotlinx.coroutines.x0 x0Var, p pVar) {
        this.f234593d = str;
        this.f234594e = pVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        j1 j1Var = (j1) obj;
        m2.j("MicroMsg.Fav.FavCdnDownloadServiceFSC", "cancelTask " + j1Var.f264993a + ' ' + j1Var.f264994b + ' ' + j1Var.f264995c, null);
        s1 s1Var = (s1) f3.y0(this.f234593d).o(i02.e.d() ? i02.e.f265980a.c() : i02.e.f265980a.a(), s1.class);
        if (s1Var != null) {
            this.f234594e.I3(s1Var);
        } else {
            dm.l lVar = j1Var.f264996d;
            if (lVar != null) {
                w6.f(lVar.field_fullpath);
                m2.j("MicroMsg.Fav.FavCdnDownloadServiceFSC", "cancel task delete temp file " + lVar.field_fullpath, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
