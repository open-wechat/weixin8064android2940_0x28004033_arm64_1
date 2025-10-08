package com.tencent.mm.pluginsdk.ui.tools;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public List f181323a = new ArrayList();

    public m0(l0 l0Var) {
    }

    public void a(String str) {
        this.f181323a = new ArrayList();
        if (str == null || str.length() == 0) {
            return;
        }
        for (String str2 : str.split(";")) {
            this.f181323a.add(str2);
        }
    }

    public String b() {
        List list = this.f181323a;
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f181323a.iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
            stringBuffer.append(";");
        }
        return stringBuffer.toString();
    }
}
