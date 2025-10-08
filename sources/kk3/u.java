package kk3;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import d80.t1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f291001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f291002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f291003f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f291004g;

    public u(RecordConfigProvider recordConfigProvider, RecordConfigProvider recordConfigProvider2, boolean z16, boolean z17) {
        this.f291001d = recordConfigProvider;
        this.f291002e = recordConfigProvider2;
        this.f291003f = z16;
        this.f291004g = z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecordConfigProvider recordConfigProvider = this.f291001d;
        if (!recordConfigProvider.f146473y) {
            c0.f290904a.j(recordConfigProvider.D);
        }
        boolean zO = j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, true);
        m2.j("MicroMsg.MediaFileUtil", "imageState : " + zO + ' ', null);
        RecordConfigProvider recordConfigProvider2 = this.f291002e;
        if (!zO) {
            ((t1) ((e80.t0) bv4.n0.c(e80.t0.class))).da(recordConfigProvider2.E);
            return;
        }
        boolean z16 = this.f291003f;
        if ((z16 && zO) || (!z16 && recordConfigProvider2.f146474z && this.f291004g)) {
            String strG = s63.d.g("jpg");
            if (!z16) {
                strG = mt4.c.a("jpg");
            }
            m2.j("MicroMsg.MediaFileUtil", "auto save pic src " + recordConfigProvider2.E + " dest " + strG + ' ', null);
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Context context = a3.f181960a;
            String str = recordConfigProvider2.E;
            ((m70.g) b0Var).getClass();
            ExportFileUtil.b(context, str, strG);
            mt4.c.f(strG, a3.f181960a);
            vj.e0.b(strG, vj.e0.a(recordConfigProvider2.E));
            ((t1) ((e80.t0) bv4.n0.c(e80.t0.class))).fa(recordConfigProvider2.E);
        }
    }
}
