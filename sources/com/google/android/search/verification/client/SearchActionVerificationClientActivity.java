package com.google.android.search.verification.client;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.hellhoundlib.activities.HellActivity;

/* loaded from: classes6.dex */
public abstract class SearchActionVerificationClientActivity extends HellActivity {
    public abstract Class B6();

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) B6());
        intent.putExtra("SearchActionVerificationClientExtraIntent", getIntent());
        startService(intent);
        finish();
    }
}
