package pk2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordParcelable;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.vl2;

/* loaded from: classes12.dex */
public final class c implements Parcelable.Creator {
    public c(i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        SearchHotWordParcelable searchHotWordParcelable = new SearchHotWordParcelable();
        byte[] bArr = new byte[parcel.readInt()];
        parcel.readByteArray(bArr);
        vl2 vl2Var = new vl2();
        vl2Var.parseFrom(bArr);
        searchHotWordParcelable.f118225d = vl2Var;
        return searchHotWordParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SearchHotWordParcelable[i16];
    }
}
