package pk2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordListParcelable;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordParcelable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.vl2;

/* loaded from: classes12.dex */
public final class b implements Parcelable.Creator {
    public b(i iVar) {
    }

    public final SearchHotWordListParcelable a(vl2 vl2Var, int i16, List list) {
        SearchHotWordParcelable searchHotWordParcelable = new SearchHotWordParcelable();
        searchHotWordParcelable.f118225d = vl2Var;
        SearchHotWordListParcelable searchHotWordListParcelable = new SearchHotWordListParcelable();
        searchHotWordListParcelable.f118222e = searchHotWordParcelable;
        searchHotWordListParcelable.f118223f = i16;
        searchHotWordListParcelable.f118224g = b(list);
        return searchHotWordListParcelable;
    }

    public final LinkedList b(List list) {
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                vl2 vl2Var = (vl2) it.next();
                SearchHotWordParcelable searchHotWordParcelable = new SearchHotWordParcelable();
                searchHotWordParcelable.f118225d = vl2Var;
                linkedList.add(searchHotWordParcelable);
            }
        }
        return linkedList;
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        SearchHotWordListParcelable searchHotWordListParcelable = new SearchHotWordListParcelable();
        searchHotWordListParcelable.f118222e = (SearchHotWordParcelable) parcel.readParcelable(SearchHotWordParcelable.class.getClassLoader());
        searchHotWordListParcelable.f118223f = parcel.readInt();
        parcel.readTypedList(searchHotWordListParcelable.f118224g, SearchHotWordParcelable.CREATOR);
        return searchHotWordListParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SearchHotWordListParcelable[i16];
    }
}
