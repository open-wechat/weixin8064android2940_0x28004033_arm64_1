package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class jb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb f101188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f101189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(kb kbVar, FinderItem finderItem) {
        super(0);
        this.f101188d = kbVar;
        this.f101189e = finderItem;
    }

    @Override // di5.a
    public Object invoke() {
        pj0.t tVar;
        HashMap map = new HashMap();
        kb kbVar = this.f101188d;
        int size = kbVar.f101040m.size();
        for (int i16 = 0; i16 < size; i16++) {
            ArrayList arrayList = kbVar.f101040m;
            ((sf2.e1) arrayList.get(i16)).f355321d.set(4, 1);
            String string = ((sf2.e1) arrayList.get(i16)).f355321d.getString(5);
            if (string == null) {
                string = "";
            }
            map.put(string, new oh5.l(((sf2.e1) arrayList.get(i16)).f355321d, Integer.valueOf(i16)));
        }
        ib ibVar = new ib(kbVar, map);
        FinderItem finderItem = this.f101189e;
        if (finderItem != null && (tVar = kbVar.f101039i) != null) {
            tVar.b(new pj0.r(new fd(true, finderItem, kbVar, ibVar), null, 2, null));
        }
        return oh5.f0.f319900a;
    }
}
