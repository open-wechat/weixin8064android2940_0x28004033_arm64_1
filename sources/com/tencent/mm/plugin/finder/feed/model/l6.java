package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.storage.e30;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class l6 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((e30) obj2).field_createTime), Integer.valueOf(((e30) obj).field_createTime));
    }
}
