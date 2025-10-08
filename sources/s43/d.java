package s43;

import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import yo.u0;

/* loaded from: classes3.dex */
public final class d implements zy0.d {

    /* renamed from: a */
    public final /* synthetic */ g f351776a;

    public d(g gVar) {
        this.f351776a = gVar;
    }

    @Override // zy0.d
    public void a(long j16, int i16) {
        Object[] objArr = {Long.valueOf(j16), Integer.valueOf(i16)};
        g gVar = this.f351776a;
        gVar.J("onParseVideoError >> mediaId: %d, errCode: %d", objArr);
        gVar.M(gVar.F().getString(R.string.fjg));
    }

    @Override // zy0.d
    public void b(long j16, u0 videoMetaData) {
        o.g(videoMetaData, "videoMetaData");
        this.f351776a.J("onParseVideoSuccess >> mediaId: " + j16 + " w-h:(" + Integer.valueOf(videoMetaData.f438082e) + '-' + Integer.valueOf(videoMetaData.f438081d) + ')', new Object[0]);
    }
}
