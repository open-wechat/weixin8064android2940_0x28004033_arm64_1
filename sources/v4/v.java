package v4;

import android.os.Bundle;
import android.os.Parcel;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class v extends z {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f378190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f378191f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f378192g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, Object obj, a0 a0Var, Bundle bundle) {
        super(obj);
        this.f378192g = xVar;
        this.f378190e = a0Var;
        this.f378191f = bundle;
    }

    @Override // v4.z
    public void a() {
        this.f378190e.f378108a.detach();
    }

    @Override // v4.z
    public void c(Object obj) {
        List<MediaBrowserCompat$MediaItem> listO = (List) obj;
        a0 a0Var = this.f378190e;
        if (listO == null) {
            a0Var.a(null);
            return;
        }
        if ((this.f378198d & 1) != 0) {
            listO = this.f378192g.f378194f.o(listO, this.f378191f);
        }
        ArrayList arrayList = new ArrayList(listO.size());
        for (MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem : listO) {
            Parcel parcelObtain = Parcel.obtain();
            mediaBrowserCompat$MediaItem.writeToParcel(parcelObtain, 0);
            arrayList.add(parcelObtain);
        }
        a0Var.a(arrayList);
    }
}
