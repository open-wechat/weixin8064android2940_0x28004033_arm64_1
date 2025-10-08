package kc;

import android.content.Intent;
import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class a implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f288288a;

    public a(di5.p pVar) {
        this.f288288a = pVar;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        Bundle extras;
        JSONObject jSONObjectG = d.f288290a.g(intent, i17);
        jSONObjectG.put("selectUserId", (intent == null || (extras = intent.getExtras()) == null) ? null : extras.get("Select_Conv_User"));
        this.f288288a.invoke(jSONObjectG, Boolean.FALSE);
    }
}
