package com.tencent.mm.plugin.scanner.model;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import com.tencent.mm.plugin.scanner.ui.ScanTranslationResultUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class p2 extends wn3.j {
    public p2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f394016f = context;
    }

    @Override // wn3.d
    /* renamed from: d */
    public void b(long j16, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("key_translate_file_path");
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            ((rd5.t0) rd5.t0.f344539d).a(new n2(this, string));
            return;
        }
        byte[] byteArray = bundle.getByteArray("key_translate_yuv_byte_array");
        if (byteArray == null) {
            byteArray = new byte[0];
        }
        byte[] bArr = byteArray;
        if (!(bArr.length == 0)) {
            ((rd5.t0) rd5.t0.f344539d).a(new o2(this, bArr, (Point) bundle.getParcelable("key_translate_camera_resolution"), bundle.getInt("key_translate_camera_rotation", 0), bundle.getLong("key_translate_capture_time", 0L)));
        }
    }

    @Override // wn3.d
    public void destroy() {
    }

    public final void e(String path, int i16, Bitmap bitmap, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslateHandler", "jumpResultUI originPath: %s, captureTime: %d", path, Long.valueOf(j16));
        ConcurrentHashMap concurrentHashMap = r2.f149692a;
        kotlin.jvm.internal.o.g(path, "path");
        r2.f149692a.put(path, bitmap);
        Intent intent = new Intent();
        intent.putExtra("key_translation_origin_image_path", path);
        intent.putExtra("key_translation_source", i16);
        intent.putExtra("key_translation_capture_time", j16);
        intent.setClass(this.f394016f, ScanTranslationResultUI.class);
        Context context = this.f394016f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/scanner/model/ScanTranslateHandler", "jumpResultUI", "(Ljava/lang/String;ILandroid/graphics/Bitmap;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/scanner/model/ScanTranslateHandler", "jumpResultUI", "(Ljava/lang/String;ILandroid/graphics/Bitmap;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
