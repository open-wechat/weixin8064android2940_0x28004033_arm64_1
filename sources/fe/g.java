package fe;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.LuggagePopRuntimeTask;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new LuggagePopRuntimeTask(RuntimeInfo.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LuggagePopRuntimeTask[i16];
    }
}
