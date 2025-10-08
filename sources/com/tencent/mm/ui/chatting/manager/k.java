package com.tencent.mm.ui.chatting.manager;

import android.content.Intent;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import rd5.t0;

/* loaded from: classes7.dex */
public class k implements oq4.h {

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f189740b = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f189741a;

    public k(nx4.c cVar) {
        this.f189741a = new WeakReference(cVar);
    }

    public void a(Intent intent, int i16, oq4.g gVar) {
        nx4.c cVar = (nx4.c) this.f189741a.get();
        BaseChattingUIFragment baseChattingUIFragment = cVar != null ? cVar.f315264l : null;
        if (baseChattingUIFragment == null) {
            return;
        }
        WeakHashMap weakHashMap = f189740b;
        HashMap map = (HashMap) weakHashMap.get(baseChattingUIFragment);
        if (map == null) {
            map = new HashMap();
            weakHashMap.put(baseChattingUIFragment, map);
            ((t0) t0.f344539d).B(new j(this, baseChattingUIFragment));
        }
        map.put(Integer.valueOf(i16), gVar);
        baseChattingUIFragment.startActivityForResult(intent, i16);
    }
}
