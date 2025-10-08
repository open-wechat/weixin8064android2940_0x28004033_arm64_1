package tj2;

import android.graphics.Point;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f365054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var) {
        super(0);
        this.f365054d = a0Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        h0 h0Var;
        String str;
        String strF;
        x1 x1VarM;
        a0 a0Var = this.f365054d;
        Bundle bundle = a0Var.A;
        ArrayList<String> stringArrayList = bundle != null ? bundle.getStringArrayList("VIDEO_THUMB_LIST") : null;
        ArrayList arrayList = a0Var.f364980s;
        arrayList.clear();
        ArrayList arrayList2 = a0Var.f364974m;
        if (arrayList2 != null) {
            boolean z16 = false;
            int i16 = 0;
            for (Object obj : arrayList2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String str2 = (String) obj;
                z7 z7VarA = z7.a(str2);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, z16, z16);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                m2.j("PostMediaWidget", "path %s video file size %d", str2, Long.valueOf((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L));
                h0 h0Var2 = new h0();
                if (stringArrayList == null || stringArrayList.size() <= i16 || x8.K0(stringArrayList.get(i16))) {
                    im2.q qVar = im2.q.f271016a;
                    h0Var2.f292782d = qVar.k(str2, 4);
                    m2.j("PostMediaWidget", "genVideoThumbFileTmp input:" + str2 + ", targetWidth:" + ((Point) h0Var2.f292782d).x + ", targetHeight:" + ((Point) h0Var2.f292782d).y, null);
                    Point point = (Point) h0Var2.f292782d;
                    h0Var = h0Var2;
                    str = "PostMediaWidget";
                    strF = qVar.f(str2, point.x, point.y, null, "");
                } else {
                    h0Var2.f292782d = im2.q.f271016a.k(str2, 2);
                    strF = stringArrayList.get(i16);
                    h0Var = h0Var2;
                    str = "PostMediaWidget";
                }
                if (!x8.K0(strF)) {
                    arrayList.add(strF);
                    x3.h(new v(a0Var, str2, strF, h0Var));
                    m2.j(str, "add thumb file, index:" + i16, null);
                }
                i16 = i17;
                z16 = false;
            }
        }
        return f0.f319900a;
    }
}
