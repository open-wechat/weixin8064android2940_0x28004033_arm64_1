package kc;

import android.content.Intent;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class n implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f288304a;

    public n(di5.p pVar) {
        this.f288304a = pVar;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        this.f288304a.invoke(d.f288290a.g(intent, i17), Boolean.FALSE);
    }
}
