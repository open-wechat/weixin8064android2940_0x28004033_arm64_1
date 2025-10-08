package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.sdk.platformtools.d4;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class p1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMLiteAppScheduleData f135382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f135383f;

    public p1(z0 z0Var, String str, MMLiteAppScheduleData mMLiteAppScheduleData) {
        this.f135383f = z0Var;
        this.f135381d = str;
        this.f135382e = mMLiteAppScheduleData;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        this.f135383f.N(this.f135381d, this.f135382e);
        return true;
    }
}
