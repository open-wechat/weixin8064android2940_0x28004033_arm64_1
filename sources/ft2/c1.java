package ft2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$TimeMediaItem;

/* loaded from: classes10.dex */
public class c1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        GalleryItem$TimeMediaItem galleryItem$TimeMediaItem = new GalleryItem$TimeMediaItem();
        galleryItem$TimeMediaItem.f130048i = parcel.readLong();
        galleryItem$TimeMediaItem.f130049m = parcel.readString();
        return galleryItem$TimeMediaItem;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GalleryItem$MediaItem[i16];
    }
}
