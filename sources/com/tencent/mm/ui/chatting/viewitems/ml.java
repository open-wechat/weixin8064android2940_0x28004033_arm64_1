package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ml implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rt f191802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191804f;

    public ml(ChattingItemDyeingTemplate chattingItemDyeingTemplate, rt rtVar, String str) {
        this.f191804f = chattingItemDyeingTemplate;
        this.f191802d = rtVar;
        this.f191803e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        rt rtVar = this.f191802d;
        if (rtVar.f192327e == null) {
            return;
        }
        int height = rtVar.f192329f.getHeight();
        int width = rtVar.f192329f.getWidth();
        Integer numValueOf = Integer.valueOf(width);
        Integer numValueOf2 = Integer.valueOf(height);
        String str = this.f191803e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[fillHeaderVBackground] after post\uff0curl: %s, targetWidth\uff1a%s\uff0c targetHeight\uff1a%s", str, numValueOf, numValueOf2);
        if (height == 0 || width == 0) {
            this.f191804f.h1(rtVar.f192327e);
            return;
        }
        ViewGroup.LayoutParams layoutParams = rtVar.f192327e.getLayoutParams();
        layoutParams.height = height;
        layoutParams.width = width;
        rtVar.f192327e.setLayoutParams(layoutParams);
        rtVar.f192327e.setTag(R.id.k7p, str);
        Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(str);
        if (bitmapFa == null) {
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(str, new ll(this, height, width));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", " [fillHeaderVBackground]load] use cacheBitmap", null);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191804f;
        ImageView imageView = rtVar.f192327e;
        String str2 = this.f191803e;
        chattingItemDyeingTemplate.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ol(chattingItemDyeingTemplate, bitmapFa, height, width, imageView, str2));
    }
}
