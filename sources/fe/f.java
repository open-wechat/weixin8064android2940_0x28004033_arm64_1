package fe;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.LuggageOnRuntimeFinishTask;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new LuggageOnRuntimeFinishTask(RuntimeInfo.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LuggageOnRuntimeFinishTask[i16];
    }
}
