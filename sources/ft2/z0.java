package ft2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class z0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        GalleryItem$ImageMediaItem galleryItem$ImageMediaItem = new GalleryItem$ImageMediaItem();
        galleryItem$ImageMediaItem.f130043d = parcel.readString();
        galleryItem$ImageMediaItem.f130046g = parcel.readString();
        galleryItem$ImageMediaItem.f130047h = parcel.readLong();
        galleryItem$ImageMediaItem.f130048i = parcel.readLong();
        galleryItem$ImageMediaItem.f130049m = parcel.readString();
        galleryItem$ImageMediaItem.f130051o = parcel.readString();
        galleryItem$ImageMediaItem.f130056t = (HashMap) parcel.readSerializable();
        galleryItem$ImageMediaItem.f130037u = parcel.readInt();
        return galleryItem$ImageMediaItem;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GalleryItem$MediaItem[i16];
    }
}
