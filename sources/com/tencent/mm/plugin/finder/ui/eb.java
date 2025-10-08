package com.tencent.mm.plugin.finder.ui;

import java.util.Comparator;
import wq4.k04;

/* loaded from: classes2.dex */
public final class eb implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final eb f121421d = new eb();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((k04) obj2).getLong(4), ((k04) obj).getLong(4));
    }
}
