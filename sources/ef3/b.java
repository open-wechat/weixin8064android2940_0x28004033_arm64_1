package ef3;

import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.api.TPOptionalID;
import oh3.l0;
import rg0.j1;
import rn0.q;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f220872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f220873e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f220874f;

    public b(c cVar, i8 i8Var, q qVar) {
        this.f220874f = cVar;
        this.f220872d = i8Var;
        this.f220873e = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f220874f;
        d dVar = cVar.f220875d;
        i8 i8Var = this.f220872d;
        dVar.f220877e = new l0(i8Var.getMsgId(), i8Var.V0(), this.f220873e.f347459o, null);
        cVar.f220875d.f220877e.f319753y = 3;
        j1.d().a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, cVar.f220875d);
        j1.d().g(cVar.f220875d.f220877e);
    }
}
