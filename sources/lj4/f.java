package lj4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public class f implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f298403d;

    public f(e eVar) {
        this.f298403d = eVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        e eVar;
        Bundle bundleExtra;
        if (i16 != 3456 || intent == null || (eVar = this.f298403d) == null || (bundleExtra = intent.getBundleExtra("input_data")) == null) {
            return;
        }
        if (intent.getBooleanExtra("event_type", false)) {
            eVar.g(bundleExtra);
        } else {
            eVar.f(bundleExtra);
        }
    }
}
