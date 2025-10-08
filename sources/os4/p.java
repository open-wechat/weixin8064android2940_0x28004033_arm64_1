package os4;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.tencent.mm.app.j4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.shadow.dynamic.host.IHostOpenedFdCallback;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes6.dex */
public class p implements IHostOpenedFdCallback {
    public p(r rVar) {
    }

    @Override // com.tencent.shadow.dynamic.host.IHostOpenedFdCallback
    public void handleFds(Map map) {
        Context context = a3.f181960a;
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) map.get("javaDump");
        Objects.requireNonNull(parcelFileDescriptor);
        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) map.get("nativeDump");
        Objects.requireNonNull(parcelFileDescriptor2);
        j4.b(context, parcelFileDescriptor, parcelFileDescriptor2);
    }
}
