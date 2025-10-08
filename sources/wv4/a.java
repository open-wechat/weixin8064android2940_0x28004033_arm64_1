package wv4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.udr.api.BatchCheckParameterModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        o.g(source, "source");
        ArrayList arrayList = new ArrayList();
        source.readList(arrayList, String.class.getClassLoader());
        Map map = new HashMap();
        source.readMap(map, null);
        int i16 = source.readInt();
        Map map2 = new HashMap();
        source.readMap(map2, null);
        return new BatchCheckParameterModel(arrayList, map, i16, map2);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BatchCheckParameterModel[i16];
    }
}
