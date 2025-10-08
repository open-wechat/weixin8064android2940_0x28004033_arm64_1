package wv4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.udr.api.CheckParameterModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        o.g(source, "source");
        String string = source.readString();
        o.d(string);
        ArrayList arrayList = new ArrayList();
        source.readList(arrayList, String.class.getClassLoader());
        int i16 = source.readInt();
        Map map = new HashMap();
        source.readMap(map, null);
        return new CheckParameterModel(string, arrayList, i16, map);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CheckParameterModel[i16];
    }
}
