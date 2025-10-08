package com.tencent.mm.sdk.platformtools;

import android.text.TextUtils;
import java.util.List;

/* loaded from: classes9.dex */
public class r9 implements o0.a {
    @Override // o0.a
    public Object apply(Object obj) {
        List list = (List) obj;
        StringBuilder sb6 = new StringBuilder();
        String str = null;
        for (int i16 = 0; i16 < list.size(); i16++) {
            Object obj2 = list.get(i16);
            String string = obj2.toString();
            if (!TextUtils.isEmpty(string)) {
                if ((obj2 instanceof n9) && s9.f182493b && !((n9) obj2).f182384c) {
                    if (!TextUtils.isEmpty(str) && s9.a(str, string)) {
                        sb6.append(' ');
                    }
                    sb6.append(string);
                    if (i16 < list.size() - 1 && s9.a(string, list.get(i16 + 1).toString())) {
                        sb6.append(' ');
                    }
                    str = null;
                } else {
                    sb6.append(string);
                    str = string;
                }
            }
        }
        return sb6.toString();
    }
}
