package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes4.dex */
public class k extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f72430d = {ht4.l0.getCreateSQLs(j.f72424z, "AppBrandBackgroundFetchData")};

    public k(ht4.i0 i0Var) {
        super(i0Var, j.f72424z, "AppBrandBackgroundFetchData", null);
    }

    public boolean S5(String str, int i16) {
        if (x8.K0(str)) {
            return true;
        }
        j jVar = new j();
        jVar.field_username = str;
        jVar.field_fetchType = i16;
        return super.delete(jVar, d4.COL_USERNAME, "fetchType");
    }

    public AppBrandBackgroundFetchDataParcel U3(String str, int i16) {
        if (x8.K0(str)) {
            return null;
        }
        j jVar = new j();
        jVar.field_username = str;
        jVar.field_fetchType = i16;
        if (!super.get(jVar, d4.COL_USERNAME, "fetchType")) {
            return null;
        }
        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel = new AppBrandBackgroundFetchDataParcel();
        appBrandBackgroundFetchDataParcel.f72360d = jVar.field_username;
        appBrandBackgroundFetchDataParcel.f72361e = jVar.field_fetchType;
        appBrandBackgroundFetchDataParcel.f72362f = jVar.field_path;
        appBrandBackgroundFetchDataParcel.f72363g = jVar.field_query;
        appBrandBackgroundFetchDataParcel.f72364h = jVar.field_data;
        appBrandBackgroundFetchDataParcel.f72365i = jVar.field_scene;
        appBrandBackgroundFetchDataParcel.f72366m = jVar.field_updateTime;
        return appBrandBackgroundFetchDataParcel;
    }

    public boolean x0(String str, int i16, String str2, String str3, String str4, int i17, long j16) {
        if (x8.K0(str)) {
            return true;
        }
        j jVar = new j();
        jVar.field_username = str;
        jVar.field_fetchType = i16;
        jVar.field_data = str2;
        jVar.field_path = str3;
        jVar.field_query = str4;
        jVar.field_scene = i17;
        jVar.field_updateTime = j16;
        j jVar2 = null;
        if (!x8.K0(str)) {
            j jVar3 = new j();
            jVar3.field_username = str;
            jVar3.field_fetchType = i16;
            if (super.get(jVar3, d4.COL_USERNAME, "fetchType")) {
                jVar2 = jVar3;
            }
        }
        return jVar2 == null ? super.insert(jVar) : super.update(jVar, d4.COL_USERNAME, "fetchType");
    }
}
