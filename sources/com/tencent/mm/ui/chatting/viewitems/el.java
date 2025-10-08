package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class el implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ yu0.b f190948d;

    /* renamed from: e */
    public final /* synthetic */ fl f190949e;

    public el(fl flVar, yu0.b bVar) {
        this.f190949e = flVar;
        this.f190948d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        yu0.b bVar = this.f190948d;
        int i16 = bVar.f439712a;
        fl flVar = this.f190949e;
        if (i16 != 0 || bVar.f439715d == null) {
            flVar.f191043a.setVisibility(8);
            return;
        }
        flVar.f191043a.setVisibility(0);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = flVar.f191044b;
        Bitmap bitmap = bVar.f439715d;
        ImageView imageView = flVar.f191043a;
        String str = ChattingItemDyeingTemplate.f190406r1;
        chattingItemDyeingTemplate.getClass();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        boolean z16 = layoutParams.width > layoutParams.height;
        boolean z17 = bitmap.getWidth() > bitmap.getHeight();
        if (z16 != z17) {
            int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 160);
            int iA = is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 67.5f);
            if (z17) {
                iB = iA;
            }
            layoutParams.height = iB;
            imageView.setLayoutParams(layoutParams);
        }
        flVar.f191043a.setImageBitmap(bVar.f439715d);
    }
}
