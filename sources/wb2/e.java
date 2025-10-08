package wb2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.finder.live.model.guide.VisitorGuideLogic$MMKVObject;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements Parcelable.Creator {
    public e(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        VisitorGuideLogic$MMKVObject visitorGuideLogic$MMKVObject = new VisitorGuideLogic$MMKVObject();
        visitorGuideLogic$MMKVObject.f105859d = parcel.readLong();
        visitorGuideLogic$MMKVObject.f105860e = parcel.readInt();
        return visitorGuideLogic$MMKVObject;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new VisitorGuideLogic$MMKVObject[i16];
    }
}
