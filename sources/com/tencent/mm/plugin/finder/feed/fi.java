package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class fi implements com.tencent.mm.ui.rc {

    /* renamed from: a */
    public final /* synthetic */ FinderItem f100863a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f100864b;

    public fi(FinderItem finderItem, di5.l lVar) {
        this.f100863a = finderItem;
        this.f100864b = lVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) throws JSONException {
        ArrayList<String> arrayList = new ArrayList<>();
        if (i16 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            StringBuilder sb6 = new StringBuilder("share finderObject ");
            FinderItem finderItem = this.f100863a;
            sb6.append(finderItem.getId());
            sb6.append(" to ");
            sb6.append(stringArrayListExtra);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
            ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().h(stringArrayListExtra);
            if (!stringArrayListExtra.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                Iterator<String> it = stringArrayListExtra.iterator();
                String strSubstring = "";
                while (it.hasNext()) {
                    strSubstring = strSubstring + it.next() + ';';
                }
                if (wk5.i0.m(strSubstring, ";", false, 2, null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                }
                jSONObject.put("type", "1");
                jSONObject.put(gl.d4.COL_USERNAME, strSubstring);
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434008m, jSONObject.toString(), null, 4, null);
                com.tencent.mm.plugin.finder.assist.r7.f97042a.E(finderItem);
            }
            arrayList = stringArrayListExtra;
        } else {
            hi.b(hi.f101066a);
        }
        di5.l lVar = this.f100864b;
        if (lVar != null) {
            lVar.invoke(arrayList);
        }
    }
}
