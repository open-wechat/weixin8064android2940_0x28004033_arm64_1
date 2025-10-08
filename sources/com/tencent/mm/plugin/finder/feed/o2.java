package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.cd2;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderItem f102749d;

    /* renamed from: e */
    public final /* synthetic */ int f102750e;

    /* renamed from: f */
    public final /* synthetic */ q2 f102751f;

    /* renamed from: g */
    public final /* synthetic */ BaseFinderFeed f102752g;

    /* renamed from: h */
    public final /* synthetic */ Intent f102753h;

    /* renamed from: i */
    public final /* synthetic */ View f102754i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(FinderItem finderItem, int i16, q2 q2Var, BaseFinderFeed baseFinderFeed, Intent intent, View view) {
        super(0);
        this.f102749d = finderItem;
        this.f102750e = i16;
        this.f102751f = q2Var;
        this.f102752g = baseFinderFeed;
        this.f102753h = intent;
        this.f102754i = view;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Object obj;
        al2 al2VarJ3;
        al2 al2Var;
        sw0 sw0Var;
        StringBuilder sb6 = new StringBuilder("onGridItemClick, id:");
        FinderItem finderItem = this.f102749d;
        sb6.append(finderItem.getId());
        sb6.append(", fixPos:");
        sb6.append(this.f102750e);
        sb6.append(" mediaTabType:");
        q2 q2Var = this.f102751f;
        sb6.append(q2Var.f102933u);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFeedUIContract.TopicFeedViewCallback", sb6.toString(), null);
        BaseFinderFeed baseFinderFeed = this.f102752g;
        long itemId = baseFinderFeed.getItemId();
        int i16 = q2Var.f102925m;
        fk2.s5 s5VarCa = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Ca(itemId, i16 != 1 ? i16 != 15 ? 0 : x51.f.CTRL_INDEX : 9);
        MMActivity mMActivity = q2Var.f100458d;
        if (s5VarCa != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("songid", mMActivity.getIntent().getStringExtra("key_song_id"));
                q2Var.g(jSONObject);
                cd2 cd2Var = s5VarCa.f230623a;
                g32.i4 i4Var = g32.i4.f235504a;
                String string = cd2Var.getString(5);
                if (string == null) {
                    string = "";
                }
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                cd2Var.set(5, g32.i4.l(i4Var, string, string2, false, 4, null));
            } catch (JSONException unused) {
            }
        }
        com.tencent.mm.plugin.finder.viewmodel.component.fz.e(com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1, q2Var.f100458d, this.f102753h, 0L, null, 0, 0, false, 0, 252, null);
        z22.x.e(this.f102753h, this.f102754i, 0L, false, false, z22.u.ya(z22.u.f441242d, q2Var.getRecyclerView(), baseFinderFeed.getItemId(), q2Var.e().f102684e.f261755d, null, 8, null), 14, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(mMActivity, this.f102753h);
        long id6 = finderItem.getId();
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ia(id6, 2);
        if (q2Var.f102925m != 7 || (obj = q2Var.f102930r) == null) {
            obj = mMActivity;
        }
        if (obj instanceof AppCompatActivity) {
            Context context = (Context) obj;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
            if (jzVar != null) {
                al2VarJ3 = jzVar.J3();
                al2Var = al2VarJ3;
            }
            al2Var = null;
        } else {
            if (obj instanceof Fragment) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b((Fragment) obj).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                al2Var = al2VarJ3;
            }
            al2Var = null;
        }
        if (al2Var != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                vr2 vr2Var = q2Var.f102927o;
                if (vr2Var != null && (sw0Var = (sw0) vr2Var.getCustom(16)) != null) {
                    jSONObject2.put("activityid", ah0.v.t(sw0Var.getLong(0)));
                }
                jSONObject2.put("tab_type", q2Var.f102929q);
                String stringExtra = mMActivity.getIntent().getStringExtra("key_song_id");
                if (!(stringExtra == null || stringExtra.length() == 0)) {
                    jSONObject2.put("songid", stringExtra);
                }
                q2Var.g(jSONObject2);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderTopicFeedUIContract.TopicFeedViewCallback", e16.getMessage(), null);
            }
            String string3 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.vb((fk2.f3) mVarC, al2Var, id6, q2Var.getRecyclerView(), q2Var.f102929q, wk5.i0.r(string3, ",", ";", false), 0L, null, 96, null);
        }
        kl2.b.f291323a.a(q2Var.f100458d, "video_card", 1, finderItem.getId(), q2Var.f102928p, q2Var.f102926n);
        fk2.i0.f230361a.a(mMActivity, baseFinderFeed, 18);
        return oh5.f0.f319900a;
    }
}
