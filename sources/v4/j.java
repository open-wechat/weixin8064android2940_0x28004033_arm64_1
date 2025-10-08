package v4;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public class j extends z {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f378157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MediaBrowserServiceCompat mediaBrowserServiceCompat, Object obj, ResultReceiver resultReceiver) {
        super(obj);
        this.f378157e = resultReceiver;
    }

    @Override // v4.z
    public void c(Object obj) {
        MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) obj;
        int i16 = this.f378198d & 2;
        ResultReceiver resultReceiver = this.f378157e;
        if (i16 != 0) {
            resultReceiver.b(-1, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("media_item", mediaBrowserCompat$MediaItem);
        resultReceiver.b(0, bundle);
    }
}
