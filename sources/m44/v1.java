package m44;

import android.content.Context;
import android.util.Pair;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public class v1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f302581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f302582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f302583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f302584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f302585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f302586f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f302587g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f302588h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h f302589i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t1 f302590j;

    public v1(t1 t1Var, String str, String str2, int i16, String str3, String str4, d3 d3Var, byte[] bArr, Context context, com.tencent.mm.ui.widget.dialog.h hVar) {
        this.f302590j = t1Var;
        this.f302581a = str;
        this.f302582b = str2;
        this.f302583c = i16;
        this.f302584d = str3;
        this.f302585e = str4;
        this.f302586f = d3Var;
        this.f302587g = bArr;
        this.f302588h = context;
        this.f302589i = hVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        com.tencent.mm.ui.widget.dialog.h hVar = this.f302589i;
        t1 t1Var = this.f302590j;
        if (!z16) {
            t1Var.getClass();
            if (hVar != null) {
                hVar.a(false);
                return;
            }
            return;
        }
        rn0.q qVar = new rn0.q();
        qVar.f347423f = this.f302581a;
        qVar.f347427g = this.f302582b;
        qVar.f347439j = "https://support.weixin.qq.com/update/";
        qVar.f347499y = "http://wxapp.tc.qq.com/251/20304/stodownload?m=adb36df21d075a4c2148a2c0fc361304&filekey=30450201010420301e020200fb0402535a0410adb36df21d075a4c2148a2c0fc3613040202188a041e000000046274667300000001310000000861707073746f72650000000131&hy=SZ&storeid=32303231303932383030353631353030303362636238303062633631346565633763333930613030303030306662&dotrans=0&sourceflag=1&bizid=1023&adaptivelytrans=0";
        int i17 = this.f302583c;
        qVar.f347435i = i17 < 7 ? 84 : 103;
        tn0.e eVar = new tn0.e();
        eVar.f365977d = i17;
        eVar.f365976c = this.f302584d;
        boolean z17 = x8.f182599a;
        String str2 = this.f302585e;
        if (str2 == null) {
            str2 = "";
        }
        eVar.f365978e = str2;
        qVar.f(eVar);
        rn0.e1 e1VarA = rn0.d1.a();
        d3 d3Var = this.f302586f;
        String strH1 = d3Var.h1();
        byte[] bArr = this.f302587g;
        ((ww.w0) e1VarA).getClass();
        Pair pairI = com.tencent.mm.pluginsdk.model.app.t0.I(qVar, "", "", strH1, "", bArr);
        if (!x8.K0(str)) {
            ((u5) p53.s1.a()).Fa(d3Var.h1(), str, nt0.b2.A(d3Var.h1()), 0);
        }
        long jLongValue = ((Long) pairI.second).longValue();
        if (jLongValue > 0) {
            Context context = this.f302588h;
            new e4(new u1(this, jLongValue, tw4.e1.P(context, "", context.getString(R.string.f46524yb), true, false, null), z16), true).c(0L, 1000L);
        } else {
            t1Var.getClass();
            if (hVar != null) {
                hVar.a(false);
            }
        }
    }
}
