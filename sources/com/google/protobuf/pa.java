package com.google.protobuf;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class pa extends RuntimeException {
    public pa(o8 o8Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public pa(List list) {
        StringBuilder sb6 = new StringBuilder("Message missing required fields: ");
        Iterator it = list.iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z16) {
                z16 = false;
            } else {
                sb6.append(", ");
            }
            sb6.append(str);
        }
        super(sb6.toString());
    }
}
