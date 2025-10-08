package com.tencent.mm.pluginsdk.ui;

import android.graphics.Bitmap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class w implements p1, q1 {

    /* renamed from: d */
    public final p1 f181570d;

    /* renamed from: e */
    public final HashMap f181571e = new HashMap();

    public w(p1 p1Var) {
        this.f181570d = p1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        return this.f181570d.A6();
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 t1Var) {
        b(t1Var.f180886m).Q4(t1Var);
        this.f181570d.Q4(t1Var);
    }

    @Override // com.tencent.mm.pluginsdk.ui.q1
    public boolean a(String str) {
        p1 p1VarB = b(str);
        if (p1VarB instanceof q1) {
            return ((q1) p1VarB).a(str);
        }
        return true;
    }

    public final p1 b(String str) {
        if (str == null) {
            return this.f181570d;
        }
        synchronized (this.f181571e) {
            for (Map.Entry entry : this.f181571e.entrySet()) {
                if (str.endsWith((String) entry.getKey())) {
                    return (p1) entry.getValue();
                }
            }
            Iterator it = ((zq.c) zq.g.f(s1.class)).all().iterator();
            while (it.hasNext()) {
                p1 p1Var = ((s1) ((zq.q) it.next()).get()).get(str);
                if (p1Var != null) {
                    return p1Var;
                }
            }
            return this.f181570d;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        return b(str).e0(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String str, int i16, int i17, int i18) {
        return b(str).e9(str, i16, i17, i18);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        return b(str).loadBitmap(str);
    }
}
