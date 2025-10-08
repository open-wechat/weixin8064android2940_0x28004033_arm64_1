package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.util.Base64;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import gf5.kb0;
import gf5.vc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.w26;

/* loaded from: classes2.dex */
public final class zd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ie f128491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128492e;

    public zd(ie ieVar, c75.s0 s0Var) {
        this.f128491d = ieVar;
        this.f128492e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List list;
        FinderJumpInfo finderJumpInfoO3;
        Object next;
        wq4.y20 y20Var;
        String necessary_params;
        JSONObject jSONObject;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicLikeUIC$onBindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        ie ieVar = this.f128491d;
        ieVar.getClass();
        c75.s0 s0Var = this.f128492e;
        Object obj = s0Var.f20435i;
        gf5.a20 from = null;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed != null && (list = (List) ieVar.P3().G3(baseFinderFeed.getItemId()).getValue()) != null && (finderJumpInfoO3 = ieVar.O3(baseFinderFeed, list)) != null) {
            y42.l0 l0Var = new y42.l0(finderJumpInfoO3);
            l0Var.f429616f = baseFinderFeed;
            l0Var.f429629s = 23;
            l0Var.f429628r = 16;
            LinkedList<w26> style = finderJumpInfoO3.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                w26 w26Var = (w26) next;
                kotlin.jvm.internal.o.d(w26Var);
                if (ieVar.R3(w26Var)) {
                    break;
                }
            }
            w26 w26Var2 = (w26) next;
            if (w26Var2 != null && (y20Var = (wq4.y20) w26Var2.getCustom(31)) != null) {
                int integer = y20Var.getInteger(6);
                boolean z16 = true;
                if (integer == 1) {
                    y42.t2 t2Var = y42.t2.f429717a;
                    Context context = s0Var.f20431e;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    y42.t2.g(t2Var, context, l0Var, 0, null, 12, null);
                } else if (integer == 2) {
                    NativeInfo native_info = finderJumpInfoO3.getNative_info();
                    if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
                        necessary_params = "";
                    }
                    try {
                        jSONObject = new JSONObject(necessary_params);
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("FinderFeedMusicLikeUIC", e16.getMessage(), null);
                        jSONObject = new JSONObject();
                    }
                    try {
                        string = jSONObject.has("listen_simple_play_info_base64") ? jSONObject.getString("listen_simple_play_info_base64") : null;
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
                        string = null;
                    }
                    if (string == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("FinderFeedMusicLikeUIC", "No listen simpleable info", null);
                    }
                    try {
                        if (!jSONObject.has("listen_ctx_recommend_info_buffer_base64")) {
                            z16 = false;
                        }
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e18);
                    }
                    String string2 = z16 ? jSONObject.getString("listen_ctx_recommend_info_buffer_base64") : null;
                    if (string2 != null) {
                        try {
                            from = new gf5.a20().parseFrom(Base64.decode(string2, 0));
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.e("FinderFeedMusicLikeUIC", th6.getMessage(), null);
                        }
                    }
                    gf5.l20 from2 = new gf5.l20().parseFrom(Base64.decode(string, 0));
                    kb0 kb0Var = new kb0();
                    x74.l lVar = x74.l.f421331a;
                    kotlin.jvm.internal.o.d(from2);
                    kb0Var.j(lVar.s(from2, from));
                    kb0Var.g(UUID.randomUUID().toString());
                    vj.h9 h9VarKa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka();
                    Context activity = ieVar.getActivity();
                    if (activity == null) {
                        activity = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    }
                    Context context2 = activity;
                    kotlin.jvm.internal.o.d(context2);
                    vj.h9.d(h9VarKa, context2, true, kb0Var, new x74.e(null, 0, 1614, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388595, null), null, null, vc0.TingScene_FinderDetailPage, null, 176, null);
                }
                y42.n.b(y42.n.f429654a, ieVar.getContext(), view, l0Var, 0, "feed_jump_carousel", null, null, null, x61.b0.CTRL_INDEX, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicLikeUIC$onBindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
