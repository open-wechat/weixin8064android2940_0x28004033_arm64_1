package tw4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public abstract class s7 {

    /* renamed from: a, reason: collision with root package name */
    public static Toast f367792a;

    /* renamed from: b, reason: collision with root package name */
    public static int f367793b;

    public static void a(Context context, int i16) {
        Context applicationContext = context.getApplicationContext();
        if (f367793b != i16) {
            f367792a = null;
            f367793b = i16;
        }
        if (f367792a == null) {
            f367792a = Toast.makeText(applicationContext, "", 1);
        }
        View viewInflate = View.inflate(applicationContext, R.layout.cig, null);
        if (i16 == 1) {
            ((TextView) viewInflate.findViewById(R.id.mcu)).setText(R.string.gtl);
        } else if (i16 == 3) {
            ((TextView) viewInflate.findViewById(R.id.mcu)).setText(R.string.gtm);
        } else {
            ((TextView) viewInflate.findViewById(R.id.mcu)).setText(R.string.gtn);
        }
        f367792a.setView(viewInflate);
        f367792a.show();
    }
}
