package fs0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.mj_template.api.MJTemplateSession;
import com.tencent.mm.mj_template.api.MaasAlbumTemplateRequestParams;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(parcel.readParcelable(MaasAlbumTemplateRequestParams.class.getClassLoader()));
        }
        return new MaasAlbumTemplateRequestParams(arrayList, MJTemplateSession.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MaasAlbumTemplateRequestParams[i16];
    }
}
