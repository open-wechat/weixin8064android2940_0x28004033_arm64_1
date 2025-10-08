package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class x6 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f97183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f97184e;

    public x6(FinderItem finderItem, di5.l lVar) {
        this.f97183d = finderItem;
        this.f97184e = lVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        ArrayList<String> arrayList = new ArrayList<>();
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            StringBuilder sb6 = new StringBuilder("share finderObject ");
            FinderItem finderItem = this.f97183d;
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
                bv4.m mVarC = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.L6((qa) mVarC, yc2.i4.f434008m, jSONObject.toString(), null, 4, null);
                r7.f97042a.E(finderItem);
            }
            arrayList = stringArrayListExtra;
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "3");
            bv4.m mVarC2 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.L6((qa) mVarC2, yc2.i4.f434008m, jSONObject2.toString(), null, 4, null);
        }
        di5.l lVar = this.f97184e;
        if (lVar != null) {
            lVar.invoke(arrayList);
        }
    }
}
