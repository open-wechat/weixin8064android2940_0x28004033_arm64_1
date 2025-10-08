package v4;

import android.os.Parcel;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class q extends z {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f378179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, Object obj, a0 a0Var) {
        super(obj);
        this.f378179e = a0Var;
    }

    @Override // v4.z
    public void a() {
        this.f378179e.f378108a.detach();
    }

    @Override // v4.z
    public void c(Object obj) {
        ArrayList arrayList;
        List<MediaBrowserCompat$MediaItem> list = (List) obj;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            for (MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem : list) {
                Parcel parcelObtain = Parcel.obtain();
                mediaBrowserCompat$MediaItem.writeToParcel(parcelObtain, 0);
                arrayList.add(parcelObtain);
            }
        } else {
            arrayList = null;
        }
        this.f378179e.a(arrayList);
    }
}
