package fe1;

import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public class q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final int[] f228009d = new int[2];

    /* renamed from: e, reason: collision with root package name */
    public int f228010e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f228011f = -1;

    public final int[] a() {
        Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int[] iArr = this.f228009d;
        iArr[0] = width;
        iArr[1] = defaultDisplay.getHeight();
        return iArr;
    }

    @Override // fe1.p
    public void setForceHeight(int i16) {
        this.f228010e = i16;
    }
}
