package com.tencent.mm.vfs;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class g1 implements j65.a {

    /* renamed from: a */
    public final /* synthetic */ Map f199632a;

    /* renamed from: b */
    public final /* synthetic */ h1 f199633b;

    public g1(h1 h1Var, Map map) {
        this.f199633b = h1Var;
        this.f199632a = map;
    }

    @Override // j65.a
    public Iterable a(Object obj) {
        String str = (String) obj;
        HashMap map = new HashMap(this.f199632a);
        h1 h1Var = this.f199633b;
        if (h1Var.f199655g == null) {
            map.put(h1Var.f199654f, str);
        } else {
            int i16 = 0;
            int i17 = 0;
            while (true) {
                int iIndexOf = str.indexOf(h1Var.f199656h, i16);
                if (iIndexOf < 0 || h1Var.f199655g.size() - i17 <= 1) {
                    break;
                }
                map.put((String) h1Var.f199655g.get(i17), str.substring(i16, iIndexOf));
                i16 = iIndexOf + 1;
                i17++;
            }
            map.put((String) h1Var.f199655g.get(i17), str.substring(i16));
        }
        Object obj2 = h1Var.f199652d;
        if (!(obj2 instanceof FileSystem)) {
            return ((h1) obj2).b(map);
        }
        q2 q2Var = (q2) ((FileSystem) obj2).b(map);
        if (q2Var == NullFileSystem.f()) {
            return null;
        }
        return Collections.singleton(q2Var);
    }
}
