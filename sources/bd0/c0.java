package bd0;

import android.content.Context;
import android.graphics.Point;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import io.flutter.embedding.engine.FlutterEngine;
import kotlinx.coroutines.u2;

/* loaded from: classes12.dex */
public final class c0 {

    /* renamed from: a */
    public final boolean f14229a;

    /* renamed from: b */
    public final ImageReader f14230b;

    /* renamed from: c */
    public boolean f14231c;

    /* renamed from: d */
    public FlutterEngine f14232d;

    /* renamed from: e */
    public final kotlinx.coroutines.b0 f14233e;

    /* renamed from: f */
    public di5.a f14234f;

    /* renamed from: g */
    public final int f14235g;

    /* renamed from: h */
    public final int f14236h;

    public c0(Context context, Point point, boolean z16) {
        ImageReader imageReaderNewInstance;
        kotlin.jvm.internal.o.g(context, "context");
        this.f14229a = z16;
        this.f14233e = u2.a(null, 1, null);
        point = point == null ? r.f14420a.getDisplayRealSize(context) : point;
        int i16 = point.x;
        this.f14235g = i16;
        int i17 = point.y;
        this.f14236h = i17;
        if (Build.VERSION.SDK_INT >= 29) {
            imageReaderNewInstance = ImageReader.newInstance(i16, i17, 1, 1, 768L);
            kotlin.jvm.internal.o.d(imageReaderNewInstance);
        } else {
            imageReaderNewInstance = ImageReader.newInstance(i16, i17, 1, 1);
            kotlin.jvm.internal.o.d(imageReaderNewInstance);
        }
        this.f14230b = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(new a0(this), new Handler(Looper.getMainLooper()));
    }
}
