package com.tencent.mm.feature.setting.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import i90.b1;
import i90.c1;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class SettingsTranslateLanguageRequest implements Parcelable, Cloneable {
    public static final Parcelable.Creator<SettingsTranslateLanguageRequest> CREATOR = new b1();

    /* renamed from: d, reason: collision with root package name */
    public c1 f63858d;

    /* renamed from: e, reason: collision with root package name */
    public String f63859e;

    /* renamed from: f, reason: collision with root package name */
    public Map f63860f;

    public SettingsTranslateLanguageRequest() {
        this.f63858d = c1.UNKNOWN;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SettingsTranslateLanguageRequest clone() {
        try {
            SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = (SettingsTranslateLanguageRequest) super.clone();
            settingsTranslateLanguageRequest.f63858d = this.f63858d;
            settingsTranslateLanguageRequest.f63859e = this.f63859e;
            settingsTranslateLanguageRequest.f63860f = this.f63860f == null ? null : new HashMap(this.f63860f);
            return settingsTranslateLanguageRequest;
        } catch (CloneNotSupportedException e16) {
            m2.n("MicroMsg.SettingsTranslateLanguageRequest", e16, "clone", new Object[0]);
            return new SettingsTranslateLanguageRequest();
        }
    }

    public SettingsTranslateLanguageRequest b(String str, String str2) {
        if (str != null && !str.isEmpty()) {
            if (str2 == null) {
                Map map = this.f63860f;
                if (map != null) {
                    map.remove(str);
                }
                return this;
            }
            if (this.f63860f == null) {
                this.f63860f = new HashMap();
            }
            this.f63860f.put(str, str2);
        }
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f63858d.name());
        parcel.writeString(this.f63859e);
        parcel.writeMap(this.f63860f);
    }

    public SettingsTranslateLanguageRequest(Parcel parcel) {
        c1 c1VarValueOf = c1.UNKNOWN;
        this.f63858d = c1VarValueOf;
        String string = parcel.readString();
        if (string != null) {
            try {
                c1VarValueOf = c1.valueOf(string);
            } catch (Exception e16) {
                m2.n("MicroMsg.SettingsTranslateLanguageRequest", e16, "", new Object[0]);
            }
        }
        this.f63858d = c1VarValueOf;
        this.f63859e = parcel.readString();
    }
}
