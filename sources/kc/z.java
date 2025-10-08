package kc;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class z implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f288321d;

    public z(di5.p pVar) {
        this.f288321d = pVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        this.f288321d.invoke(d.f288290a.g(intent, i17), Boolean.FALSE);
    }
}
