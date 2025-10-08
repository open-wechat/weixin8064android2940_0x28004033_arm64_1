package g10;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.bc;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.wework.api.IWWAPI;
import d90.k1;
import p53.t0;

/* loaded from: classes7.dex */
public final class i0 extends i10.i {

    /* renamed from: p, reason: collision with root package name */
    public String f234950p;

    static {
        new h0(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f234950p = "";
    }

    @Override // i10.i
    public cn.a J3() {
        return new rz4.a();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        if (!w6.k(((rz4.a) O3()).k())) {
            m2.e("MicroMsg.ForwardVideoUIC", "file not exist", null);
            r1 r1Var = new r1(getActivity());
            r1Var.g(getActivity().getString(R.string.nai));
            r1Var.a(true);
            r1Var.l(null);
            r1Var.o();
            return false;
        }
        k1 k1Var = (k1) n0.c(k1.class);
        AppCompatActivity context = getActivity();
        String filePath = ((rz4.a) O3()).k();
        ((bc) ((k1) n0.c(k1.class))).getClass();
        IWWAPI.WWAppType wWAppTypeD = dc.d(action.f428831b);
        ((bc) k1Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        dc.s(context, filePath, wWAppTypeD);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x016e  */
    @Override // i10.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V3(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g10.i0.V3(java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) throws Throwable {
        fo.d dVar;
        super.onCreateAfter(bundle);
        i8 i8VarQ3 = Q3();
        int iO = 0;
        if (i8VarQ3 != null) {
            rz4.a aVar = (rz4.a) O3();
            String strV0 = i8VarQ3.V0();
            if (strV0 == null) {
                strV0 = "";
            }
            aVar.set(aVar.f25376d + 1, strV0);
            rz4.a aVar2 = (rz4.a) O3();
            aVar2.set(aVar2.f25376d + 0, Long.valueOf(i8VarQ3.getMsgId()));
            rz4.a aVar3 = (rz4.a) O3();
            bv4.m mVarC = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String strE9 = t0.E9((t0) mVarC, i8VarQ3, i8VarQ3.I0(), false, 4, null);
            if (strE9 == null) {
                strE9 = "";
            }
            aVar3.o(strE9);
            rz4.a aVar4 = (rz4.a) O3();
            bv4.m mVarC2 = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            String strG5 = t0.G5((t0) mVarC2, i8VarQ3, v55.w.f378991s, ((rz4.a) O3()).k(), false, 8, null);
            aVar4.s(strG5 != null ? strG5 : "");
        } else {
            if (ez0.c.a(((rz4.a) O3()).getThumbPath())) {
                ((rz4.a) O3()).o("");
            }
            fo.d dVar2 = null;
            if (!w6.k(((rz4.a) O3()).k())) {
                rz4.a aVar5 = (rz4.a) O3();
                bv4.m mVarC3 = n0.c(t0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                String strG52 = t0.G5((t0) mVarC3, null, v55.w.f378991s, ((rz4.a) O3()).k(), false, 8, null);
                if (strG52 == null) {
                    strG52 = "";
                }
                aVar5.s(strG52);
                if (!w6.k(((rz4.a) O3()).k())) {
                    m2.e("MicroMsg.ForwardVideoUIC", "file not exist, ", null);
                }
            }
            if (x8.K0(((rz4.a) O3()).getThumbPath())) {
                f50.l lVar = (f50.l) n0.c(f50.l.class);
                String strK = ((rz4.a) O3()).k();
                ((e50.i) lVar).getClass();
                Bitmap bitmapP = s63.d.p(strK);
                if (bitmapP != null) {
                    String strO = new r6(getContext().getCacheDir(), "tempthumb_" + System.currentTimeMillis()).o();
                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                    this.f234950p = strO;
                    try {
                        com.tencent.mm.sdk.platformtools.x.z0(bitmapP, 60, Bitmap.CompressFormat.JPEG, strO, true);
                        ((rz4.a) O3()).o(this.f234950p);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.ForwardVideoUIC", e16, "", new Object[0]);
                    }
                }
            }
            if (((rz4.a) O3()).getVideoDuration() <= 0) {
                rz4.a aVar6 = (rz4.a) O3();
                String strK2 = ((rz4.a) O3()).k();
                try {
                    if (!x8.K0(strK2)) {
                        try {
                            try {
                                dVar = new fo.d();
                                try {
                                    dVar.setDataSource(strK2);
                                    iO = x8.O(dVar.extractMetadata(9), 0) / 1000;
                                    dVar.release();
                                } catch (Exception e17) {
                                    e = e17;
                                    dVar2 = dVar;
                                    m2.n("MicroMsg.ForwardVideoUIC", e, "", new Object[0]);
                                    if (dVar2 != null) {
                                        dVar2.release();
                                    }
                                    aVar6.r(iO);
                                    PInt pInt = new PInt();
                                    PInt pInt2 = new PInt();
                                    com.tencent.mm.sdk.platformtools.x.n0(((rz4.a) O3()).getThumbPath(), pInt, pInt2);
                                    ((rz4.a) O3()).p(pInt.value);
                                    ((rz4.a) O3()).m(pInt2.value);
                                } catch (Throwable th6) {
                                    th = th6;
                                    if (dVar != null) {
                                        try {
                                            dVar.release();
                                        } catch (Exception unused) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                dVar = dVar2;
                            }
                        } catch (Exception e18) {
                            e = e18;
                        }
                    }
                } catch (Exception unused2) {
                }
                aVar6.r(iO);
            }
        }
        PInt pInt3 = new PInt();
        PInt pInt22 = new PInt();
        com.tencent.mm.sdk.platformtools.x.n0(((rz4.a) O3()).getThumbPath(), pInt3, pInt22);
        ((rz4.a) O3()).p(pInt3.value);
        ((rz4.a) O3()).m(pInt22.value);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        w6.h(this.f234950p);
    }
}
