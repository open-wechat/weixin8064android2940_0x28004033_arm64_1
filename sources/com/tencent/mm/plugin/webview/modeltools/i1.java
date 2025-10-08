package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f173234a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f173235b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f173236c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f173237d = new HashMap();

    public void a(int i16, String str) {
        boolean zY = x8.y(str, false);
        HashSet hashSet = this.f173236c;
        if (zY) {
            hashSet.add(Integer.valueOf(i16));
        } else {
            hashSet.remove(Integer.valueOf(i16));
        }
    }
}
