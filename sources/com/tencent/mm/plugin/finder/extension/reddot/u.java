package com.tencent.mm.plugin.finder.extension.reddot;

import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f100143a;

    public u(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f100143a = "Finder.MentionEntranceExposeHandler";
    }

    public final void a() {
        oh5.f0 f0Var;
        int iOptInt;
        int iOptInt2;
        k9 k9Var = k9.f99846a;
        j9 j9Var = (j9) k9.Q.getValue();
        String str = this.f100143a;
        if (j9Var != null) {
            if (j9Var.f99557a) {
                kr2 kr2Var = j9Var.f99558b;
                int i16 = kr2Var != null ? kr2Var.f403373e : 0;
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_MENTION_ENTRANCE_LAST_EXPOSE_INFO_STRING_SYNC;
                String strV = r2VarD.v(y2Var, "");
                try {
                    int iE = kc.e();
                    if (strV == null || strV.length() == 0) {
                        iOptInt = 0;
                        iOptInt2 = 0;
                    } else {
                        JSONObject jSONObject = new JSONObject(strV);
                        iOptInt = jSONObject.optInt("LATEST_FINDER_MENTION_EXPOSE_NUM");
                        iOptInt2 = jSONObject.optInt("LATEST_FINDER_MENTION_EXPOSE_TIME");
                    }
                    if (iOptInt != i16) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("LATEST_FINDER_MENTION_EXPOSE_NUM", i16);
                        jSONObject2.put("LATEST_FINDER_MENTION_EXPOSE_TIME", iE);
                        rg0.j1.u().d().x(y2Var, jSONObject2.toString());
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str, "updateFinderMentionEntranceExposeInfo count:" + i16 + " now:" + iE + " latestCount:" + iOptInt + " latestTime:" + iOptInt2 + '!', null);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n(str, e16, "updateFinderMentionEntranceExposeInfo count:" + i16, new Object[0]);
                }
            } else {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_MENTION_ENTRANCE_LAST_EXPOSE_INFO_STRING_SYNC, "");
                com.tencent.mm.sdk.platformtools.m2.j(str, "updateFinderMentionEntranceExposeInfo clear info!", null);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "updateFinderMentionEntranceExposeInfo but finderMessageEntrance value is null!", null);
        }
    }
}
