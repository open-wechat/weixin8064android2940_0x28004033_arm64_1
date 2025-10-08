package com.tencent.mm.sdk.platformtools;

import java.util.ArrayList;

/* loaded from: classes5.dex */
public class t8 implements v8 {

    /* renamed from: a, reason: collision with root package name */
    public int f182519a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f182520b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f182521c;

    public t8(StringBuilder sb6, ArrayList arrayList) {
        this.f182520b = sb6;
        this.f182521c = arrayList;
    }

    public void a(String str) {
        if (this.f182519a < 30) {
            StringBuilder sb6 = this.f182520b;
            sb6.append(str);
            sb6.append('\n');
        } else {
            this.f182521c.add(str);
        }
        this.f182519a++;
    }
}
