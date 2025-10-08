package gk;

import android.graphics.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import qe0.u0;

/* loaded from: classes3.dex */
public class t implements v65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gf0.c f247806a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f247807b;

    public t(u uVar, gf0.c cVar) {
        this.f247807b = uVar;
        this.f247806a = cVar;
    }

    @Override // v65.e
    public void b() {
        String str;
        u uVar = this.f247807b;
        Matrix matrixH = uVar.h();
        gf0.c cVar = this.f247806a;
        cVar.f237898f.set(matrixH);
        if (uVar.d() != null) {
            ((ul.d) uVar.d()).clear();
            ((ul.d) uVar.d()).add(cVar);
            if (uVar.l() != null) {
                u0 u0VarL = uVar.l();
                u0VarL.getClass();
                qe0.z zVar = u0VarL.f335957i;
                zVar.getClass();
                if (zVar.f335997j != zVar.f335996i || zVar.f335998k || zVar.f335999l) {
                    String str2 = "CROP_" + System.currentTimeMillis();
                    m2.j("MicroMsg.ImproveEditPhotoDataModel", "addCropData >> " + str2, null);
                    LinkedList linkedList = zVar.f335988a;
                    qe0.l lVar = qe0.l.f335904f;
                    linkedList.add(new qe0.k(lVar, str2));
                    zVar.f335990c.put(str2, new qe0.d(lVar, cVar, zVar.f335996i, zVar.f335998k));
                    zVar.f335995h.add(str2);
                    zVar.f335997j = zVar.f335996i;
                    zVar.f335998k = false;
                    zVar.f335999l = false;
                    str = str2;
                } else {
                    m2.j("MicroMsg.ImproveEditPhotoDataModel", "this time no change no to add crop data", null);
                    str = "CROP_NO_CHANGE";
                }
                m2.j("MicroMsg.ImproveEditPhotoStateModel", "add Crop EditData >> ".concat(str), null);
                qe0.j jVarI3 = u0VarL.I3();
                ArrayList arrayList = new ArrayList();
                arrayList.add(jVarI3);
                kotlinx.coroutines.l.d(u0VarL.f335961p, null, null, new qe0.d0(u0VarL, u0VarL.J3(arrayList), null), 3, null);
            }
        }
    }

    @Override // v65.e
    public void onStart() {
    }
}
