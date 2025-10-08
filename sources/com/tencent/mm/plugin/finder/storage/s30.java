package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class s30 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f120377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s30(FinderItem finderItem) {
        super(1);
        this.f120377d = finderItem;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        Context context;
        String nickname = (String) obj;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        FinderItem finderItem = this.f120377d;
        WeakReference weakReference = finderItem.getTopicClickExtra().f97027c;
        Context context2 = weakReference != null ? (Context) weakReference.get() : null;
        lf0.g gVar = new lf0.g();
        gVar.o("entry_mode", 1);
        gVar.p("remind_feedid", finderItem.getFeedObject().getId());
        dz0.d2 d2Var = (dz0.d2) paVar;
        d2Var.getClass();
        if (context2 != null) {
            HashMap map = d2Var.f217118f;
            if (map.containsKey(nickname)) {
                FinderContact finderContact = (FinderContact) map.get(nickname);
                String username = finderContact != null ? finderContact.getUsername() : null;
                if (com.tencent.mm.sdk.platformtools.x8.K0(username) || username == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "username nil", null);
                    tw4.u7.makeText(context2, R.string.clo, 0).show();
                } else {
                    d2Var.vb(username, context2, finderItem, context2, gVar);
                }
                context = context2;
            } else {
                context = context2;
                new g32.m1(ph5.b0.c(nickname), null).j().K(new dz0.x1(d2Var, nickname, context2, finderItem, gVar));
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("nickname", nickname);
            } catch (JSONException unused) {
            }
            fk2.p5 p5Var = fk2.p5.f230556a;
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
            fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "link_at_profile", 1, jSONObject, false, 16, null);
        }
        return oh5.f0.f319900a;
    }
}
