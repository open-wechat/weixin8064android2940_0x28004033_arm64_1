package com.tencent.mm.plugin.appbrand.openmaterial.model;

import android.graphics.BitmapFactory;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import mt4.g;
import ta1.i;

/* loaded from: classes6.dex */
public class MaterialModel implements Parcelable {
    public static final Parcelable.Creator<MaterialModel> CREATOR;

    /* renamed from: g, reason: collision with root package name */
    public static final Map f81226g;

    /* renamed from: d, reason: collision with root package name */
    public String f81227d;

    /* renamed from: e, reason: collision with root package name */
    public final String f81228e;

    /* renamed from: f, reason: collision with root package name */
    public final String f81229f;

    static {
        HashMap map = new HashMap(32);
        map.put("docm", "application/vnd.ms-word.document.macroEnabled.12");
        map.put("xlsm", "application/vnd.ms-excel.sheet.macroEnabled.12");
        map.put("wps", "application/wps-office.wps");
        map.put("et", "application/wps-office.et");
        map.put("rar", "application/vnd.rar");
        map.put("7z", "application/x-7z-compressed");
        map.put("psd", "application/x-photoshop");
        map.put("dwg", "application/acad");
        map.put("cdr", "application/x-cdr");
        map.put("dxf", "application/dxf");
        map.put("stp", "application/step");
        map.put("rtf", "application/rtf");
        map.put("ai", "application/postscript");
        map.put("doc", "application/msword");
        map.put("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        map.put("xls", "application/vnd.ms-excel");
        map.put("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        map.put("ppt", "application/vnd.ms-powerpoint");
        map.put("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
        map.put("txt", "text/plain");
        map.put("csv", "text/csv");
        map.put("pdf", "application/pdf");
        map.put("zip", "application/zip");
        f81226g = Collections.unmodifiableMap(map);
        CREATOR = new i();
    }

    public MaterialModel(String str, String str2, String str3) {
        this.f81227d = "";
        boolean z16 = x8.f182599a;
        this.f81227d = str == null ? "" : str;
        this.f81228e = str2;
        this.f81229f = str3;
    }

    public static MaterialModel a(String str) {
        String strB;
        String strO = w6.o(str);
        if (x8.K0(strO)) {
            strB = null;
        } else {
            strB = (String) f81226g.get(strO.toLowerCase());
        }
        if (strB == null) {
            strB = g.b(strO);
        }
        if (strB == null) {
            strB = "";
        }
        return new MaterialModel(strB, strO, str);
    }

    public static MaterialModel b(String str, String str2) {
        String strB;
        if (x8.K0(str2)) {
            return a(str);
        }
        if (x8.K0(str2)) {
            strB = null;
        } else {
            strB = (String) f81226g.get(str2.toLowerCase());
        }
        if (strB == null) {
            strB = g.b(str2);
        }
        if (strB == null) {
            strB = "";
        }
        return new MaterialModel(strB, str2, str);
    }

    public static MaterialModel c(String str) {
        BitmapFactory.Options optionsJ0;
        if (x8.K0(w6.o(str)) && (optionsJ0 = x.j0(str)) != null) {
            String str2 = optionsJ0.outMimeType;
            String str3 = str2 == null ? "" : str2;
            String strA = g.a(str2);
            return new MaterialModel(str3, strA != null ? strA : "", str);
        }
        return a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MaterialModel materialModel = (MaterialModel) obj;
        return this.f81227d.equals(materialModel.f81227d) && this.f81228e.equals(materialModel.f81228e) && this.f81229f.equals(materialModel.f81229f);
    }

    public int hashCode() {
        return Objects.hash(this.f81227d, this.f81228e, this.f81229f);
    }

    public String toString() {
        return "MaterialModel{mimeType='" + this.f81227d + "', materialExtension='" + this.f81228e + "', materialPath='" + this.f81229f + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f81227d);
        parcel.writeString(this.f81228e);
        parcel.writeString(this.f81229f);
    }

    public MaterialModel(Parcel parcel) {
        this.f81227d = "";
        String string = parcel.readString();
        boolean z16 = x8.f182599a;
        this.f81227d = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f81228e = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.f81229f = string3 != null ? string3 : "";
    }
}
