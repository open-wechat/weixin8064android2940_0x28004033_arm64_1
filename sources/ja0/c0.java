package ja0;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import ia0.r0;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public interface c0 extends bv4.m {
    static /* synthetic */ boolean gb(c0 c0Var, Context context, String str, Map map, String str2, FlutterPageStyle flutterPageStyle, int i16, Object obj) {
        if (obj == null) {
            return ((r0) c0Var).da(context, str, (i16 & 4) != 0 ? new LinkedHashMap() : map, (i16 & 8) != 0 ? "" : str2, (i16 & 16) != 0 ? new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null) : flutterPageStyle);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openStatusPage");
    }
}
