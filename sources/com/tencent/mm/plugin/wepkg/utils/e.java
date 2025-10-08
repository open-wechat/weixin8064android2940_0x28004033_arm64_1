package com.tencent.mm.plugin.wepkg.utils;

import com.tencent.mm.plugin.wepkg.model.p0;
import java.util.List;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f178275d;

    public e(g gVar, List list) {
        this.f178275d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = 0;
        while (true) {
            List list = this.f178275d;
            if (i16 >= list.size() || i16 >= 5) {
                return;
            }
            p0.b().d((String) list.get(i16), false);
            i16++;
        }
    }
}
