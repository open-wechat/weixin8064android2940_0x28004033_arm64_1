package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class sn {

    /* renamed from: a, reason: collision with root package name */
    public final int f32910a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32911b;

    /* renamed from: c, reason: collision with root package name */
    private final String f32912c = "_night";

    /* renamed from: d, reason: collision with root package name */
    private final List<st> f32913d;

    public sn(int i16, int i17, List<st> list) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f32913d = copyOnWriteArrayList;
        this.f32910a = i16;
        this.f32911b = i17;
        copyOnWriteArrayList.addAll(list);
        Collections.sort(list, new Comparator<st>() { // from class: com.tencent.mapsdk.internal.sn.1
            private static int a(st stVar, st stVar2) {
                return stVar2.a() - stVar.a();
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(st stVar, st stVar2) {
                return stVar2.a() - stVar.a();
            }
        });
    }

    private int b() {
        return this.f32911b;
    }

    public final Object[] a(gb gbVar, boolean z16) {
        String str;
        for (st stVar : this.f32913d) {
            if (stVar.a(gbVar)) {
                Bitmap bitmapA = stVar.a(z16);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(stVar.f32958c);
                sb6.append(z16 ? "_night" : "");
                String string = sb6.toString();
                return (!z16 || (str = stVar.f32960e) == null || str.length() <= 0) ? new Object[]{string, stVar.f32959d, bitmapA} : new Object[]{string, stVar.f32960e, bitmapA};
            }
        }
        return null;
    }

    private int a() {
        return this.f32910a;
    }
}
