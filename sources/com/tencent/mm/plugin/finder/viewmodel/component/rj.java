package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vt2;

/* loaded from: classes2.dex */
public final class rj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f127670d;

    public rj(fl flVar) {
        this.f127670d = flVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderObjectDesc objectDesc;
        vt2 video_tmpl_info;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fl flVar = this.f127670d;
        flVar.getClass();
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("TLPostCamera");
        fk2.k2.f230402a.C(flVar.getActivity(), false, 1);
        if (!xp2.d.f425846a.a("post")) {
            bv4.m mVarC = bv4.n0.c(l00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String string = null;
            int iW4 = l00.e.W4((l00.e) mVarC, flVar.getContext(), null, 2, null);
            if (iW4 == 2) {
                Intent intent = new Intent();
                intent.putExtra("key_create_scene", 1);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ob(flVar.getActivity(), intent);
            } else if (iW4 == 4) {
                tw4.u7.makeText(flVar.getActivity(), flVar.getActivity().getResources().getString(R.string.f45782cc), 1).show();
                flVar.I3(4);
            } else if (iW4 == 5) {
                tw4.u7.makeText(flVar.getActivity(), flVar.getActivity().getResources().getString(R.string.f45781cb), 1).show();
                flVar.I3(5);
            } else if (iW4 == 6) {
                tw4.u7.makeText(flVar.getActivity(), flVar.getActivity().getResources().getString(R.string.f45780ca), 1).show();
                flVar.I3(6);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(flVar.getContext()))) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.HomeActionBarUIC", "getDefaultFinderUsername is null.", null);
            } else {
                AppCompatActivity activity = flVar.getActivity();
                c75.c cVarMc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Mc(flVar.getActivity());
                BaseFinderFeed baseFinderFeed = cVarMc instanceof BaseFinderFeed ? (BaseFinderFeed) cVarMc : null;
                String strN3 = flVar.N3(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L);
                JSONObject jSONObject = strN3 != null ? new JSONObject(strN3) : null;
                Intent intent2 = new Intent();
                rj2.e eVar = new rj2.e(3, 59, 5);
                eVar.f346550d = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("audio_id");
                    if (!Boolean.valueOf(!(strOptString == null || strOptString.length() == 0)).booleanValue()) {
                        strOptString = null;
                    }
                    if (strOptString == null) {
                        strOptString = jSONObject.optString("audioid");
                    }
                    eVar.f346555i = strOptString;
                    intent2.putExtra("KEY_FINDER_SOURCE_AUDIO_ID", strOptString);
                    String strOptString2 = jSONObject.optString("song_id");
                    if (!Boolean.valueOf(!(strOptString2 == null || strOptString2.length() == 0)).booleanValue()) {
                        strOptString2 = null;
                    }
                    if (strOptString2 == null) {
                        strOptString2 = jSONObject.optString("qq_music_song_id");
                    }
                    eVar.f346556j = strOptString2;
                    intent2.putExtra("KEY_FINDER_SOURCE_SONG_ID", strOptString2);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("topics");
                    if (jSONArrayOptJSONArray != null) {
                        if (!Boolean.valueOf(jSONArrayOptJSONArray.length() > 0).booleanValue()) {
                            jSONArrayOptJSONArray = null;
                        }
                        if (jSONArrayOptJSONArray != null) {
                            string = jSONArrayOptJSONArray.getString(0);
                        }
                    }
                    eVar.f346551e = string;
                    intent2.putExtra("KEY_FINDER_SOURCE_TOPIC_NAME", string);
                }
                if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (objectDesc = feedObject2.getObjectDesc()) != null && (video_tmpl_info = objectDesc.getVideo_tmpl_info()) != null) {
                    intent2.putExtra("KEY_FINDER_TARGET_TEMPLATE_ID", video_tmpl_info.f412819d);
                    intent2.putExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", video_tmpl_info.f412820e);
                    eVar.f346557k = video_tmpl_info.f412819d;
                    eVar.f346558l = video_tmpl_info.f412820e;
                }
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).ma(activity, eVar, intent2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
