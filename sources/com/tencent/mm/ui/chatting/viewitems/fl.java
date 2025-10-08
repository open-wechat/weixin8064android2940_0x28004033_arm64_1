package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class fl implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f191043a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191044b;

    public fl(ChattingItemDyeingTemplate chattingItemDyeingTemplate, ImageView imageView) {
        this.f191044b = chattingItemDyeingTemplate;
        this.f191043a = imageView;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        ((rd5.t0) rd5.t0.f344539d).B(new el(this, bVar));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
