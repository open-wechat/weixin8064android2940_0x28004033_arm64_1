package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tm implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f103234d;

    /* renamed from: e */
    public final /* synthetic */ an f103235e;

    public tm(ArrayList arrayList, an anVar) {
        this.f103234d = arrayList;
        this.f103235e = anVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = new Intent();
        intent.putExtra("extra_poi_list", this.f103234d);
        an anVar = this.f103235e;
        anVar.f101159d.setResult(-1, intent);
        anVar.f101159d.finish();
    }
}
