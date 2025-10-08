package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.sdk.platformtools.d4;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class k1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMLiteAppScheduleData f135359e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f135360f;

    public k1(z0 z0Var, String str, MMLiteAppScheduleData mMLiteAppScheduleData) {
        this.f135360f = z0Var;
        this.f135358d = str;
        this.f135359e = mMLiteAppScheduleData;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        this.f135360f.N(this.f135358d, this.f135359e);
        return true;
    }
}
