package hb1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel;

/* loaded from: classes4.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        String string = source.readString();
        kotlin.jvm.internal.o.d(string);
        String string2 = source.readString();
        kotlin.jvm.internal.o.d(string2);
        String string3 = source.readString();
        kotlin.jvm.internal.o.d(string3);
        String string4 = source.readString();
        kotlin.jvm.internal.o.d(string4);
        return new WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel(string, string2, string3, string4, source.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel[i16];
    }
}
