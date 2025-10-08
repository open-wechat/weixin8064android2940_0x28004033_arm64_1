package fm3;

import android.net.Uri;
import c8.h0;
import com.tencent.mm.vfs.w6;
import oh5.f0;

/* loaded from: classes15.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f231811e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, long j16) {
        super(0);
        this.f231810d = jVar;
        this.f231811e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f231810d;
        t8.w wVar = new t8.w(Uri.parse(w6.i(jVar.f231822a.f342884t, false)), new h9.w(), new g8.c(), null, null);
        h0 h0Var = jVar.f231821f;
        if (h0Var != null) {
            ((c8.k) h0Var.f20504b).j(wVar);
        }
        h0 h0Var2 = jVar.f231821f;
        if (h0Var2 != null) {
            h0Var2.seekTo(this.f231811e);
        }
        h0 h0Var3 = jVar.f231821f;
        if (h0Var3 != null) {
            h0Var3.j(jVar.f231822a.f342876l ? 1 : 0);
        }
        return f0.f319900a;
    }
}
