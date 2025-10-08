package lf0;

import android.util.Log;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class f extends JSONException {
    public f(Throwable th6) {
        super(Log.getStackTraceString(th6));
    }
}
