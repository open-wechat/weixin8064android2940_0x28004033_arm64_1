package j11;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.api.ParcelableMultiTaskData;
import wq4.r30;

/* loaded from: classes6.dex */
public final class t0 implements Parcelable.Creator {
    public t0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        ParcelableMultiTaskData parcelableMultiTaskData = new ParcelableMultiTaskData();
        Object objC = com.tencent.mm.ipcinvoker.extension.c.c("com.tencent.mm.ipcinvoker.wx_extension.MMProtoBufTransfer", source);
        kotlin.jvm.internal.o.e(objC, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CommonMultiTaskData");
        parcelableMultiTaskData.f70639d = (r30) objC;
        return parcelableMultiTaskData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ParcelableMultiTaskData[i16];
    }
}
