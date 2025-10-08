package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.plugin.finder.live.widget.kk;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.RenderSurface;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B#\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u00a2\u0006\u0004\b\u0017\u0010\u001aJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016R6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveAnchorDataPanelView;", "Lcom/tencent/mm/ui/widget/RoundCornerRelativeLayout;", "Lcom/tencent/mm/plugin/finder/live/widget/kk;", "", TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE, "Loh5/f0;", "setFlutterTextureViewOpaque", "Landroid/graphics/Bitmap;", "getBitmap", "getSnapshot", "Lkotlin/Function2;", "", "g", "Ldi5/p;", "getOnExpandListener", "()Ldi5/p;", "setOnExpandListener", "(Ldi5/p;)V", "onExpandListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveAnchorDataPanelView extends RoundCornerRelativeLayout implements kk {

    /* renamed from: f, reason: collision with root package name */
    public View f109404f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public di5.p onExpandListener;

    /* renamed from: h, reason: collision with root package name */
    public RenderSurface f109406h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAnchorDataPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void d(kotlin.jvm.internal.c0 c0Var, Continuation continuation, boolean z16) {
        if (!c0Var.f292771d) {
            c0Var.f292771d = true;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAnchorDataPanelView", "doResume result:" + z16 + ",but hasResume!", null);
        }
    }

    public final TextureView e(View view) {
        if (view instanceof TextureView) {
            return (TextureView) view;
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return null;
        }
        View childAt = viewGroup.getChildAt(0);
        kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
        return e(childAt);
    }

    public final void f(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorDataPanelView", "release: source=" + source + ", liteAppView=" + this.f109404f, null);
        setTag(null);
        View view = this.f109404f;
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            if (view instanceof WxaLiteAppBaseView) {
                ((WxaLiteAppBaseView) view).g();
            }
        }
        this.f109404f = null;
    }

    public final Object g(String str, String str2, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAnchorDataPanelView", "updateLiteApp: fail,appId=" + str + '!', null);
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(new Integer(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND)));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorDataPanelView", "updateLiteApp: appId=" + str + ", query=" + str2, null);
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).we(str)) {
                Result.Companion companion2 = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(new Integer(((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb(str, "dataPanelStore/updateDataPanelStr", str2))));
            } else {
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hb(str, 10, false, 10L, new n1(nVar, str, str2));
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final Bitmap getBitmap() {
        FlutterRenderer attachedRenderer;
        Bitmap bitmap;
        if (this.f109406h == null) {
            View view = this.f109404f;
            WxaLiteAppBaseView wxaLiteAppBaseView = view instanceof WxaLiteAppBaseView ? (WxaLiteAppBaseView) view : null;
            if (wxaLiteAppBaseView != null) {
                MapExpandKt.visitChild(wxaLiteAppBaseView, new l1(this));
            }
        }
        RenderSurface renderSurface = this.f109406h;
        if (renderSurface == null || (attachedRenderer = renderSurface.getAttachedRenderer()) == null || (bitmap = attachedRenderer.getBitmap()) == null) {
            return null;
        }
        return com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, is4.a.h(getContext(), R.dimen.f36490c9));
    }

    public final di5.p getOnExpandListener() {
        return this.onExpandListener;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.kk
    public Bitmap getSnapshot() {
        return getBitmap();
    }

    public final void setFlutterTextureViewOpaque(boolean z16) {
        TextureView textureViewE;
        View view = this.f109404f;
        if (view == null || (textureViewE = e(view)) == null) {
            return;
        }
        textureViewE.setOpaque(z16);
    }

    public final void setOnExpandListener(di5.p pVar) {
        this.onExpandListener = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAnchorDataPanelView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
