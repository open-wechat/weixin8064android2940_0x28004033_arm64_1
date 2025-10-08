package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f127057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f127058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f127059f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f127060g;

    public m(FinderObject finderObject, n nVar, p pVar, int i16) {
        this.f127057d = finderObject;
        this.f127058e = nVar;
        this.f127059f = pVar;
        this.f127060g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String stringExtra;
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderAccountRecommendListConvert$RvAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String username = this.f127057d.getUsername();
        if (username != null) {
            View itemView = this.f127059f.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            n nVar = this.f127058e;
            List list = nVar.f127138e;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList2.add(FinderItem.Companion.a((FinderObject) it.next(), 0));
            }
            Context context = itemView.getContext();
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                FinderItem finderObject = (FinderItem) it5.next();
                ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                kotlin.jvm.internal.o.g(finderObject, "finderObject");
                arrayList3.add(dl2.t.f214868a.p(finderObject));
            }
            Intent intent2 = new Intent();
            int i16 = this.f127060g;
            long id6 = ((FinderItem) arrayList2.get(i16)).getFeedObject().getId();
            fz fzVar = jz.f126821y1;
            kotlin.jvm.internal.o.d(context);
            fz.e(fzVar, context, intent2, id6, null, 0, 0, false, 0, 248, null);
            j42.z.b(intent2, i16, arrayList3, null, null);
            intent2.putExtra("finder_username", username);
            intent2.putExtra("KEY_FINDER_SELF_FLAG", false);
            intent2.putExtra("KEY_FINDER_FEEDID", id6);
            intent2.putExtra("KEY_SPECIFY_COMMENTSCENE", 319);
            z22.x.e(intent2, itemView, 0L, false, false, null, 30, null);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).le(context, intent2);
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity == null || (intent = mMActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("profile_username")) == null) {
                stringExtra = "";
            }
            fk2.p5 p5Var = fk2.p5.f230556a;
            jz jzVarF = fzVar.f(context);
            al2 al2VarJ3 = jzVarF != null ? jzVarF.J3() : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recommend_source_finder_username", stringExtra);
            FinderContact contact = ((FinderItem) arrayList2.get(i16)).getFinderObject().getContact();
            jSONObject.put("finder_nickname", contact != null ? contact.getNickname() : null);
            jSONObject.put("click_item", 2);
            jSONObject.put("finderusername", username);
            jSONObject.put("finder_index", nVar.f127141h + 1);
            jSONObject.put("click_item", 2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("feedid", ah0.v.t(id6));
            jSONObject2.put(oa.b.INDEX, i16);
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            jSONObject.put("feed_info", wk5.i0.r(string, ",", ";", false));
            fk2.p5.e(p5Var, al2VarJ3, "channel_profile_otherfrdfollow_authorcard", 1, jSONObject, false, 16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAccountRecommendListConvert$RvAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
