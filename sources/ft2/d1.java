package ft2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class d1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = new GalleryItem$VideoMediaItem();
        galleryItem$VideoMediaItem.f130043d = parcel.readString();
        galleryItem$VideoMediaItem.f130046g = parcel.readString();
        galleryItem$VideoMediaItem.f130047h = parcel.readLong();
        galleryItem$VideoMediaItem.f130051o = parcel.readString();
        galleryItem$VideoMediaItem.f130061y = parcel.readInt();
        galleryItem$VideoMediaItem.f130060x = parcel.readInt();
        galleryItem$VideoMediaItem.f130059w = parcel.readInt();
        galleryItem$VideoMediaItem.f130057u = parcel.readString();
        galleryItem$VideoMediaItem.f130058v = parcel.readString();
        galleryItem$VideoMediaItem.A = parcel.readInt();
        galleryItem$VideoMediaItem.B = parcel.readInt();
        galleryItem$VideoMediaItem.f130062z = parcel.readInt();
        galleryItem$VideoMediaItem.C = parcel.readInt();
        galleryItem$VideoMediaItem.f130048i = parcel.readLong();
        galleryItem$VideoMediaItem.f130049m = parcel.readString();
        galleryItem$VideoMediaItem.f130056t = (HashMap) parcel.readSerializable();
        return galleryItem$VideoMediaItem;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GalleryItem$MediaItem[i16];
    }
}
