package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class fl extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f116779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(List list) {
        super(1);
        this.f116779d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 feed = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(feed, "feed");
        Iterator it = this.f116779d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((BaseFinderFeed) it.next()).getItemId() == feed.getItemId()) {
                break;
            }
            i16++;
        }
        return Boolean.valueOf(i16 >= 0);
    }
}
