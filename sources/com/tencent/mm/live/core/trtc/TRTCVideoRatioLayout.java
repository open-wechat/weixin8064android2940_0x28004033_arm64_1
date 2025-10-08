package com.tencent.mm.live.core.trtc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ti0.a;
import ti0.b;
import ti0.c;
import ti0.d;
import ti0.e;
import ti0.f;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u000e\u001fB\u0019\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB!\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\b\u001a\u0010\u001eJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\u000eJ*\u0010\u0015\u001a\u00020\u00052\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012`\u0013\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/live/core/trtc/TRTCVideoRatioLayout;", "Lcom/tencent/mm/view/ratio/RatioLayout;", "Lti0/b;", "Lti0/a;", "callback", "Loh5/f0;", "setPluginCallback", "Ljava/util/ArrayList;", "Lui0/a;", "getTRTCDataList", "Landroid/view/TextureView;", "getCameraView", "cameraView", "setCameraView", "Lti0/e;", "getCameraLayout", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "radiusMap", "setPreviewCornerRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ti0/f", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class TRTCVideoRatioLayout extends RatioLayout implements b {

    /* renamed from: m, reason: collision with root package name */
    public final e f64578m;

    /* renamed from: n, reason: collision with root package name */
    public a f64579n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f64580o;

    /* renamed from: p, reason: collision with root package name */
    public final c f64581p;

    /* renamed from: q, reason: collision with root package name */
    public final ui0.c f64582q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f64583r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TRTCVideoRatioLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f64578m = new e(context2);
        this.f64580o = new HashMap();
        c cVar = new c(this);
        this.f64581p = cVar;
        ui0.c cVar2 = new ui0.c();
        this.f64582q = cVar2;
        setAdapter(cVar);
        setLayoutManager(cVar2);
        post(new d(this));
    }

    public final f a(String userId, int i16) {
        o.g(userId, "userId");
        HashMap map = this.f64580o;
        f fVar = (f) map.get(userId);
        if (fVar == null) {
            fVar = null;
        }
        if (fVar != null) {
            return fVar;
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        f fVar2 = new f(context);
        map.put(userId, fVar2);
        return fVar2;
    }

    /* renamed from: getCameraLayout, reason: from getter */
    public final e getF64578m() {
        return this.f64578m;
    }

    public final TextureView getCameraView() {
        return this.f64578m.getCameraView();
    }

    public final ArrayList<ui0.a> getTRTCDataList() {
        return this.f64581p.f364674c;
    }

    public final void setCameraView(TextureView cameraView) {
        o.g(cameraView, "cameraView");
        this.f64578m.setCameraView(cameraView);
    }

    public final void setPluginCallback(a callback) {
        o.g(callback, "callback");
        this.f64579n = callback;
        ui0.c cVar = this.f64582q;
        cVar.getClass();
        cVar.f373075c = callback;
    }

    public final void setPreviewCornerRadius(LinkedHashMap<String, Float> radiusMap) {
        o.g(radiusMap, "radiusMap");
        ui0.c cVar = this.f64582q;
        cVar.getClass();
        for (ui0.b bVar : cVar.f373074b) {
            Float fValueOf = radiusMap.get(bVar.f373072a.f373069a);
            if (fValueOf == null) {
                fValueOf = Float.valueOf(0.0f);
            }
            o.d(fValueOf);
            float fFloatValue = fValueOf.floatValue();
            View view = bVar.f373073b;
            RoundCornerRelativeLayout roundCornerRelativeLayout = view instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) view : null;
            if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.setRadius(fFloatValue);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TRTCVideoRatioLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f64578m = new e(context2);
        this.f64580o = new HashMap();
        c cVar = new c(this);
        this.f64581p = cVar;
        ui0.c cVar2 = new ui0.c();
        this.f64582q = cVar2;
        setAdapter(cVar);
        setLayoutManager(cVar2);
        post(new d(this));
    }
}
