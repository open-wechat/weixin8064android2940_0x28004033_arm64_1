package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class ll implements d30.l0 {

    /* renamed from: a */
    public final /* synthetic */ int f191730a;

    /* renamed from: b */
    public final /* synthetic */ int f191731b;

    /* renamed from: c */
    public final /* synthetic */ ml f191732c;

    public ll(ml mlVar, int i16, int i17) {
        this.f191732c = mlVar;
        this.f191730a = i16;
        this.f191731b = i17;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        ml mlVar = this.f191732c;
        if (bitmap == null || bitmap.isRecycled() || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", " [fillHeaderVBackground] load url\uff0cerror: %s", str);
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = mlVar.f191804f;
            ImageView imageView = mlVar.f191802d.f192327e;
            String str3 = ChattingItemDyeingTemplate.f190406r1;
            chattingItemDyeingTemplate.h1(imageView);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", " [fillHeaderVBackground]load] load url\uff0c success : %s", str);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate2 = mlVar.f191804f;
        ImageView imageView2 = mlVar.f191802d.f192327e;
        int i16 = this.f191730a;
        int i17 = this.f191731b;
        String str4 = ChattingItemDyeingTemplate.f190406r1;
        chattingItemDyeingTemplate2.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ol(chattingItemDyeingTemplate2, bitmap, i16, i17, imageView2, str));
    }
}
