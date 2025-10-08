package v4;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat;
import java.util.List;

/* loaded from: classes11.dex */
public class k extends z {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f378162e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MediaBrowserServiceCompat mediaBrowserServiceCompat, Object obj, ResultReceiver resultReceiver) {
        super(obj);
        this.f378162e = resultReceiver;
    }

    @Override // v4.z
    public void c(Object obj) {
        List list = (List) obj;
        int i16 = this.f378198d & 4;
        ResultReceiver resultReceiver = this.f378162e;
        if (i16 != 0 || list == null) {
            resultReceiver.b(-1, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat$MediaItem[0]));
        resultReceiver.b(0, bundle);
    }
}
