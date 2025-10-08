package eu4;

import com.tencent.mm.autogen.mmdata.rpt.SystemAutorizationPopupWindowStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import vn.w0;
import yt4.e1;
import yt4.n0;

/* loaded from: classes8.dex */
public final class h {

    /* renamed from: a */
    public static final h f224079a = new h();

    public static /* synthetic */ void b(h hVar, long j16, Long l16, Long l17, Boolean bool, int i16, Object obj) {
        Long l18 = (i16 & 2) != 0 ? -1L : l16;
        Long l19 = (i16 & 4) != 0 ? -1L : l17;
        if ((i16 & 8) != 0) {
            bool = Boolean.FALSE;
        }
        hVar.a(j16, l18, l19, bool);
    }

    public final void a(long j16, Long l16, Long l17, Boolean bool) {
        SystemAutorizationPopupWindowStruct systemAutorizationPopupWindowStruct = new SystemAutorizationPopupWindowStruct();
        systemAutorizationPopupWindowStruct.f58102d = j16;
        if (l16 != null) {
            long jLongValue = l16.longValue();
            if (jLongValue != -1) {
                systemAutorizationPopupWindowStruct.f58103e = jLongValue;
            }
        }
        if (l17 != null) {
            long jLongValue2 = l17.longValue();
            if (jLongValue2 != -1) {
                systemAutorizationPopupWindowStruct.f58104f = jLongValue2;
            }
        }
        systemAutorizationPopupWindowStruct.f58105g = systemAutorizationPopupWindowStruct.b("DeviceID", w0.c(), true);
        if (o.b(bool, Boolean.TRUE)) {
            systemAutorizationPopupWindowStruct.f58106h = systemAutorizationPopupWindowStruct.b("CurrentPrivacyFullStatus", ((e1) ((n0) bv4.n0.c(n0.class))).ya(), true);
        }
        systemAutorizationPopupWindowStruct.k();
        m2.j("Micro.SettingPermissionReporter", "[reportDialogAction] action = " + j16 + ", bizType = " + l17 + "\uff0c privacyType = " + l16, null);
    }
}
