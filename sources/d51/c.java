package d51;

import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f208180a = new int[2];

    /* renamed from: b, reason: collision with root package name */
    public int f208181b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f208182c = -1;

    public final int[] a() {
        Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int[] iArr = this.f208180a;
        iArr[0] = width;
        iArr[1] = defaultDisplay.getHeight();
        return iArr;
    }
}
