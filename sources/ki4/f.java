package ki4;

import com.google.android.gms.measurement.AppMeasurement;
import java.util.Comparator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((JSONObject) obj2).optLong(AppMeasurement.Param.TIMESTAMP)), Long.valueOf(((JSONObject) obj).optLong(AppMeasurement.Param.TIMESTAMP)));
    }
}
