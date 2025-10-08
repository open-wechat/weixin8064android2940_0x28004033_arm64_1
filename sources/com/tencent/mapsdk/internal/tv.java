package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.tencent.mapsdk.engine.jni.models.IconImageInfo;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public final class tv implements om {

    /* renamed from: c, reason: collision with root package name */
    private Context f33669c;

    /* renamed from: d, reason: collision with root package name */
    private final float f33670d;

    /* renamed from: e, reason: collision with root package name */
    private String f33671e;

    /* renamed from: f, reason: collision with root package name */
    private String f33672f;

    public tv(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.f33669c = applicationContext;
        this.f33670d = hs.a(applicationContext);
        this.f33671e = str;
    }

    private Bitmap b(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        InputStream inputStreamB = kt.b(mz.a(this.f33669c, (TencentMapOptions) null).a(this.f33671e) + str);
        if (inputStreamB == null) {
            inputStreamB = kt.b(mz.a(this.f33669c, (TencentMapOptions) null).b(this.f33671e) + str);
        }
        if (inputStreamB == null) {
            inputStreamB = kt.b(mz.a(this.f33669c, (TencentMapOptions) null).e() + str);
        }
        if (inputStreamB == null && this.f33672f != null) {
            inputStreamB = kt.a(new File(this.f33672f, str));
        }
        if (inputStreamB == null) {
            if (mw.a() != null) {
                inputStreamB = mw.b(this.f33669c, mw.a() + str);
            } else if (mw.b() != null) {
                inputStreamB = kt.b(mw.b() + str);
            }
        }
        if (inputStreamB == null) {
            inputStreamB = mw.a(this.f33669c, str);
        }
        if (inputStreamB == null) {
            inputStreamB = mw.b(this.f33669c, str);
        }
        if (inputStreamB == null) {
            return null;
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamB);
        kt.a((Closeable) inputStreamB);
        return bitmapDecodeStream;
    }

    @Override // com.tencent.mapsdk.internal.om
    public final String a() {
        return null;
    }

    @Override // com.tencent.mapsdk.internal.om
    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("../")) {
            str = str.replaceAll("\\.\\./", "");
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f33672f = str;
    }

    @Override // com.tencent.mapsdk.internal.om
    public final void a(String str, IconImageInfo iconImageInfo) throws IOException {
        Bitmap bitmapA = hl.f31209b.a(str);
        if (bitmapA == null) {
            bitmapA = hl.f31209b.a(str);
        }
        iconImageInfo.bitmap = bitmapA;
        if (!str.endsWith(ep.f30812s) && !str.contains("@2x")) {
            if (!str.endsWith("@3x.png") && !str.contains("@3x")) {
                iconImageInfo.scale = this.f33670d;
            } else {
                iconImageInfo.scale = 3.0f;
            }
        } else {
            iconImageInfo.scale = 2.0f;
        }
        if (this.f33669c != null && bitmapA == null) {
            try {
                if (str.startsWith("poi_icon") || str.startsWith(ep.f30811r)) {
                    bitmapA = b(hr.b(str) + ep.f30812s);
                }
                if (bitmapA != null) {
                    iconImageInfo.bitmap = bitmapA;
                    iconImageInfo.scale = 2.0f;
                    return;
                }
                iconImageInfo.bitmap = b(str);
                if (!str.equals(om.f32031a) && !str.equals(om.f32032b)) {
                    iconImageInfo.scale = 1.0f;
                    return;
                }
                iconImageInfo.scale = this.f33670d;
            } catch (OutOfMemoryError unused) {
            }
        }
    }
}
