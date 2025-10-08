package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class nl implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f191900d;

    /* renamed from: e */
    public final /* synthetic */ ol f191901e;

    public nl(ol olVar, Bitmap bitmap) {
        this.f191901e = olVar;
        this.f191900d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        ol olVar = this.f191901e;
        ImageView imageView = olVar.f191998g;
        if (imageView == null) {
            return;
        }
        String str = (String) imageView.getTag(R.id.k7p);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[setBackgroundBitmap] final set bitmap\uff0curl :%s\uff0coldUrl\uff1a%s", olVar.f191999h, str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(olVar.f191999h) && olVar.f191999h.equals(str) && (bitmap = this.f191900d) != null) {
            olVar.f191998g.setImageBitmap(bitmap);
            olVar.f191998g.setVisibility(0);
        } else {
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = olVar.f192000i;
            ImageView imageView2 = olVar.f191998g;
            String str2 = ChattingItemDyeingTemplate.f190406r1;
            chattingItemDyeingTemplate.h1(imageView2);
        }
    }
}
