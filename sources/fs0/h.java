package fs0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.mj_template.api.MJTemplateSession;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MJTemplateSession(parcel.createByteArray(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MJTemplateSession[i16];
    }
}
