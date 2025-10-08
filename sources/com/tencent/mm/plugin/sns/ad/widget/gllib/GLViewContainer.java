package com.tencent.mm.plugin.sns.ad.widget.gllib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;
import qv3.a;
import qv3.d;
import qv3.g;
import qv3.h;
import qv3.i;

/* loaded from: classes4.dex */
public class GLViewContainer extends GLSurfaceView implements h {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f153789q = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Context f153790d;

    /* renamed from: e, reason: collision with root package name */
    public int f153791e;

    /* renamed from: f, reason: collision with root package name */
    public int f153792f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f153793g;

    /* renamed from: h, reason: collision with root package name */
    public int f153794h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f153795i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f153796m;

    /* renamed from: n, reason: collision with root package name */
    public final float[] f153797n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f153798o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f153799p;

    public GLViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153793g = false;
        this.f153795i = new HashMap();
        this.f153796m = new ArrayList();
        this.f153797n = new float[16];
        this.f153798o = new float[16];
        this.f153799p = new float[16];
        this.f153790d = context;
        setEGLContextClientVersion(2);
        setZOrderOnTop(true);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        getHolder().setFormat(1);
        setRenderer(new g(this, context));
        setRenderMode(0);
    }

    public static /* synthetic */ ArrayList a(GLViewContainer gLViewContainer) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        ArrayList arrayList = gLViewContainer.f153796m;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        return arrayList;
    }

    public static /* synthetic */ int b(GLViewContainer gLViewContainer) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        int i16 = gLViewContainer.f153791e;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        return i16;
    }

    public static /* synthetic */ int c(GLViewContainer gLViewContainer) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        int i16 = gLViewContainer.f153792f;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        return i16;
    }

    public void d(a aVar) {
        SnsMethodCalculate.markStartTimeMs("addView", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        queueEvent(new d(this, aVar));
        SnsMethodCalculate.markEndTimeMs("addView", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
    }

    public a e(int i16) {
        SnsMethodCalculate.markStartTimeMs("getChildAt", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        if (i16 < 0 || i16 >= getChildCount()) {
            SnsMethodCalculate.markEndTimeMs("getChildAt", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
            return null;
        }
        a aVar = (a) this.f153796m.get(i16);
        SnsMethodCalculate.markEndTimeMs("getChildAt", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        return aVar;
    }

    public int f(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("getTextureId", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        if (bitmap != null) {
            int iHashCode = bitmap.hashCode();
            HashMap map = this.f153795i;
            iIntValue = map.containsKey(Integer.valueOf(iHashCode)) ? ((Integer) map.get(Integer.valueOf(iHashCode))).intValue() : -1;
            if (iIntValue <= 0 && (iIntValue = i.b(bitmap)) > 0) {
                map.put(Integer.valueOf(iHashCode), Integer.valueOf(iIntValue));
            }
        }
        SnsMethodCalculate.markEndTimeMs("getTextureId", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        return iIntValue;
    }

    public void g(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("glOnSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        SnsMethodCalculate.markEndTimeMs("glOnSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
    }

    public int getChildCount() {
        SnsMethodCalculate.markStartTimeMs("getChildCount", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        int size = this.f153796m.size();
        SnsMethodCalculate.markEndTimeMs("getChildCount", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        return size;
    }

    @Override // qv3.h
    public Rect getGlobalVisibleRect() {
        SnsMethodCalculate.markStartTimeMs("getGlobalVisibleRect", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        SnsMethodCalculate.markEndTimeMs("getGlobalVisibleRect", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        return rect;
    }

    @Override // android.view.View, qv3.h
    public void invalidate() {
        SnsMethodCalculate.markStartTimeMs("invalidate", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        requestRender();
        SnsMethodCalculate.markEndTimeMs("invalidate", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
    }
}
