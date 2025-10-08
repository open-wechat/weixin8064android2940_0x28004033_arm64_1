package com.tencent.mm.app;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class d3 extends d {

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f50694j;

    public d3(String str) {
        this(null, str, true, false);
    }

    public d3(String str, boolean z16) {
        this(null, str, true, z16);
    }

    public d3(List list, String str, final boolean z16, final boolean z17) {
        super(list, str, z16, z17, null, new b() { // from class: com.tencent.mm.app.d3$$a
            @Override // com.tencent.mm.app.a
            public final void a(Object obj, Object obj2, String str2) {
                JSONObject jSONObject = (JSONObject) obj2;
                Iterator it = ((d3) obj).f50694j.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).b(jSONObject, z16, z17);
                }
            }
        });
        this.f50694j = new ArrayList(12);
    }
}
