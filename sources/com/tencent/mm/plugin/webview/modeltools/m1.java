package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f173267a = new LinkedList();

    public final void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        synchronized (this.f173267a) {
            String str2 = (String) this.f173267a.peekLast();
            String strEncode = URLEncoder.encode(str);
            if (str2 == null || !str2.equals(strEncode)) {
                this.f173267a.addLast(strEncode);
            }
            if (this.f173267a.size() > 10) {
                this.f173267a.removeFirst();
            }
        }
    }

    public String[] b() {
        String[] strArr;
        synchronized (this.f173267a) {
            strArr = new String[this.f173267a.size()];
            Iterator it = this.f173267a.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                strArr[i16] = (String) it.next();
                i16++;
            }
        }
        return strArr;
    }
}
