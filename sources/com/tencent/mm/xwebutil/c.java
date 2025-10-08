package com.tencent.mm.xwebutil;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.o1;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class c implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f201450a;

    public c(ValueCallback valueCallback) {
        this.f201450a = valueCallback;
    }

    @Override // com.tencent.xweb.o1
    public void a() {
    }

    @Override // com.tencent.xweb.o1
    public void b(String str, HashMap map) {
        ValueCallback valueCallback;
        if (map == null) {
            m2.e("XFilesReaderLogic", "onGeneralCallback error, param is null", null);
            return;
        }
        if ("gc_onCustomMenuClick".equals(str)) {
            Object obj = map.get("gc_customMenuId");
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                m2.j("XFilesReaderLogic", "onGeneralCallback onCustomMenuClick, id = " + iIntValue, null);
                if (iIntValue == 0 && (valueCallback = this.f201450a) != null) {
                    valueCallback.onReceiveValue("xwebFileReaderMenuEditClick");
                }
            }
        }
    }

    @Override // com.tencent.xweb.o1
    public void c() {
        ValueCallback valueCallback = this.f201450a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue("xwebFileReaderUserOperated");
        }
    }

    @Override // com.tencent.xweb.o1
    public void d(int i16, Bitmap bitmap) {
    }

    @Override // com.tencent.xweb.o1
    public void e(int i16) {
    }

    @Override // com.tencent.xweb.o1
    public void f(int i16, int i17, int i18) {
    }

    @Override // com.tencent.xweb.o1
    public void g(int i16, float f16, int i17, int i18, int i19, int i26) {
    }

    @Override // com.tencent.xweb.o1
    public void h(MotionEvent motionEvent) {
    }

    @Override // com.tencent.xweb.o1
    public void i() {
        ValueCallback valueCallback = this.f201450a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue("xwebFileReaderReachEnd");
        }
    }

    @Override // com.tencent.xweb.o1
    public void onDoubleTap(MotionEvent motionEvent) {
    }
}
