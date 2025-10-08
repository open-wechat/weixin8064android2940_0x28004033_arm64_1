package vd4;

import android.database.ContentObserver;
import android.provider.Settings;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class a extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f380973a;

    public a(di5.l lVar) {
        super(null);
        this.f380973a = lVar;
        boolean zA = a();
        id4.b bVarAa = yc4.v.aa();
        bVarAa.f269426f = zA;
        bVarAa.f269427g.postValue(Boolean.valueOf(zA));
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zA));
        }
    }

    public final boolean a() {
        try {
            int i16 = Settings.System.getInt(a3.f181960a.getContentResolver(), "accelerometer_rotation", 0);
            m2.j("MicroMsg.VoIPRenderMgr", "accRotation=" + i16, null);
            return i16 == 0;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        boolean zA = a();
        id4.b bVarAa = yc4.v.aa();
        boolean zA2 = a();
        bVarAa.f269426f = zA2;
        bVarAa.f269427g.postValue(Boolean.valueOf(zA2));
        di5.l lVar = this.f380973a;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zA));
        }
        m2.j("MicroMsg.AccelerometerRotationObserver", "systemRotateLocked now " + zA, null);
    }
}
