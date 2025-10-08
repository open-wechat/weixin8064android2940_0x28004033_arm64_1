package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Bitmap;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import java.io.ByteArrayOutputStream;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ i1 f111946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(i1 i1Var) {
        super(2);
        this.f111946d = i1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g((mj0.n) obj, "<anonymous parameter 0>");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostCoverWidget", "setCover: onTaskEnd, resource:" + bitmap, null);
        if (bitmap != null) {
            FinderMedia finderMedia = new FinderMedia();
            i1 i1Var = this.f111946d;
            finderMedia.setUrl(i1Var.f112038m);
            finderMedia.setMediaType(9);
            finderMedia.setThumbUrl(i1Var.f112038m);
            finderMedia.setVideoDuration(0);
            finderMedia.setWidth(bitmap.getWidth());
            finderMedia.setHeight(bitmap.getHeight());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                String strB = com.tencent.mm.sdk.platformtools.z2.b(byteArrayOutputStream.toByteArray());
                if (strB == null) {
                    strB = "";
                }
                finderMedia.setMd5sum(strB);
            } catch (Throwable unused) {
                finderMedia.setMd5sum("");
            }
            finderMedia.setCoverUrl(i1Var.f112038m);
            i1Var.f112039n = finderMedia;
        }
        return oh5.f0.f319900a;
    }
}
