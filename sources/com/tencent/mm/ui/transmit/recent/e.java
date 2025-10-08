package com.tencent.mm.ui.transmit.recent;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e implements Parcelable.Creator {
    public e(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        String string4 = parcel.readString();
        return new ForwardConversationInfo(string, string2, string3, string4 != null ? string4 : "");
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ForwardConversationInfo[i16];
    }
}
