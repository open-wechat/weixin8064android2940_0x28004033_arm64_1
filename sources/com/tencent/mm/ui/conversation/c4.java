package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes12.dex */
public class c4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f194707a;

    /* renamed from: b, reason: collision with root package name */
    public final Queue f194708b;

    public c4(Context context, final int i16) {
        this.f194708b = new ArrayDeque(i16);
        this.f194707a = context;
        ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.ui.conversation.c4$$a
            @Override // java.lang.Runnable
            public final void run() {
                c4 c4Var = this.f194709d;
                int i17 = i16;
                for (int i18 = 0; i18 < i17; i18++) {
                    View viewInflate = LayoutInflater.from(c4Var.f194707a).inflate(R.layout.e1h, (ViewGroup) null);
                    synchronized (c4Var) {
                        ((ArrayDeque) c4Var.f194708b).offer(viewInflate);
                    }
                }
                c4Var.getClass();
            }
        });
    }
}
