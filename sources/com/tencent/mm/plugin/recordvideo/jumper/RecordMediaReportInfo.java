package com.tencent.mm.plugin.recordvideo.jumper;

import android.os.Parcel;
import android.os.Parcelable;
import gi3.h;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class RecordMediaReportInfo implements Parcelable {
    public static final Parcelable.Creator<RecordMediaReportInfo> CREATOR = new h();

    /* renamed from: d */
    public final HashMap f146475d;

    public RecordMediaReportInfo() {
        this.f146475d = new HashMap();
    }

    public void a(String str) {
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.f146475d.put(next, jSONObject.get(next));
            }
        } catch (JSONException unused) {
        }
    }

    public Object b(String str, Object obj) {
        HashMap map = this.f146475d;
        return map.get(str) != null ? map.get(str) : obj;
    }

    public void c(String str, Object obj) {
        this.f146475d.put(str, obj);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeSerializable(this.f146475d);
    }

    public RecordMediaReportInfo(Parcel parcel) {
        this.f146475d = new HashMap();
        this.f146475d = (HashMap) parcel.readSerializable();
    }
}
