package jn3;

import android.graphics.Point;
import com.tencent.mm.plugin.scanner.model.b1;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.plugin.scanner.model.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import go3.a2;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class a implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f281441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Point f281442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f281443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f281444g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f281445h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g f281446i;

    public a(g gVar, byte[] bArr, Point point, int i16, int i17, boolean z16) {
        this.f281446i = gVar;
        this.f281441d = bArr;
        this.f281442e = point;
        this.f281443f = i16;
        this.f281444g = i17;
        this.f281445h = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f281446i;
        byte[] bArr = this.f281441d;
        Point point = this.f281442e;
        int i16 = this.f281443f;
        int i17 = this.f281444g;
        boolean z16 = this.f281445h;
        int i18 = i17 != 17 ? i17 != 842094169 ? -1 : 4 : 3;
        if (!gVar.f281463d) {
            synchronized (gVar.f281461b) {
                int i19 = point.x;
                int i26 = point.y;
                r4 r4Var = hn3.a.f263431a;
                m2.j("MicroMsg.ScanClientConfigManager", "enableUseReIdForOldScanGoods false", null);
                a2 a2Var = a2.f254818a;
                String str = z.f182616a;
                b1 b1VarI = h1.i(i19, i26, i18, i16, z16, false, true);
                if (b1VarI == b1.f149491e || b1VarI == b1.f149492f) {
                    gVar.f281463d = true;
                } else {
                    gVar.f281463d = false;
                }
            }
            if (i16 % 180 != 0) {
                gVar.f281467h = point.y;
                gVar.f281468i = point.x;
            } else {
                gVar.f281467h = point.x;
                gVar.f281468i = point.y;
            }
        }
        if (gVar.f281463d) {
            synchronized (gVar.f281460a) {
                ((HashMap) gVar.f281465f).clear();
                ((HashMap) gVar.f281465f).put("param_preview_data", bArr);
                ((HashMap) gVar.f281465f).put("param_camera_resolution", point);
                ((HashMap) gVar.f281465f).put("param_camera_rotation", Integer.valueOf(i16));
                ((HashMap) gVar.f281465f).put("param_pixel_format", Integer.valueOf(i18));
                if (!gVar.f281464e) {
                    long j16 = gVar.f281462c;
                    if (j16 != 0) {
                        h1.m(new e(gVar, j16));
                    }
                }
            }
        }
    }
}
