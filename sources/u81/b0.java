package u81;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public final class b0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f371312a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c1 c1Var, di5.l lVar) {
        super(c1Var);
        this.f371312a = lVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        if (eVar != null) {
            m2.e("MicroMsg.VideoCast.VideoCastController", "get volume  fail" + eVar.f388634c, null);
        }
    }

    @Override // v21.a
    public void b(w21.e response) {
        w21.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        Map map = response.f388636b;
        String str = (map == null || (aVar = (w21.a) map.get("CurrentVolume")) == null) ? null : aVar.f388628a;
        if (!TextUtils.isEmpty(str)) {
            j jVar = new j(true);
            kotlin.jvm.internal.o.d(str);
            jVar.f371357a = Integer.valueOf(Integer.parseInt(str));
            this.f371312a.invoke(jVar);
        }
        m2.j("MicroMsg.VideoCast.VideoCastController", "get volume success : " + str, null);
    }
}
