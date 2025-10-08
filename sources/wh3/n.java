package wh3;

import android.os.Bundle;
import android.util.Size;
import com.tencent.mm.modelcontrol.VideoTransPara;
import ui3.y;

/* loaded from: classes13.dex */
public final class n extends t63.g implements v63.o, w63.k, com.tencent.mm.plugin.api.recordView.h {

    /* renamed from: d */
    public l f392116d;

    /* renamed from: e */
    public String f392117e;

    /* renamed from: f */
    public VideoTransPara f392118f;

    /* renamed from: i */
    public float f392121i;

    /* renamed from: m */
    public int f392122m;

    /* renamed from: p */
    public float[] f392125p;

    /* renamed from: q */
    public Size f392126q;

    /* renamed from: g */
    public long f392119g = -1;

    /* renamed from: h */
    public float f392120h = -1.0f;

    /* renamed from: n */
    public boolean f392123n = true;

    /* renamed from: o */
    public boolean f392124o = true;

    @Override // v63.o
    public boolean a(byte[] bArr) {
        l lVar = this.f392116d;
        if (lVar != null) {
            return lVar.y(bArr);
        }
        return false;
    }

    @Override // w63.k
    public void b(int i16) {
        l lVar = this.f392116d;
        if (lVar != null) {
            lVar.reset();
        }
    }

    public void c(float f16, float f17) {
        if (this.f392124o) {
            Bundle bundle = new Bundle();
            bundle.putFloat("PARAM_POINT_X", f16);
            bundle.putFloat("PARAM_POINT_Y", f17);
            l lVar = this.f392116d;
            if (lVar != null) {
                lVar.l(y.f373217h, bundle);
            }
        }
    }

    public void d() {
        if (this.f392123n) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_BOOLEAN", false);
            bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_SCROLL_BOOLEAN", false);
            bundle.putInt("PARAM_PREPARE_CAMERA_ZOOM_FACTOR_INT", 1);
            l lVar = this.f392116d;
            if (lVar != null) {
                lVar.l(y.f373211e, bundle);
            }
        }
    }

    public void e() {
        if (this.f392123n) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_BOOLEAN", true);
            bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_SCROLL_BOOLEAN", false);
            bundle.putInt("PARAM_PREPARE_CAMERA_ZOOM_FACTOR_INT", 1);
            l lVar = this.f392116d;
            if (lVar != null) {
                lVar.l(y.f373211e, bundle);
            }
        }
    }
}
