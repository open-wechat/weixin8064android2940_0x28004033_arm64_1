package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class qs extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f112954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f112955e;

    public qs(zs zsVar, Context context) {
        this.f112954d = zsVar;
        this.f112955e = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList linkedList = this.f112954d.K;
        if (linkedList != null) {
            return linkedList.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0af7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0b3f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0b50  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r47, int r48) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2923
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.qs.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = com.tencent.mm.ui.ad.b(this.f112955e).inflate(R.layout.e5i, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new pr(this.f112954d, viewInflate);
    }
}
