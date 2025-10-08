package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class a implements Parcelable.Creator {
    public a(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        FinderFeedInfoForVideoPlugin finderFeedInfoForVideoPlugin = new FinderFeedInfoForVideoPlugin();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        finderFeedInfoForVideoPlugin.f176787d = string;
        finderFeedInfoForVideoPlugin.f176788e = parcel.readByte() != 0;
        finderFeedInfoForVideoPlugin.f176789f = parcel.readByte() != 0;
        finderFeedInfoForVideoPlugin.f176790g = parcel.readInt();
        finderFeedInfoForVideoPlugin.f176791h = parcel.readInt();
        return finderFeedInfoForVideoPlugin;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FinderFeedInfoForVideoPlugin[i16];
    }
}
