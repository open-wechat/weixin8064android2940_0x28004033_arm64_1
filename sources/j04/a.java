package j04;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f275375a = new a();

    public final void a(Context context, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("showReachLimitAlert", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerAlert");
        kotlin.jvm.internal.o.g(context, "context");
        String quantityString = null;
        if (i16 == 11) {
            Resources resources = context.getResources();
            if (resources != null) {
                quantityString = resources.getString(R.string.j99, String.valueOf(i17));
            }
        } else {
            Resources resources2 = context.getResources();
            if (resources2 != null) {
                quantityString = resources2.getQuantityString(R.plurals.f45665a2, i17, Integer.valueOf(i17));
            }
        }
        tw4.e1.S(context, quantityString);
        SnsMethodCalculate.markEndTimeMs("showReachLimitAlert", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerAlert");
    }
}
