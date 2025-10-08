package g10;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.storage.i8;
import gb0.i1;
import hb0.p0;
import hb0.s0;
import hb0.v0;
import java.util.List;
import kotlinx.coroutines.y0;

/* loaded from: classes3.dex */
public final class k0 implements s0 {

    /* renamed from: d */
    public final List f234955d;

    /* renamed from: e */
    public final t2 f234956e;

    /* renamed from: f */
    public final i8 f234957f;

    public k0(List usernameList, t2 videoInfo, i8 i8Var) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        kotlin.jvm.internal.o.g(videoInfo, "videoInfo");
        this.f234955d = usernameList;
        this.f234956e = videoInfo;
        this.f234957f = i8Var;
    }

    @Override // hb0.s0
    public void l(p0 p0Var) {
        if (p0Var != null) {
            ((i1) ((v0) n0.c(v0.class))).getClass();
            t2 t2VarG = b3.g(p0Var.f260401a);
            if (t2VarG == null || t2VarG.f9972i != 199) {
                return;
            }
            String strD = t2VarG.d();
            t2 videoInfo = this.f234956e;
            if (kotlin.jvm.internal.o.b(strD, videoInfo.d())) {
                List usernameList = this.f234955d;
                kotlin.jvm.internal.o.g(usernameList, "usernameList");
                kotlin.jvm.internal.o.g(videoInfo, "videoInfo");
                kotlinx.coroutines.l.d(y0.b(), null, null, new g0(usernameList, this.f234957f, videoInfo, null), 3, null);
            }
        }
    }
}
