package hk2;

import gl.d4;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONObject;
import wq4.vh2;

/* loaded from: classes.dex */
public abstract class a {
    public static final boolean a(String str, String str2) {
        if (o.b(str, str2)) {
            return true;
        }
        if (str == null || str.length() == 0) {
            if (str2 == null || str2.length() == 0) {
                return true;
            }
        }
        return false;
    }

    public static final String b(String str, String str2) {
        boolean z16 = true;
        if (str.length() == 0) {
            return str2 == null ? "" : str2;
        }
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return str;
        }
        return str + '_' + str2;
    }

    public static final JSONObject c(vh2 vh2Var) {
        o.g(vh2Var, "<this>");
        JSONObject jSONObject = new JSONObject();
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put("startTs", vh2Var.getLong(3));
            jSONObject.put("endTs", vh2Var.getLong(4));
            jSONObject.put("duration", vh2Var.getLong(4) - vh2Var.getLong(3));
            jSONObject.put(d4.COL_ID, vh2Var.getString(2));
            if (vh2Var.getInteger(5) >= 0) {
                jSONObject.put("endType", vh2Var.getInteger(5));
            }
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return jSONObject;
    }
}
