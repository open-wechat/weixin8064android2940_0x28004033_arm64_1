package u12;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import kotlin.jvm.internal.q;
import rg0.j1;

/* loaded from: classes.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f368944d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f368944d = hVar;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        this.f368944d.getClass();
        String str = j1.u().h() + "/finder";
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        r6 r6Var = new r6(str.concat("/FinderAccountPublicInfo_01.info"));
        if (!r6Var.m()) {
            r6Var.k();
        }
        m2.j("MicroMsg.FinderAccountFeatureService", "[initAccountPublicInfoFile] size=" + x8.e0(r6Var.z()) + " filePath=" + r6Var.o(), null);
        return r6Var;
    }
}
