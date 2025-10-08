package v94;

import android.app.Activity;
import android.os.Message;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class u implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public static final u f380478d = new u();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        switch (it.what) {
            case 1000:
                try {
                    Object obj = it.obj;
                    WeakReference weakReference = obj instanceof WeakReference ? (WeakReference) obj : null;
                    if (weakReference != null) {
                        s.f380464a.l((Activity) weakReference.get());
                    }
                } catch (Exception e16) {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_START_MONITOR throw Exception " + e16.getMessage(), null);
                }
                return true;
            case 1001:
                try {
                    Object obj2 = it.obj;
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 != null) {
                        s sVar = s.f380464a;
                        m mVar = s.f380465b;
                        if (mVar != null) {
                            mVar.a(str2);
                        }
                    }
                } catch (Exception e17) {
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_FOREGROUND throw Exception " + e17.getMessage(), null);
                }
                return true;
            case 1002:
                try {
                    Object obj3 = it.obj;
                    String str4 = obj3 instanceof String ? (String) obj3 : null;
                    if (str4 != null) {
                        s.f380464a.f(str4);
                    }
                } catch (Exception e18) {
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_BACKGROUND throw Exception " + e18.getMessage(), null);
                }
                return true;
            case 1003:
                try {
                    s sVar2 = s.f380464a;
                    m mVar2 = s.f380465b;
                    if (mVar2 != null) {
                        mVar2.b();
                    }
                } catch (Exception e19) {
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_LAUNCHER_START throw Exception " + e19.getMessage(), null);
                }
                return true;
            case 1004:
                try {
                    Object obj4 = it.obj;
                    h65.b bVar = obj4 instanceof h65.b ? (h65.b) obj4 : null;
                    if (bVar != null) {
                        s sVar3 = s.f380464a;
                        Object objA = bVar.a(0);
                        kotlin.jvm.internal.o.f(objA, "$1(...)");
                        String str7 = (String) objA;
                        Object objA2 = bVar.a(1);
                        kotlin.jvm.internal.o.f(objA2, "$2(...)");
                        String str8 = (String) objA2;
                        m mVar3 = s.f380465b;
                        if (mVar3 != null) {
                            mVar3.i(str7, str8);
                        }
                    }
                } catch (Exception e26) {
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_HELL_MSG_EVENT throw Exception " + e26.getMessage(), null);
                }
                return true;
            case 1005:
                try {
                    Object obj5 = it.obj;
                    String str10 = obj5 instanceof String ? (String) obj5 : null;
                    if (str10 != null) {
                        s sVar4 = s.f380464a;
                        if (s.f380475l) {
                            sVar4.n(str10, false);
                        }
                    }
                } catch (Exception e27) {
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_UPDATE_SESSION throw Exception " + e27.getMessage(), null);
                }
                return true;
            case 1006:
                try {
                    Object obj6 = it.obj;
                    h65.d dVar = obj6 instanceof h65.d ? (h65.d) obj6 : null;
                    if (dVar != null) {
                        s sVar5 = s.f380464a;
                        Object objA3 = dVar.a(0);
                        kotlin.jvm.internal.o.f(objA3, "$1(...)");
                        int iIntValue = ((Number) objA3).intValue();
                        Object objA4 = dVar.a(1);
                        kotlin.jvm.internal.o.f(objA4, "$2(...)");
                        int iIntValue2 = ((Number) objA4).intValue();
                        Object objA5 = dVar.a(2);
                        kotlin.jvm.internal.o.f(objA5, "$3(...)");
                        boolean zBooleanValue = ((Boolean) objA5).booleanValue();
                        Object objA6 = dVar.a(3);
                        kotlin.jvm.internal.o.f(objA6, "$4(...)");
                        sVar5.g(iIntValue, iIntValue2, zBooleanValue, ((Boolean) objA6).booleanValue());
                    }
                } catch (Exception e28) {
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_SWITCH throw Exception " + e28.getMessage(), null);
                }
                return true;
            default:
                try {
                    Object obj7 = it.obj;
                    h65.d dVar2 = obj7 instanceof h65.d ? (h65.d) obj7 : null;
                    if (dVar2 != null) {
                        s sVar6 = s.f380464a;
                        BaseMvvmActivity baseMvvmActivity = (BaseMvvmActivity) ((WeakReference) dVar2.a(0)).get();
                        String str13 = (String) dVar2.a(1);
                        Object objA7 = dVar2.a(2);
                        kotlin.jvm.internal.o.f(objA7, "$3(...)");
                        int iIntValue3 = ((Number) objA7).intValue();
                        Object objA8 = dVar2.a(3);
                        kotlin.jvm.internal.o.f(objA8, "$4(...)");
                        sVar6.h(baseMvvmActivity, str13, iIntValue3, ((Boolean) objA8).booleanValue());
                    }
                } catch (Exception e29) {
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.TopStorySdkReportService", "[handleMessage] MSG_ON_CREATE throw Exception " + e29.getMessage(), null);
                }
                return true;
        }
    }
}
