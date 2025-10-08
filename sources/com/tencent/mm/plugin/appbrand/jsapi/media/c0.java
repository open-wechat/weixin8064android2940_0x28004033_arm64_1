package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class c0 implements ue.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f76900a;

    public c0(e65.b bVar) {
        this.f76900a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [ph5.p0] */
    @Override // ue.k
    public final void onResult(int i16, Intent intent) {
        e65.b bVar = this.f76900a;
        if (intent == null || i16 == 0) {
            bVar.c(v.f77244a);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
        ?? r26 = ph5.p0.f327427d;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = r26;
        }
        arrayList.addAll(stringArrayListExtra);
        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("CropImage_OutputPath_List");
        ArrayList<String> arrayList2 = r26;
        if (stringArrayListExtra2 != null) {
            arrayList2 = stringArrayListExtra2;
        }
        arrayList.addAll(arrayList2);
        Object[] objArr = new Object[1];
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(new com.tencent.mm.vfs.r6((String) it.next()));
        }
        objArr[0] = new x(arrayList3, 1);
        bVar.c(objArr);
    }
}
