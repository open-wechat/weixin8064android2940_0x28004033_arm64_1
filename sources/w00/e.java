package w00;

import android.content.Context;
import android.content.Intent;
import bv4.m;
import com.tencent.mm.ui.widget.dialog.i1;
import fk2.k2;
import im2.q;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import rj2.p;
import wq4.rm6;
import wq4.vt2;
import wq4.w04;

/* loaded from: classes2.dex */
public interface e extends m {
    static /* synthetic */ void Hc(e eVar, Context context, rj2.e eVar2, Intent intent, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doPostAction");
        }
        if ((i16 & 4) != 0) {
            intent = null;
        }
        ((p) eVar).ma(context, eVar2, intent);
    }

    static void i4(e eVar, String customKey, w04 w04Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportPostTrace");
        }
        if ((i16 & 2) != 0) {
            w04Var = null;
        }
        ((p) eVar).getClass();
        o.g(customKey, "customKey");
        k2.f230402a.F(customKey, w04Var);
    }

    static /* synthetic */ void m2(e eVar, Context context, vt2 vt2Var, long j16, int i16, Intent intent, JSONObject jSONObject, int i17, boolean z16, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickPostSame");
        }
        ((p) eVar).fa(context, vt2Var, j16, (i18 & 8) != 0 ? 20 : i16, (i18 & 16) != 0 ? null : intent, (i18 & 32) != 0 ? null : jSONObject, (i18 & 64) != 0 ? 0 : i17, (i18 & 128) != 0 ? true : z16);
    }

    static /* synthetic */ i1 n5(e eVar, Context context, String str, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPostBottomSheet");
        }
        if ((i17 & 2) != 0) {
            str = np2.c.e(context);
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        return ((p) eVar).Ia(context, str, i16);
    }

    static String pb(e eVar, String originFilePath, rm6 rm6Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: genImageThumbFileTmp");
        }
        if ((i16 & 2) != 0) {
            rm6Var = null;
        }
        p pVar = (p) eVar;
        pVar.getClass();
        o.g(originFilePath, "originFilePath");
        pVar.requireAccountInitialized();
        return q.f271016a.e(originFilePath, rm6Var);
    }

    static void t2(e eVar, String moduleName, String str, String str2, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markStartLoading");
        }
        String str3 = (i17 & 2) != 0 ? "" : str;
        String str4 = (i17 & 4) != 0 ? "" : str2;
        int i18 = (i17 & 8) != 0 ? -1 : i16;
        ((p) eVar).getClass();
        o.g(moduleName, "moduleName");
        k2.y(k2.f230402a, moduleName, str3, str4, i18, 0L, 16, null);
    }

    static /* synthetic */ boolean tb(e eVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: canShowSnsPostEntrance");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return ((p) eVar).aa(z16);
    }
}
