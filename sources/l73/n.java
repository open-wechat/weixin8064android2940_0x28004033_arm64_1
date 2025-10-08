package l73;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;

/* loaded from: classes7.dex */
public class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MsgQuoteItem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MsgQuoteItem[i16];
    }
}
