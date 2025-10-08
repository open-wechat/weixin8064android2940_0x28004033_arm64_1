package v85;

import android.database.ContentObserver;
import android.provider.Settings;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;

/* loaded from: classes6.dex */
public final class a extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final l f380245a;

    public a(l lVar) {
        super(null);
        this.f380245a = lVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        boolean z17 = Settings.System.getInt(a3.f181960a.getContentResolver(), "accelerometer_rotation", 0) == 0;
        l lVar = this.f380245a;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z17));
        }
        m2.j("MicroMsg.AccelerometerRotationObserver", "onChange: " + z17, null);
    }
}
