package com.tencent.mm.plugin.sns.ui.fake;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.e7;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0013\u0010\u0015J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/fake/SnsFakeVideoCompositionView;", "Lcom/tencent/mm/videocomposition/play/VideoCompositionPlayView;", "Ltw4/e7;", "", "isIntercepted", "Loh5/f0;", "setInterceptDetach", "r", "Z", "isInterceptedDetach", "()Z", "setInterceptedDetach", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SnsFakeVideoCompositionView extends VideoCompositionPlayView implements e7 {

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public boolean isInterceptedDetach;

    /* renamed from: s, reason: collision with root package name */
    public Object f158547s;

    /* renamed from: t, reason: collision with root package name */
    public Object f158548t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsFakeVideoCompositionView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    @Override // android.view.View
    public void destroyDrawingCache() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SnsMethodCalculate.markStartTimeMs("destroyDrawingCache", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
        super.destroyDrawingCache();
        if (this.isInterceptedDetach) {
            q();
        }
        SnsMethodCalculate.markEndTimeMs("destroyDrawingCache", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
        if (this.isInterceptedDetach) {
            p();
        }
        super.onAttachedToWindow();
        if (this.isInterceptedDetach) {
            q();
        }
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
    }

    @Override // android.view.View
    public void onDetachedFromWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
        if (this.isInterceptedDetach) {
            p();
        } else {
            try {
                super.onDetachedFromWindow();
            } catch (Exception e16) {
                m2.n("MicroMsg.SnsFakeVideoCompositionView", e16, "unkown error", new Object[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
    }

    public final void p() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SnsMethodCalculate.markStartTimeMs("hookInnerDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
        try {
            m2.j("MicroMsg.SnsFakeVideoCompositionView", "hookInnerDetach", null);
            Field declaredField = TextureView.class.getDeclaredField("mLayer");
            declaredField.setAccessible(true);
            this.f158547s = declaredField.get(this);
            declaredField.set(this, null);
            Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
            declaredField2.setAccessible(true);
            this.f158548t = declaredField2.get(this);
            declaredField2.set(this, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsFakeVideoCompositionView", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("hookInnerDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
    }

    public final void q() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SnsMethodCalculate.markStartTimeMs("unHookInnerDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
        try {
            m2.j("MicroMsg.SnsFakeVideoCompositionView", "unHookInnerDetach", null);
            if (this.f158547s != null) {
                Field declaredField = TextureView.class.getDeclaredField("mLayer");
                declaredField.setAccessible(true);
                declaredField.set(this, this.f158547s);
                this.f158547s = null;
            }
            if (this.f158548t != null) {
                Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
                declaredField2.setAccessible(true);
                declaredField2.set(this, this.f158548t);
                this.f158548t = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsFakeVideoCompositionView", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("unHookInnerDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
    }

    @Override // tw4.e7
    public void setInterceptDetach(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setInterceptDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
        this.isInterceptedDetach = z16;
        SnsMethodCalculate.markEndTimeMs("setInterceptDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
    }

    public final void setInterceptedDetach(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setInterceptedDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
        this.isInterceptedDetach = z16;
        SnsMethodCalculate.markEndTimeMs("setInterceptedDetach", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoCompositionView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsFakeVideoCompositionView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
