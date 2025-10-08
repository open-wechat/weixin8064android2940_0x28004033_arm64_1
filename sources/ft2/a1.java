package ft2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class a1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = new GalleryItem$LivePhotoMediaItem();
        galleryItem$LivePhotoMediaItem.f130043d = parcel.readString();
        galleryItem$LivePhotoMediaItem.f130046g = parcel.readString();
        galleryItem$LivePhotoMediaItem.f130047h = parcel.readLong();
        galleryItem$LivePhotoMediaItem.f130048i = parcel.readLong();
        galleryItem$LivePhotoMediaItem.f130049m = parcel.readString();
        galleryItem$LivePhotoMediaItem.f130051o = parcel.readString();
        galleryItem$LivePhotoMediaItem.f130056t = (HashMap) parcel.readSerializable();
        galleryItem$LivePhotoMediaItem.f130038v = parcel.readInt();
        galleryItem$LivePhotoMediaItem.f130039w = parcel.readInt();
        galleryItem$LivePhotoMediaItem.f130040x = parcel.readInt();
        galleryItem$LivePhotoMediaItem.f130041y = parcel.readInt();
        galleryItem$LivePhotoMediaItem.f130042z = parcel.readInt();
        galleryItem$LivePhotoMediaItem.A = parcel.readInt();
        galleryItem$LivePhotoMediaItem.B = parcel.readLong();
        galleryItem$LivePhotoMediaItem.C = parcel.readInt();
        galleryItem$LivePhotoMediaItem.D = parcel.readInt();
        galleryItem$LivePhotoMediaItem.E = parcel.readInt();
        return galleryItem$LivePhotoMediaItem;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GalleryItem$MediaItem[i16];
    }
}
