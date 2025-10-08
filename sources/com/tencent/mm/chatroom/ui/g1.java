package com.tencent.mm.chatroom.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.chatroom.ui.ChatroomInfoUI;

/* loaded from: classes4.dex */
public class g1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ChatroomInfoUI.LocalHistoryInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ChatroomInfoUI.LocalHistoryInfo[i16];
    }
}
