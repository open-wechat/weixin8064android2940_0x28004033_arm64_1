package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.database.Cursor;
import gl.u7;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class i1 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f73469d = {"appId", "wechatToken"};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f73470e = {"appId", "versionType"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f73471f = {ht4.l0.getCreateSQLs(MonitoredBluetoothDeviceInfo.A, "MonitoredBluetoothDeviceInfoV2")};

    static {
        String[] strArr = {"wechatToken", "appId"};
        StringBuilder sb6 = new StringBuilder(", PRIMARY KEY ( ");
        int i16 = 0;
        int i17 = 0;
        while (i16 < 2) {
            String str = strArr[i16];
            int i18 = i17 + 1;
            if (i17 == 0) {
                sb6.append(str);
            } else {
                sb6.append(", " + str);
            }
            i16++;
            i17 = i18;
        }
        sb6.append(" )");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        MonitoredBluetoothDeviceInfo.A.f264829e += string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(ht4.i0 db6) {
        super(db6, MonitoredBluetoothDeviceInfo.A, "MonitoredBluetoothDeviceInfoV2", u7.f252897o);
        kotlin.jvm.internal.o.g(db6, "db");
        ((rd5.t0) rd5.t0.f344539d).p(new h1(this, db6));
    }

    public final synchronized List G0(String str, int i16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllAppInfo, appId: " + str + ", versionType: " + i16);
        Cursor cursorRawQuery = rawQuery("SELECT * FROM " + getTableName() + " WHERE appId = '" + str + "' AND versionType = " + i16, new String[0]);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                arrayList2 = new ArrayList();
                do {
                    MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = new MonitoredBluetoothDeviceInfo();
                    monitoredBluetoothDeviceInfo.convertFrom(cursorRawQuery);
                    arrayList2.add(monitoredBluetoothDeviceInfo);
                } while (cursorRawQuery.moveToNext());
                cursorRawQuery.close();
            } else {
                aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllAppInfo, allCursor moveToFirst fail");
                arrayList2 = null;
            }
            arrayList = arrayList2 != null ? arrayList2 : null;
        }
        p21.a.f323746a.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllAppInfo, allCursor is null");
        return arrayList;
    }

    public final synchronized List x0(String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllAppInfo, appId: " + str);
        Cursor cursorRawQuery = rawQuery("SELECT * FROM " + getTableName() + " WHERE appId = '" + str + '\'', new String[0]);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                arrayList2 = new ArrayList();
                do {
                    MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = new MonitoredBluetoothDeviceInfo();
                    monitoredBluetoothDeviceInfo.convertFrom(cursorRawQuery);
                    arrayList2.add(monitoredBluetoothDeviceInfo);
                } while (cursorRawQuery.moveToNext());
                cursorRawQuery.close();
            } else {
                aVar.a("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllAppInfo, allCursor moveToFirst fail");
                arrayList2 = null;
            }
            arrayList = arrayList2 != null ? arrayList2 : null;
        }
        p21.a.f323746a.b("MicroMsg.AppBrand.MonitoredBluetoothDeviceInfoStorage", "getAllAppInfo, allCursor is null");
        return arrayList;
    }
}
