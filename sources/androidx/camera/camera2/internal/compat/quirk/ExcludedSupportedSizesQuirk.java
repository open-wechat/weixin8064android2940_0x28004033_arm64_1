package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Quirk;
import com.tencent.tavkit.component.TAVExporter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public class ExcludedSupportedSizesQuirk implements Quirk {
    private static final String TAG = "ExcludedSupportedSizesQuirk";

    private List<Size> getHuaweiP20LiteExcludedSizes(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && (i16 == 34 || i16 == 35)) {
            arrayList.add(new Size(TAVExporter.VIDEO_EXPORT_WIDTH, TAVExporter.VIDEO_EXPORT_WIDTH));
            arrayList.add(new Size(400, 400));
        }
        return arrayList;
    }

    private List<Size> getOnePlus6ExcludedSizes(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i16 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    private List<Size> getOnePlus6TExcludedSizes(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i16 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    private static boolean isHuaweiP20Lite() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean isOnePlus6() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean isOnePlus6T() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean load() {
        return isOnePlus6() || isOnePlus6T() || isHuaweiP20Lite();
    }

    public List<Size> getExcludedSizes(String str, int i16) {
        if (isOnePlus6()) {
            return getOnePlus6ExcludedSizes(str, i16);
        }
        if (isOnePlus6T()) {
            return getOnePlus6TExcludedSizes(str, i16);
        }
        if (isHuaweiP20Lite()) {
            return getHuaweiP20LiteExcludedSizes(str, i16);
        }
        Logger.w(TAG, "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.emptyList();
    }
}
