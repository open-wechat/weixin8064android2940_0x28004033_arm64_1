package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class m1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMLiteAppScheduleData f135368e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f135369f;

    public m1(z0 z0Var, String str, MMLiteAppScheduleData mMLiteAppScheduleData) {
        this.f135369f = z0Var;
        this.f135367d = str;
        this.f135368e = mMLiteAppScheduleData;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        z0 z0Var = this.f135369f;
        String str = this.f135367d;
        MMLiteAppScheduleData mMLiteAppScheduleData = this.f135368e;
        z0Var.N(str, mMLiteAppScheduleData);
        if (mMLiteAppScheduleData.f135269e >= 0) {
            e4 e4Var = new e4(new l1(this), true);
            long j16 = mMLiteAppScheduleData.f135268d * 60 * 60 * 1000;
            e4Var.c(j16, j16);
            ((ConcurrentHashMap) z0Var.f135466m).put(str, e4Var);
        }
        return true;
    }
}
