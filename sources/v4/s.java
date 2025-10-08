package v4;

import android.os.Messenger;
import android.service.media.MediaBrowserService;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class s implements o {

    /* renamed from: a */
    public final List f378184a = new ArrayList();

    /* renamed from: b */
    public MediaBrowserService f378185b;

    /* renamed from: c */
    public Messenger f378186c;

    /* renamed from: d */
    public final /* synthetic */ MediaBrowserServiceCompat f378187d;

    public s(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.f378187d = mediaBrowserServiceCompat;
    }
}
