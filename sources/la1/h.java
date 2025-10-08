package la1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.networking.lib_server_mode.WxAppLibServerMode;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        j jVar;
        o.g(source, "source");
        boolean z16 = source.readByte() > 0;
        i iVar = j.f297005e;
        int i16 = source.readInt();
        iVar.getClass();
        j[] jVarArrValues = j.values();
        int length = jVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                jVar = null;
                break;
            }
            jVar = jVarArrValues[i17];
            if (jVar.f297009d == i16) {
                break;
            }
            i17++;
        }
        if (jVar == null) {
            jVar = j.f297007g;
        }
        return new WxAppLibServerMode(z16, jVar);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxAppLibServerMode[i16];
    }
}
