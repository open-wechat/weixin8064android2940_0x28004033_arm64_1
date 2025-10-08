package ru1;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.l4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import ph5.n0;
import wq4.af0;
import wq4.ze0;

/* loaded from: classes10.dex */
public abstract class b {
    public static final String a(af0 af0Var) {
        kotlin.jvm.internal.o.g(af0Var, "<this>");
        if (l4.f183600d.aa()) {
            return null;
        }
        String str = af0Var.f394726t;
        if (str == null || str.length() == 0) {
            m2.s("EmojiInfo", "null meanings, md5=" + af0Var.f394713d, null);
            return null;
        }
        byte[] bArrDecode = Base64.decode(af0Var.f394726t, 2);
        kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
        ze0 ze0Var = new ze0();
        try {
            ze0Var.parseFrom(bArrDecode);
            StringBuilder sb6 = new StringBuilder("handle Md5=");
            sb6.append(af0Var.f394713d);
            sb6.append(", attr: ");
            LinkedList meaning = ze0Var.f415955d;
            sb6.append(meaning);
            m2.j("EmojiInfo", sb6.toString(), null);
            kotlin.jvm.internal.o.f(meaning, "meaning");
            ArrayList arrayList = new ArrayList();
            for (Object obj : meaning) {
                String str2 = (String) obj;
                if (!(str2 == null || str2.length() == 0)) {
                    arrayList.add(obj);
                }
            }
            return n0.e0(arrayList, ",", null, null, 0, null, null, 62, null);
        } catch (IOException unused) {
            return null;
        }
    }
}
