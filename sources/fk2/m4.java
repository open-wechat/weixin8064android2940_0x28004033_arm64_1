package fk2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.gm6;
import wq4.wt2;

/* loaded from: classes2.dex */
public final class m4 extends r4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230523p = false;
    }

    @Override // fk2.r4
    public t4 B0(h42.x event, h42.q data) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        sf2.j5 j5Var = data.f258958a;
        return j5Var instanceof BaseFinderFeed ? super.B0(event, data) : new t4(j5Var.getItemId(), event.f258917b, data.f258958a);
    }

    @Override // fk2.r4
    public JSONObject C0(t4 record) throws JSONException {
        String username;
        gm6 gm6Var;
        kotlin.jvm.internal.o.g(record, "record");
        JSONObject jSONObject = new JSONObject();
        sf2.j5 j5Var = record.f230646d;
        if (j5Var instanceof sf2.c5) {
            try {
                jSONObject.put("page_type", "profile_mj_template");
                wt2 wt2Var = (wt2) ((sf2.c5) j5Var).f355295d.getCustom(23);
                String str = (wt2Var == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null) ? null : gm6Var.f400051d;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                jSONObject.put("templateid", str);
                MMFragmentActivity activity = this.f230517g;
                kotlin.jvm.internal.o.g(activity, "activity");
                com.tencent.mm.plugin.finder.profile.uic.n2 n2Var = (com.tencent.mm.plugin.finder.profile.uic.n2) d05.z.f207384a.a(activity).e(com.tencent.mm.plugin.finder.profile.uic.n2.class);
                if (n2Var != null && (username = n2Var.getUsername()) != null) {
                    str2 = username;
                }
                jSONObject.put("finderusername", str2);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderTemplateTwoFeedFlowReporter", e16.getMessage(), null);
            }
        }
        return jSONObject;
    }

    @Override // fk2.r4
    public void D0(String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (kotlin.jvm.internal.o.b(invokeSource, "onRelease")) {
            return;
        }
        super.D0(invokeSource);
    }

    @Override // fk2.r4, fk2.o0, h42.d
    public void n0(h42.a event) throws JSONException {
        kotlin.jvm.internal.o.g(event, "event");
        super.n0(event);
    }

    @Override // fk2.r4, fk2.o0, h42.d
    public void o0() {
        super.o0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderTemplateTwoFeedFlowReporter", "onRelease", null);
    }

    @Override // fk2.r4, fk2.o0
    public void x0() {
        if (this.f230523p) {
            super.x0();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderTemplateTwoFeedFlowReporter", "onInvisible", null);
        }
    }
}
