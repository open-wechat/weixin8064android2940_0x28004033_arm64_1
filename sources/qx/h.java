package qx;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import wq4.ad0;

/* loaded from: classes3.dex */
public abstract class h {
    public static final String a(i8 i8Var) {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        try {
            ad0 ad0Var = new ad0();
            ad0Var.set(2, ah0.v.t(i8Var.P0()));
            ad0Var.set(0, zu4.o.c(i8Var));
            ad0Var.set(1, zu4.o.b(i8Var));
            ad0Var.set(3, Long.valueOf(i8Var.getCreateTime() / 1000));
            String strEncodeToString = Base64.encodeToString(ad0Var.toByteArray(), 2);
            kotlin.jvm.internal.o.d(strEncodeToString);
            return strEncodeToString;
        } catch (Exception e16) {
            m2.e("MsgInfoExtension", "currentGMsgID fail " + e16.getMessage(), null);
            return "";
        }
    }
}
