package e5;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;

/* loaded from: classes10.dex */
public class k extends RemoteCallbackList {

    /* renamed from: a */
    public final /* synthetic */ MultiInstanceInvalidationService f218595a;

    public k(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f218595a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public void onCallbackDied(IInterface iInterface, Object obj) {
        this.f218595a.f8001e.remove(Integer.valueOf(((Integer) obj).intValue()));
    }
}
