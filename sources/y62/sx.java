package y62;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.view.MMPAGView;
import java.util.List;

/* loaded from: classes3.dex */
public final class sx extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431738m;

    /* renamed from: n, reason: collision with root package name */
    public List f431739n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f431740o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431738m = "ShopVIPController";
        this.f431739n = ph5.p0.f327427d;
        this.f431740o = x52.nl.f420402a.a(s65.x5.F1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(y62.sx r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.sx.N3(y62.sx, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(y62.sx r11, int r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.sx.O3(y62.sx, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void P3(sx sxVar) {
        ViewGroup targetLayout;
        ImageView imageView;
        MMPAGView mMPAGViewQ3 = sxVar.Q3();
        Bitmap bitmap = mMPAGViewQ3 != null ? mMPAGViewQ3.getBitmap() : null;
        ImageView imageView2 = (ImageView) sxVar.findViewById(R.id.odl);
        if (imageView2 != null) {
            imageView2.setImageBitmap(bitmap);
        }
        FrameBubbleContentLayout frameBubbleContentLayoutR3 = sxVar.R3();
        if (frameBubbleContentLayoutR3 == null || (targetLayout = frameBubbleContentLayoutR3.getTargetLayout()) == null || (imageView = (ImageView) targetLayout.findViewById(R.id.odl)) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public final MMPAGView Q3() {
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.f39789vc);
        if (mMPAGView == null) {
            return null;
        }
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.E1));
        return mMPAGView;
    }

    public final FrameBubbleContentLayout R3() {
        ViewGroup viewGroup = (ViewGroup) F3(R.id.g2w);
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        if (parent instanceof FrameBubbleContentLayout) {
            return (FrameBubbleContentLayout) parent;
        }
        return null;
    }

    public final View findViewById(int i16) {
        View viewR3 = R3();
        if (viewR3 == null) {
            viewR3 = (ViewGroup) F3(R.id.g2w);
        }
        if (viewR3 != null) {
            return viewR3.findViewById(i16);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        FrameBubbleContentLayout frameBubbleContentLayoutR3 = R3();
        if (frameBubbleContentLayoutR3 != null) {
            frameBubbleContentLayoutR3.setSceneStateListener(new mx(this));
        }
        FrameBubbleContentLayout frameBubbleContentLayoutR32 = R3();
        if (frameBubbleContentLayoutR32 != null) {
            frameBubbleContentLayoutR32.b();
        }
        if ((pluginLayout instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) pluginLayout : null) != null) {
            ah0.v.x(((zd2.c6) business(zd2.c6.class)).f443649l1, (androidx.lifecycle.y) pluginLayout, new qx(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f431738m, pluginLayout + " is not owner", null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f431739n = ph5.p0.f327427d;
        MMPAGView mMPAGViewQ3 = Q3();
        if (mMPAGViewQ3 != null) {
            mMPAGViewQ3.n();
        }
    }
}
