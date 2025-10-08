package nk4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.finder.OpenFinderViewTaskData;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c implements Parcelable.Creator {
    public c(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new OpenFinderViewTaskData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OpenFinderViewTaskData[i16];
    }
}
