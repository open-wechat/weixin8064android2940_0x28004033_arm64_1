package com.tencent.mm.plugin.game.luggage.jsapi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zc.b f131179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131180f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f131181g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f131182h;

    public a4(x3 x3Var, String str, zc.b bVar, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, String str2, String str3) {
        this.f131178d = str;
        this.f131179e = bVar;
        this.f131180f = q5Var;
        this.f131181g = str2;
        this.f131182h = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f131178d;
        if (x8.K0(str)) {
            String str2 = this.f131181g;
            boolean zK0 = x8.K0(str2);
            String str3 = this.f131182h;
            if (zK0 && x8.K0(str3)) {
                return;
            }
            z3 z3Var = new z3(this);
            Bundle bundle = new Bundle();
            bundle.putString("url", str2);
            bundle.putString(gl.d4.COL_LOCALID, str3);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, g4.class, z3Var);
            return;
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        int length = bArrDecode.length;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArrDecode);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/jsapi/JsApiSaveImageToPhotosAlbum$2", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/game/luggage/jsapi/JsApiSaveImageToPhotosAlbum$2", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        x3.i("", "", bitmapDecodeByteArray, ((com.tencent.mm.plugin.game.luggage.page.x0) this.f131179e.f443391a).f443406d, this.f131180f);
    }
}
