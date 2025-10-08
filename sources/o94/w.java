package o94;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.gh3;

/* loaded from: classes.dex */
public class w implements u0 {

    /* renamed from: d */
    public final /* synthetic */ k94.d f317457d;

    /* renamed from: e */
    public final /* synthetic */ Context f317458e;

    public w(k94.d dVar, Context context) {
        this.f317457d = dVar;
        this.f317458e = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        s1 s1VarD = j1.d();
        this.f317457d.getClass();
        s1VarD.s(2830, this);
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.TopStory.TopStoryUILogic", "goUserProfile failed, NetSceneTopStoryGetUsername errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        String str2 = ((gh3) ((k94.d) n1Var).f287849e.f66621b.f66604a).f399905d;
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str2);
        intent.putExtra("Contact_Scene", 3);
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        oq4.l.j(this.f317458e, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
