package e03;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import k94.d;
import oq4.l;
import org.json.JSONException;
import rg0.j1;
import wq4.gh3;
import xa0.y;

/* loaded from: classes.dex */
public class b implements u0 {

    /* renamed from: d */
    public final /* synthetic */ y f217656d;

    /* renamed from: e */
    public final /* synthetic */ c f217657e;

    public b(c cVar, y yVar) {
        this.f217657e = cVar;
        this.f217656d = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        s1 s1VarD = j1.d();
        this.f217656d.getClass();
        s1VarD.s(2830, this);
        c cVar = this.f217657e;
        if (i16 != 0 || i17 != 0) {
            cVar.f134947f.a("goUserProfile failed");
            m2.e("LiteAppJsApiOpenProfileWithOpenId", "goUserProfile failed, NetSceneTopStoryGetUsername errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        String str2 = ((gh3) ((d) ((y) n1Var)).f287849e.f66621b.f66604a).f399905d;
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str2);
        intent.putExtra("Contact_Scene", 3);
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        l.j(a3.f181960a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        cVar.f134947f.b();
    }
}
