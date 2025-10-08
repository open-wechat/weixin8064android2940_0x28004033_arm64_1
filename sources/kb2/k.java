package kb2;

import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import oh5.f0;
import org.json.JSONException;
import qb2.nc;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f288114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(s sVar) {
        super(1);
        this.f288114d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        m2.j("FinderLiveMicIntercomBo", "startTrtcEnterRoom: " + ((Boolean) obj).booleanValue(), null);
        s sVar = this.f288114d;
        s.t1(sVar);
        v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            v0Var.R().enableMixExternalAudioFrame(false, true);
        }
        sVar.v1().a().postValue(Boolean.TRUE);
        return f0.f319900a;
    }
}
