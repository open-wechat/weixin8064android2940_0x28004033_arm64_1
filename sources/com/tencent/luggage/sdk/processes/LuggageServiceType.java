package com.tencent.luggage.sdk.processes;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/luggage/sdk/processes/LuggageServiceType;", "", "Landroid/os/Parcelable;", "com/tencent/luggage/sdk/processes/u", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LuggageServiceType implements Parcelable {
    public static final Parcelable.Creator<LuggageServiceType> CREATOR;

    /* renamed from: d, reason: collision with root package name */
    public static final u f29141d;

    /* renamed from: e, reason: collision with root package name */
    public static final LuggageServiceType f29142e;

    /* renamed from: f, reason: collision with root package name */
    public static final LuggageServiceType f29143f;

    /* renamed from: g, reason: collision with root package name */
    public static final LuggageServiceType f29144g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ LuggageServiceType[] f29145h;

    static {
        LuggageServiceType luggageServiceType = new LuggageServiceType("WASERVICE", 0);
        f29142e = luggageServiceType;
        LuggageServiceType luggageServiceType2 = new LuggageServiceType("WAGAME", 1);
        f29143f = luggageServiceType2;
        LuggageServiceType luggageServiceType3 = new LuggageServiceType("NIL", 2);
        f29144g = luggageServiceType3;
        LuggageServiceType[] luggageServiceTypeArr = {luggageServiceType, luggageServiceType2, luggageServiceType3};
        f29145h = luggageServiceTypeArr;
        wh5.b.a(luggageServiceTypeArr);
        f29141d = new u(null);
        CREATOR = new v();
    }

    public LuggageServiceType(String str, int i16) {
    }

    public static LuggageServiceType valueOf(String str) {
        return (LuggageServiceType) Enum.valueOf(LuggageServiceType.class, str);
    }

    public static LuggageServiceType[] values() {
        return (LuggageServiceType[]) f29145h.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(name());
    }
}
