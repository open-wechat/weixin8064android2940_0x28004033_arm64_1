package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.media.GetSightParamsIPCTask;

/* loaded from: classes8.dex */
public final class m1 implements Parcelable.Creator {
    public m1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new GetSightParamsIPCTask.TaskParams(source.readInt(), source.readInt(), source.readByte() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GetSightParamsIPCTask.TaskParams[i16];
    }
}
