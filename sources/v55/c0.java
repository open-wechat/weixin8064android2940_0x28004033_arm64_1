package v55;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import com.tencent.mm.util.HotpotService;

/* loaded from: classes11.dex */
public class c0 extends Binder {

    /* renamed from: d */
    public final /* synthetic */ HotpotService f378897d;

    public c0(HotpotService hotpotService) {
        this.f378897d = hotpotService;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        int i18 = parcel.readInt();
        HotpotService hotpotService = this.f378897d;
        Bundle bundle = (Bundle) parcel.readParcelable(hotpotService.getClassLoader());
        Bundle bundle2 = new Bundle();
        try {
            hotpotService.b(i18, bundle, bundle2);
            parcel2.writeInt(0);
            parcel2.writeParcelable(bundle2, 0);
        } catch (Throwable th6) {
            parcel2.writeInt(1);
            parcel2.writeSerializable(new g0(th6));
        }
        return true;
    }
}
