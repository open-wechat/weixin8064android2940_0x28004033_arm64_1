package go3;

import android.os.Parcel;
import android.util.Base64;
import com.tencent.mm.autogen.events.AppMsgInsertEvent;
import com.tencent.mm.plugin.scanner.model.OfflineScanContext;
import com.tencent.mm.storage.i8;
import nt0.g9;

/* loaded from: classes7.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f254968a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static int f254969b = -1;

    public final boolean a(int i16, int i17, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (scene.getType() == 233 || scene.getType() == 106 || scene.getType() == 1061) {
            return i16 == 1 || i16 == 2 || i16 == 3 || i16 == 7 || i16 == 8 || i16 == 9;
        }
        return false;
    }

    public final void b(OfflineScanContext context, String showMsg, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(showMsg, "showMsg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "OfflineScan handleNetworkUnconnected needNotifyMessage: %b, context: %s, time: %d", Boolean.valueOf(z16), context, Long.valueOf(context.f149438n));
        OfflineScanContext.CREATOR.getClass();
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        parcelObtain.setDataPosition(0);
        context.writeToParcel(parcelObtain, 0);
        String strEncodeToString = Base64.encodeToString(parcelObtain.marshall(), 0);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "insertOfflineScanMessage", null);
            i8 i8Var = new i8();
            i8Var.G1("notifymessage");
            i8Var.p1(0);
            i8Var.C1(3);
            i8Var.setType(721420337);
            i8Var.h1(g9.p());
            i8Var.g1(strEncodeToString);
            g9.x(i8Var);
            AppMsgInsertEvent appMsgInsertEvent = new AppMsgInsertEvent();
            appMsgInsertEvent.f51334g.f212356a = i8Var;
            appMsgInsertEvent.e();
            return;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_OFFLINE_SCAN_LOCAL_STORAGE_STRING_SYNC;
        Object objM = r2VarD.m(y2Var, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objM;
        if (str.length() > 0) {
            strEncodeToString = str + ',' + strEncodeToString;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "handleNetworkUnconnected toSave string length: %d", Integer.valueOf(strEncodeToString.length()));
        rg0.j1.u().d().x(y2Var, strEncodeToString);
    }
}
