package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import wq4.zk0;

/* loaded from: classes13.dex */
public final class i2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f315686d;

    /* renamed from: e, reason: collision with root package name */
    public zk0 f315687e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void I3(boolean z16) {
        boolean zN3;
        long longExtra = getIntent().getLongExtra("message_id", -1L);
        String stringExtra = getIntent().getStringExtra("message_talker");
        i8 i8VarN = sn0.g0.U0.n(stringExtra, longExtra);
        if (i8VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDataUIC", "initData: msgInfo is null", null);
            ft4.f fVarD3 = D3();
            if (fVarD3 != null) {
                fVarD3.v(new jy4.f(false));
                return;
            }
            return;
        }
        this.f315686d = String.valueOf(getIntent().getStringExtra("record_data_id"));
        zk0 zk0VarN = oh3.g2.n(getIntent().getStringExtra("record_xml"), this.f315686d);
        this.f315687e = zk0VarN;
        if (zk0VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDataUIC", "initData: dataItem is null", null);
            ft4.f fVarD32 = D3();
            if (fVarD32 != null) {
                fVarD32.v(new jy4.f(false));
                return;
            }
            return;
        }
        ft4.f fVarD33 = D3();
        jy4.e eVar = fVarD33 != null ? (jy4.e) fVarD33.getState() : null;
        if (eVar != null) {
            eVar.f284733e = i8VarN;
            eVar.f284735g = longExtra;
            eVar.f284736h = stringExtra;
            String str = zk0VarN.K;
            kotlin.jvm.internal.o.f(str, "getDatafmt(...)");
            eVar.f284748w = str;
            String strT = oh3.g2.t(this.f315687e, i8VarN.V0(), i8VarN.getMsgId(), 1);
            kotlin.jvm.internal.o.f(strT, "getDataPath(...)");
            eVar.E = strT;
            eVar.f284746u = oh3.g2.y(zk0VarN.T, stringExtra, longExtra, true);
            String str2 = zk0VarN.f416077d;
            kotlin.jvm.internal.o.f(str2, "getTitle(...)");
            eVar.f284747v = str2;
            eVar.f284749x = zk0VarN.R;
            String strQ = zk0VarN.M;
            if (strQ == null) {
                strQ = w6.q(eVar.E);
            }
            eVar.f284750y = strQ;
            eVar.f284745t = zk0VarN.I;
            eVar.C = zk0VarN.f416111u;
            eVar.A = zk0VarN.f416107s;
            eVar.B = zk0VarN.X1;
            eVar.f284737i = ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).Na(i8VarN);
            eVar.F = oh3.g2.K(this.f315687e, stringExtra, longExtra);
            eVar.f284740o = true;
            getIntent().getStringExtra("record_xml");
            eVar.f284741p = this.f315686d;
        }
        if (z16) {
            ft4.f fVarD34 = D3();
            jy4.e eVar2 = fVarD34 != null ? (jy4.e) fVarD34.getState() : null;
            if (eVar2 != null && eVar2.F) {
                ft4.f fVarD35 = D3();
                jy4.e eVar3 = fVarD35 != null ? (jy4.e) fVarD35.getState() : null;
                if (eVar3 != null && eVar3.M) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDataUIC", "tryOpenFile: file is uploading", null);
                    zN3 = true;
                } else {
                    AppCompatActivity activity = getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    zN3 = ((g) d05.z.f207384a.a(activity).a(g.class)).N3();
                }
                if (!zN3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDataUIC", "initData: open file succeed", null);
                    BaseMvvmActivity baseMvvmActivityC3 = C3();
                    if (baseMvvmActivityC3 != null) {
                        baseMvvmActivityC3.finish();
                    }
                    ft4.f fVarD36 = D3();
                    if (fVarD36 != null) {
                        fVarD36.v(new jy4.f(false));
                        return;
                    }
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDataUIC", "initData: open file failed", null);
            }
        }
        ft4.f fVarD37 = D3();
        if (fVarD37 != null) {
            fVarD37.v(new jy4.f(true));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new h2(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        I3(true);
    }
}
