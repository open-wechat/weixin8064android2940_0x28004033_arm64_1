package dz0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.j51;

/* loaded from: classes2.dex */
public final class x1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f217500a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f217501b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f217502c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f217503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f217504e;

    public x1(d2 d2Var, String str, Context context, FinderItem finderItem, JSONObject jSONObject) {
        this.f217500a = d2Var;
        this.f217501b = str;
        this.f217502c = context;
        this.f217503d = finderItem;
        this.f217504e = jSONObject;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        String username;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            LinkedList list = ((j51) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getContactList(...)");
            FinderContact finderContact = (FinderContact) ph5.n0.X(list);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            String str = username;
            HashMap map = this.f217500a.f217118f;
            LinkedList list2 = ((j51) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list2, "getContactList(...)");
            map.put(this.f217501b, ph5.n0.X(list2));
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "username nil", null);
                tw4.u7.makeText(this.f217502c, R.string.clo, 0).show();
            } else {
                d2 d2Var = this.f217500a;
                Context context = this.f217502c;
                d2Var.vb(str, context, this.f217503d, context, this.f217504e);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommonService", "cgi failed.", null);
        }
        return oh5.f0.f319900a;
    }
}
