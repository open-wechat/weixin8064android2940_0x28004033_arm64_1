package com.tencent.mm.ui.chatting.presenter;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b implements zc1.x {

    /* renamed from: a */
    public final /* synthetic */ boolean f189862a;

    /* renamed from: b */
    public final /* synthetic */ i f189863b;

    public b(i iVar, boolean z16) {
        this.f189863b = iVar;
        this.f189862a = z16;
    }

    public void a(LinkedList linkedList) {
        a aVar = new a(this, linkedList);
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            x3.h(aVar);
        } else {
            aVar.run();
        }
    }
}
