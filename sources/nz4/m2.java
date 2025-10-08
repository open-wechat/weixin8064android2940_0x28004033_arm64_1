package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.storage.i8;

/* loaded from: classes13.dex */
public final class m2 extends ob3.a implements mh3.t {

    /* renamed from: d */
    public final i00.b f315717d;

    /* renamed from: e */
    public final l2 f315718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315717d = new k2(this);
        this.f315718e = new l2(this, activity);
    }

    public static final void I3(m2 m2Var) {
        oh5.f0 f0Var;
        jy4.e eVarJ3 = m2Var.J3();
        if (eVarJ3 != null) {
            eVarJ3.G = true;
            String str = eVarJ3.f284736h;
            if (str == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDownloadUIC", "talker is null", null);
                return;
            }
            i8 i8Var = eVarJ3.f284733e;
            if (i8Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDownloadUIC", "msgSvrId is null", null);
                return;
            }
            long jP0 = i8Var.P0();
            String str2 = eVarJ3.f284741p;
            if (str2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDownloadUIC", "dataId is null", null);
                return;
            }
            h00.f fVar = new h00.f(str, jP0);
            fVar.f257213e = new h00.a(str2);
            fVar.f257211c = m2Var.f315718e;
            fVar.f257214f = h00.b.f257190f;
            ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Fa(fVar);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDownloadUIC", "startReceiveFile, getFileDownloadState is null", null);
        }
    }

    public final jy4.e J3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    @Override // mh3.t
    public void b1(int i16, mh3.y yVar) {
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.File.RecordFileDownloadUIC", "on cdn info changed, but cdn info is null", null);
            return;
        }
        jy4.e eVarJ3 = J3();
        String str = eVarJ3 != null ? eVarJ3.f284746u : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "cur mediaid[%s], notify mediaid[%s]", str, yVar.field_mediaId);
        if (!kotlin.jvm.internal.o.b(str, yVar.field_mediaId)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "on cdn info changed, but media id not match", null);
            return;
        }
        int i17 = yVar.field_status;
        if (i17 == 2 || i17 == 3 || i17 == 4) {
            return;
        }
        int iMax = (int) ((yVar.field_offset / Math.max(1.0d, yVar.field_totalLen)) * 100);
        jy4.e eVarJ32 = J3();
        if (eVarJ32 != null) {
            eVarJ32.f284743r = iMax;
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(2, 0));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new j2(this));
        }
        ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).x0(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).d1(this);
        jy4.e eVarJ3 = J3();
        if (eVarJ3 != null) {
            String str = eVarJ3.f284736h;
            if (str == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDownloadUIC", "talker is null", null);
                return;
            }
            i8 i8Var = eVarJ3.f284733e;
            if (i8Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.RecordFileDownloadUIC", "msgSvrId is null", null);
                return;
            }
            long jP0 = i8Var.P0();
            String str2 = eVarJ3.f284741p;
            if (str2 == null) {
                str2 = "";
            }
            h00.f fVar = new h00.f(str, jP0);
            fVar.f257213e = new h00.a(str2);
            fVar.f257211c = this.f315718e;
            fVar.f257214f = h00.b.f257190f;
            ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Ka(fVar);
        }
    }
}
