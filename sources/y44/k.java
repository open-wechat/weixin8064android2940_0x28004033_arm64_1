package y44;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import b54.x;
import b64.r;
import bv4.n0;
import d05.z;
import e64.b0;
import e64.o0;
import ja0.i0;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import r44.f0;

/* loaded from: classes9.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public final String a(o0 o0Var) {
        o.g(o0Var, "<this>");
        StringBuilder sb6 = new StringBuilder();
        Iterator it = o0Var.f219265f.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb6.length() > 0) {
                sb6.append(";");
            }
            sb6.append(str);
        }
        return sb6.toString();
    }

    public final m b(Context context) {
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(m.class);
        o.f(c1VarA, "get(...)");
        return (m) c1VarA;
    }

    public final void c(String username, int i16) {
        String strD;
        o.g(username, "username");
        b64.f fVarM = f0.f341985a.M(username);
        String str = fVarM != null ? fVarM.field_IconID : null;
        String str2 = str == null ? "" : str;
        String str3 = (fVarM == null || (strD = n54.a.d(i0.x(fVarM, false, 1, null))) == null) ? "" : strD;
        String str4 = fVarM != null ? fVarM.field_StatusID : null;
        f64.o.i(f64.o.f226133a, i16, null, m.f429762g, 0, null, 0, 0, 0, 0, username, str2, str3, null, str4 == null ? "" : str4, 4602, null);
    }

    public final void d(String sessionId, int i16) {
        String strD;
        String str;
        String str2;
        String str3;
        String str4;
        b0 b0VarY0;
        o0 o0Var;
        String strA;
        b0 b0VarY02;
        o0 o0Var2;
        b0 b0VarY03;
        o0 o0Var3;
        String strD2;
        String strA2;
        o.g(sessionId, "sessionId");
        String str5 = "";
        if (o.b(sessionId, tf1.a.a())) {
            b64.f fVarM = f0.f341985a.M(sessionId);
            String str6 = fVarM != null ? fVarM.field_IconID : null;
            if (str6 == null) {
                str6 = "";
            }
            if (fVarM == null || (strD2 = n54.a.d(i0.x(fVarM, false, 1, null))) == null) {
                strD2 = "";
            }
            String str7 = fVarM != null ? fVarM.field_StatusID : null;
            if (str7 == null) {
                str7 = "";
            }
            if (fVarM != null && (strA2 = a(i0.x(fVarM, false, 1, null))) != null) {
                str5 = strA2;
            }
            str2 = str5;
            str3 = str6;
            str4 = strD2;
            str = str7;
        } else {
            r rVarDa = ((x) n0.c(x.class)).da(sessionId);
            String str8 = (rVarDa == null || (b0VarY03 = rVarDa.y0()) == null || (o0Var3 = b0VarY03.f219018g) == null) ? null : o0Var3.f219264e;
            if (str8 == null) {
                str8 = "";
            }
            if (rVarDa == null || (b0VarY02 = rVarDa.y0()) == null || (o0Var2 = b0VarY02.f219018g) == null || (strD = n54.a.d(o0Var2)) == null) {
                strD = "";
            }
            String str9 = rVarDa != null ? rVarDa.field_textStatusId : null;
            if (str9 == null) {
                str9 = "";
            }
            if (rVarDa != null && (b0VarY0 = rVarDa.y0()) != null && (o0Var = b0VarY0.f219018g) != null && (strA = a(o0Var)) != null) {
                str5 = strA;
            }
            str = str9;
            str2 = str5;
            str3 = str8;
            str4 = strD;
        }
        f64.o.i(f64.o.f226133a, i16, null, m.f429762g, 0, null, 0, 0, 0, 0, sessionId, str3, str4, str2, str, 506, null);
    }
}
