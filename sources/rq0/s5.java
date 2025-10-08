package rq0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.maas_api.MJMediaItem;
import com.tencent.mm.maas_api.MovieComposingOption;
import com.tencent.mm.mj_publisher.finder.movie_composing.uic.MovieComposingConfig;
import java.util.List;

/* loaded from: classes.dex */
public final class s5 implements Parcelable.Creator {
    public s5(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        String str = string;
        Parcelable.Creator<MJMediaItem> creator = MJMediaItem.CREATOR;
        List listCreateTypedArrayList = parcel.createTypedArrayList(creator);
        List list = ph5.p0.f327427d;
        if (listCreateTypedArrayList == null) {
            listCreateTypedArrayList = list;
        }
        MovieComposingOption movieComposingOption = (MovieComposingOption) parcel.readParcelable(MovieComposingOption.class.getClassLoader());
        if (movieComposingOption == null) {
            movieComposingOption = new MovieComposingOption(false, false);
        }
        v5 v5Var = (v5) ((wh5.c) v5.f348422h).get(parcel.readInt());
        List listCreateTypedArrayList2 = parcel.createTypedArrayList(creator);
        if (listCreateTypedArrayList2 == null) {
            listCreateTypedArrayList2 = list;
        }
        return new MovieComposingConfig(str, listCreateTypedArrayList, movieComposingOption, v5Var, listCreateTypedArrayList2);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MovieComposingConfig[i16];
    }
}
