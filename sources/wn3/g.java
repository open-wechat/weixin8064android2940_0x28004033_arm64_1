package wn3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PublishScanCodeResultEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v2;
import com.tencent.mm.plugin.scanner.i1;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;
import com.tencent.mm.plugin.scanner.view.s;
import com.tencent.mm.pluginsdk.ui.tools.c5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qbar.ScanIdentifyReportInfo;
import com.tencent.scanlib.ui.ScanView;
import dl.zo;
import go3.p;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import rg0.j1;
import tw4.e1;

/* loaded from: classes9.dex */
public class g extends j implements h, u0 {

    /* renamed from: g, reason: collision with root package name */
    public final String f394008g;

    /* renamed from: h, reason: collision with root package name */
    public final int f394009h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f394010i;

    /* renamed from: m, reason: collision with root package name */
    public p f394011m;

    /* renamed from: n, reason: collision with root package name */
    public final f f394012n;

    /* renamed from: o, reason: collision with root package name */
    public final s f394013o;

    public g(String str, int i16, int i17, boolean z16, ScanView scanView, f fVar, s sVar) {
        this.f394008g = str;
        this.f394009h = i17;
        this.f394014d = scanView;
        this.f394012n = fVar;
        this.f394016f = scanView.getContext();
        this.f394013o = sVar;
        this.f394010i = z16;
        j1.d().a(971, this);
    }

    @Override // wn3.h
    public void a(int i16, Bundle bundle) throws Resources.NotFoundException {
        m2.j("MicroMsg.QRCodeHandler", "notify Event: %d", Integer.valueOf(i16));
        f fVar = this.f394012n;
        switch (i16) {
            case 1:
                this.f394014d.f();
                break;
            case 2:
                this.f394014d.f();
                break;
            case 3:
                if (fVar != null) {
                    ((BaseScanUI) fVar).x();
                    break;
                }
                break;
            case 5:
                this.f394014d.e();
                break;
            case 6:
                if (fVar != null) {
                    ((BaseScanUI) fVar).m7(1, bundle);
                    break;
                }
                break;
            case 7:
                if (fVar != null) {
                    ((BaseScanUI) fVar).m7(2, bundle);
                    break;
                }
                break;
            case 8:
                if (fVar != null) {
                    ((BaseScanUI) fVar).m7(3, bundle);
                    break;
                }
                break;
            case 9:
                if (fVar != null) {
                    ((BaseScanUI) fVar).m7(4, bundle);
                    break;
                }
                break;
        }
    }

    @Override // wn3.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(long j16, Bundle bundle) throws UnsupportedEncodingException {
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("result_content", "");
        boolean z16 = x8.f182599a;
        String str = string == null ? "" : string;
        String string2 = bundle.getString("result_code_name", "");
        int iA = i1.a(string2);
        int i16 = bundle.getInt("result_code_version", 0);
        int i17 = bundle.getInt("qbar_string_scan_source", 0);
        boolean z17 = bundle.getBoolean("key_disable_bar_code_jump_scan_goods", false);
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("key_scan_tab_bar_type_list");
        ScanIdentifyReportInfo scanIdentifyReportInfo = (ScanIdentifyReportInfo) bundle.getParcelable("ScanIdentifyReportInfo.DecodeKey");
        m2.j("MicroMsg.QRCodeHandler", "handleResult content %s, codeType %d, codeName %s, codeVersion %d, disableJumpScanGoods: %s", str, Integer.valueOf(iA), string2, Integer.valueOf(i16), Boolean.valueOf(z17));
        PublishScanCodeResultEvent publishScanCodeResultEvent = new PublishScanCodeResultEvent();
        zo zoVar = publishScanCodeResultEvent.f51978g;
        zoVar.f214773b = string2;
        zoVar.f214774c = str;
        zoVar.f214772a = 1;
        publishScanCodeResultEvent.e();
        publishScanCodeResultEvent.f51979h.getClass();
        p pVar = this.f394011m;
        if (pVar != null) {
            pVar.d();
        }
        boolean zB = i1.b(iA);
        String str2 = this.f394008g;
        if (!zB) {
            new go3.f(str2, scanIdentifyReportInfo).b((Activity) this.f394014d.getContext(), this, this.f394013o, str, i17 == 1, i16, string2, null, this.f394009h, false, -1, this.f394010i, z17, i17 == 1 ? 1 : 0, integerArrayList);
        } else {
            p pVar2 = new p(str2);
            this.f394011m = pVar2;
            pVar2.g((Activity) this.f394014d.getContext(), str, i17, i17 == 0 ? 4 : 34, string2, iA, i16, this, this.f394013o, null, false, -1, this.f394010i, scanIdentifyReportInfo, null);
        }
    }

    @Override // wn3.d
    public void destroy() {
        j1.d().s(971, this);
        p pVar = this.f394011m;
        if (pVar != null) {
            pVar.d();
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException {
        m2.j("MicroMsg.QRCodeHandler", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        boolean z16 = true;
        if (i16 != 1) {
            if (i16 != 2) {
                z16 = false;
            } else {
                Context context = this.f394016f;
                co.a.makeText(context, context.getString(R.string.f46471wu), 1).show();
            }
        } else if (j1.d().n()) {
            j1.d().m();
        } else if (v2.a(this.f394016f)) {
            c5.a(this.f394016f);
        } else {
            Context context2 = this.f394016f;
            co.a.makeText(context2, context2.getString(R.string.fcf, 1, Integer.valueOf(i17)), 1).show();
        }
        if (z16) {
            a(0, null);
            return;
        }
        if (i16 == 4 && i17 == -2004) {
            e1.i(this.f394016f, R.string.hpn, R.string.f46545yv);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() == 971) {
                a(3, null);
            }
        } else {
            String strG = x8.G(str);
            if (x8.K0(strG)) {
                strG = this.f394016f.getString(R.string.fdr, Integer.valueOf(i16), Integer.valueOf(i17));
            }
            co.a.makeText(this.f394016f, strG, 0).show();
        }
    }
}
