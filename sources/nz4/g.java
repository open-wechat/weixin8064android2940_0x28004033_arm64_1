package nz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.vfs.r6;

/* loaded from: classes13.dex */
public final class g extends ob3.a {

    /* renamed from: d */
    public com.tencent.mm.pluginsdk.model.app.d f315666d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.pluginsdk.model.app.d I3() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.g.I3():com.tencent.mm.pluginsdk.model.app.d");
    }

    public final jy4.e J3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final String K3() {
        jy4.e eVarJ3 = J3();
        if (eVarJ3 != null) {
            return eVarJ3.f284748w;
        }
        return null;
    }

    public final boolean L3() {
        jy4.e eVarJ3 = J3();
        if (!(eVarJ3 != null && eVarJ3.f284740o)) {
            return M3(I3());
        }
        jy4.e eVarJ32 = J3();
        if (eVarJ32 != null) {
            r6 r6Var = new r6(eVarJ32.E);
            return r6Var.m() && r6Var.z() == eVarJ32.f284749x;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachLocalLogicUIC", "isRecordFileReadyToOpen fileDownloadState is null", null);
        return false;
    }

    public final boolean M3(com.tencent.mm.pluginsdk.model.app.d dVar) {
        if (dVar == null) {
            return false;
        }
        r6 r6Var = new r6(dVar.field_fileFullPath);
        return r6Var.m() && r6Var.z() == dVar.field_totalLen;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean N3() {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.g.N3():boolean");
    }
}
