package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class i extends sk4.f {

    /* renamed from: a */
    public final /* synthetic */ q f365249a;

    public i(q qVar) {
        this.f365249a = qVar;
    }

    @Override // sk4.f
    public void a() {
        q qVar = this.f365249a;
        try {
            qVar.a("onEnterFullscreen", qVar.c());
        } catch (JSONException e16) {
            m2.e(qVar.f365272a, "OnXWebVideoError fail", e16);
        }
    }

    @Override // sk4.f
    public void b() {
        q qVar = this.f365249a;
        try {
            qVar.a("onExitFullscreen", qVar.c());
        } catch (JSONException e16) {
            m2.e(qVar.f365272a, "OnXWebVideoError fail", e16);
        }
    }
}
