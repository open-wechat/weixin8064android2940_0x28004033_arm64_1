package qt2;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class h3 implements k6 {

    /* renamed from: d */
    public Bitmap f339850d = null;

    /* renamed from: e */
    public final /* synthetic */ String f339851e;

    /* renamed from: f */
    public final /* synthetic */ int f339852f;

    /* renamed from: g */
    public final /* synthetic */ i3 f339853g;

    public h3(i3 i3Var, String str, int i16) {
        this.f339853g = i3Var;
        this.f339851e = str;
        this.f339852f = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        i3 i3Var = this.f339853g;
        if (i3Var.f339870j != null) {
            String str = this.f339851e;
            if (!TextUtils.isEmpty(str)) {
                if (this.f339852f == 2) {
                    this.f339850d = ft2.s1.f(-1L, 2, "", this.f339851e, -1);
                }
                if (this.f339850d != null) {
                    return true;
                }
                s2 s2Var = i3Var.f339870j;
                if (s2Var == null) {
                    return false;
                }
                try {
                    s2Var.getClass();
                    boolean z16 = x8.f182599a;
                    SystemClock.elapsedRealtime();
                    ((q90.b5) ((r90.t4) bv4.n0.c(r90.t4.class))).getClass();
                    SnsMethodCalculate.markStartTimeMs("decodeFileToBitmapByJavaHeap", "com.tencent.mm.feature.sns.SnsUtilService");
                    Bitmap bitmapO = pw3.x0.o(str);
                    SnsMethodCalculate.markEndTimeMs("decodeFileToBitmapByJavaHeap", "com.tencent.mm.feature.sns.SnsUtilService");
                    SystemClock.elapsedRealtime();
                    this.f339850d = bitmapO;
                    return true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("ImageGalleryLazyLoader", "doInBackground loadImage error : " + th6.getMessage(), null);
                    return false;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        i3 i3Var = this.f339853g;
        i3Var.f339871k = false;
        HashMap map = i3Var.f339863c;
        String str = this.f339851e;
        if (map.containsKey(str)) {
            int iIntValue = ((Integer) map.get(str)).intValue();
            if (i3Var.f339866f == 0) {
                i3Var.a(iIntValue, this.f339850d);
            } else {
                i3Var.f339865e.put(iIntValue, this.f339850d);
            }
        }
        ((mn0.h) i3Var.f339867g).j(str, this.f339850d);
        this.f339850d = null;
        i3Var.d(this.f339852f);
        return false;
    }
}
