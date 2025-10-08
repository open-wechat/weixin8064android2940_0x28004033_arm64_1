package rq0;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ia extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FrameLayout f348038d;

    /* renamed from: e */
    public final /* synthetic */ la f348039e;

    /* renamed from: f */
    public final /* synthetic */ Continuation f348040f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(FrameLayout frameLayout, la laVar, Continuation continuation) {
        super(0);
        this.f348038d = frameLayout;
        this.f348039e = laVar;
        this.f348040f = continuation;
    }

    @Override // di5.a
    public Object invoke() {
        la laVar = this.f348039e;
        View view = laVar.C;
        FrameLayout frameLayout = this.f348038d;
        int childCount = frameLayout.getChildCount();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, js4.m.a(laVar.getContext()).getDimensionPixelSize(R.dimen.cc));
        layoutParams.gravity = 80;
        frameLayout.addView(view, childCount, layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb(255, 17, 17, 17), Color.argb(ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR, 17, 17, 17), Color.argb(mc.CTRL_INDEX, 17, 17, 17), Color.argb(242, 17, 17, 17), Color.argb(233, 17, 17, 17), Color.argb(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, 17, 17, 17), Color.argb(207, 17, 17, 17), Color.argb(191, 17, 17, 17), Color.argb(e41.t.CTRL_INDEX, 17, 17, 17), Color.argb(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, 17, 17, 17), Color.argb(131, 17, 17, 17), Color.argb(108, 17, 17, 17), Color.argb(83, 17, 17, 17), Color.argb(56, 17, 17, 17), Color.argb(29, 17, 17, 17), Color.argb(0, 17, 17, 17)});
        View view2 = laVar.C;
        view2.setBackground(gradientDrawable);
        View view3 = laVar.C;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC", "appearView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC", "appearView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setTranslationY(laVar.D);
        view2.animate().translationY(0.0f).alpha(1.0f).setDuration(200L).withEndAction(new q9(laVar)).start();
        laVar.W3().M4(false);
        laVar.W3().N4(false);
        laVar.B = laVar.M3().G;
        laVar.M3().V3(new ao0.d0(false));
        Result.Companion companion = Result.INSTANCE;
        this.f348040f.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        return oh5.f0.f319900a;
    }
}
