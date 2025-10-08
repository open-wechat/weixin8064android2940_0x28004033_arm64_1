package js4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h extends ArrayList {
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        m2.j("InterceptArrayList", "InterceptArrayList.add index object", null);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m2.j("InterceptArrayList", "InterceptArrayList.add", null);
        return true;
    }
}
