package he0;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;

/* loaded from: classes14.dex */
public abstract class b {
    public static boolean a(Object obj) {
        return (obj instanceof Activity) || (obj instanceof Context) || (obj instanceof Fragment) || (obj instanceof android.app.Fragment);
    }
}
