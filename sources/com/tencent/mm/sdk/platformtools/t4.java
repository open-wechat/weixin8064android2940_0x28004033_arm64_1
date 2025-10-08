package com.tencent.mm.sdk.platformtools;

import android.database.MatrixCursor;
import android.os.Bundle;

/* loaded from: classes9.dex */
public final class t4 extends MatrixCursor {

    /* renamed from: d, reason: collision with root package name */
    public Bundle f182503d;

    public t4(Bundle bundle) {
        super(new String[0], 0);
        this.f182503d = bundle;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public Bundle getExtras() {
        return this.f182503d;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public Bundle respond(Bundle bundle) {
        this.f182503d = bundle;
        return bundle;
    }
}
