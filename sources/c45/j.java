package c45;

import android.content.Intent;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import java.util.List;
import wk5.n0;

/* loaded from: classes7.dex */
public final class j extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        bn4.b bVarM;
        String string;
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        tx4.a aVar = new tx4.a();
        param.a(aVar);
        qn4.c cVar = new qn4.c();
        cVar.fromXml(param.d());
        aVar.m(cVar);
        String stringExtra = intent.getStringExtra("reportSessionId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        aVar.p(stringExtra);
        String stringExtra2 = intent.getStringExtra("Retr_File_Name");
        aVar.o(stringExtra2 != null ? stringExtra2 : "");
        kp4.g gVar = kp4.g.f293499a;
        qn4.c cVarK = aVar.k();
        HashMap map = kp4.g.f293500b;
        if (cVarK == null || (bVarM = cVarK.m()) == null || (string = bVarM.getString(bVarM.f437858d + 2)) == null || !(!n0.K(string))) {
            z7 z7VarA = z7.a(aVar.getFilePath());
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            kotlin.jvm.internal.o.f(strSubstring, "getName(...)");
            if (!n0.K(strSubstring)) {
                map.put(strSubstring, 201);
            }
        } else {
            map.put(string, 201);
        }
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return g10.k.class;
    }

    @Override // c45.b
    public Class f() {
        return n10.b.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return tx4.a.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.b0.c(6);
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(3);
    }
}
