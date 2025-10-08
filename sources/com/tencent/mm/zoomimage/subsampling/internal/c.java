package com.tencent.mm.zoomimage.subsampling.internal;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ va5.c f201545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f201546e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(va5.c cVar, d dVar) {
        super(0);
        this.f201545d = cVar;
        this.f201546e = dVar;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        va5.c cVar = this.f201545d;
        if (cVar != null) {
            return cVar;
        }
        d dVar = this.f201546e;
        va5.f fVar = dVar.f201552e;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        z7 z7VarA = z7.a(((va5.b) fVar).f380699a);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        InputStream inputStreamE = w6.E(z7VarA, a3.f199467a.o(z7VarA, null));
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(options);
            arrayList.add(null);
            arrayList.add(inputStreamE);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/zoomimage/subsampling/internal/DecodesKt", "decodeImageInfo", "(Lcom/tencent/mm/zoomimage/subsampling/ImageSource;)Lcom/tencent/mm/zoomimage/subsampling/ImageInfo;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            ie0.a.e(obj, BitmapFactory.decodeStream((InputStream) arrayList.get(0), (Rect) arrayList.get(1), (BitmapFactory.Options) arrayList.get(2)), "com/tencent/mm/zoomimage/subsampling/internal/DecodesKt", "decodeImageInfo", "(Lcom/tencent/mm/zoomimage/subsampling/ImageSource;)Lcom/tencent/mm/zoomimage/subsampling/ImageInfo;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            ai5.b.a(inputStreamE, null);
            String str2 = options.outMimeType;
            if (str2 == null) {
                str2 = "";
            }
            va5.c cVar2 = new va5.c(wa5.h.a(options.outWidth, options.outHeight), str2, null);
            e eVar = (e) ((oh5.n) dVar.f201553f).getValue();
            kotlin.jvm.internal.o.g(eVar, "<this>");
            long jD = wa5.h.d(cVar2.f380701a, eVar.f201562c);
            String mimeType = cVar2.f380702b;
            kotlin.jvm.internal.o.g(mimeType, "mimeType");
            return new va5.c(jD, mimeType, null);
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(inputStreamE, th6);
                throw th7;
            }
        }
    }
}
