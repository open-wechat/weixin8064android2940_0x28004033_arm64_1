package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.sdk.platformtools.d4;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class l1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ m1 f135366d;

    public l1(m1 m1Var) {
        this.f135366d = m1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        m1 m1Var = this.f135366d;
        m1Var.f135369f.N(m1Var.f135367d, m1Var.f135368e);
        return true;
    }
}
