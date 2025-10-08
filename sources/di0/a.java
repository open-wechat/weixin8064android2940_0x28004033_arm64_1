package di0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.trtc.TRTCCloud;
import java.io.IOException;
import kotlin.jvm.internal.o;
import lf0.d;
import lf0.f;
import lf0.g;
import nt0.kc;
import org.json.JSONException;
import sh0.v;
import wk5.c;
import wq4.lg1;

/* loaded from: classes3.dex */
public final class a implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f211618d;

    public a(b bVar) {
        this.f211618d = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() throws JSONException {
        b bVar = this.f211618d;
        TRTCCloud tRTCCloudR = bVar.R();
        bVar.getClass();
        d dVar = new d();
        dVar.e("userId", bVar.D.f381732f);
        lg1 lg1Var = bVar.M;
        dVar.e("songId", Integer.valueOf(lg1Var != null ? lg1Var.getInteger(0) : 0));
        lg1 lg1Var2 = bVar.M;
        dVar.e("songType", Integer.valueOf(lg1Var2 != null ? lg1Var2.getInteger(2) : 0));
        lg1 lg1Var3 = bVar.M;
        Object string = lg1Var3 != null ? lg1Var3.getString(1) : null;
        if (string == null) {
            string = "";
        }
        dVar.e("listenId", string);
        dVar.e("playStatus", Integer.valueOf(bVar.N ? 1 : 0));
        dVar.e("st", Long.valueOf(kc.c()));
        g gVar = new g();
        try {
            v vVar = v.f356151e;
            gVar.s("wxT", 16);
            gVar.s("d", dVar.toString());
        } catch (IOException | f unused) {
        }
        gVar.toString();
        String string2 = gVar.toString();
        o.f(string2, "toString(...)");
        byte[] bytes = string2.getBytes(c.f393260a);
        o.f(bytes, "getBytes(...)");
        tRTCCloudR.sendSEIMsg(bytes, 1);
        return true;
    }
}
