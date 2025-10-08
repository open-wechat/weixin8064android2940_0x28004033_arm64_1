package t42;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.SimpleTouchableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.di;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.wj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.mv0;
import wq4.q04;
import xm2.o9;

/* loaded from: classes2.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f360928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mv0 f360930f;

    public g0(f1 f1Var, c75.s0 s0Var, mv0 mv0Var) {
        this.f360928d = f1Var;
        this.f360929e = s0Var;
        this.f360930f = mv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        d05.z zVar;
        mv0 mv0Var;
        kotlinx.coroutines.x0 x0VarA;
        Long l16;
        FinderThumbPlayerProxy finderThumbPlayerProxy;
        f1 f1Var = this.f360928d;
        f1Var.getClass();
        c75.s0 s0Var = this.f360929e;
        if (!(s0Var.f20431e.getResources().getConfiguration().orientation == 1) || f1Var.H == null || f1Var.I == null) {
            return;
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = f1Var.f360900w;
        if (finderThumbPlayerProxy2 != null) {
            finderThumbPlayerProxy2.c();
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy3 = f1Var.f360900w;
        if (finderThumbPlayerProxy3 != null) {
            finderThumbPlayerProxy3.b();
        }
        f1Var.f360900w = null;
        FrameLayout frameLayout = f1Var.H;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FinderObject finderObjectCreate = FinderObject.create();
        mv0 mv0Var2 = this.f360930f;
        com.tencent.mm.protobuf.g byteString = mv0Var2.getByteString(10);
        if (byteString != null) {
            finderObjectCreate.parseFrom(byteString.g());
        }
        com.tencent.mm.plugin.finder.storage.j jVar = FeedData.Companion;
        o30 o30Var = FinderItem.Companion;
        kotlin.jvm.internal.o.d(finderObjectCreate);
        FeedData feedDataB = jVar.b(o30Var.a(finderObjectCreate, 0));
        LinkedList<q04> mediaList = feedDataB.getMediaList();
        boolean zIsEmpty = mediaList.isEmpty();
        String str = f1Var.f360899v;
        if (zIsEmpty) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "initVideoView but mediaList is empty!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "showCard", null);
        f1Var.D = true;
        f1Var.f360896q1 = mediaList.get(0).getLong(24);
        sf2.b bVarL = f1Var.L(s0Var, finderObjectCreate.getId());
        ej2.h hVar = ej2.h.f221756a;
        long id6 = feedDataB.getId();
        q04 q04Var = mediaList.get(0);
        kotlin.jvm.internal.o.f(q04Var, "get(...)");
        oe2.p4 p4VarC = hVar.c(id6, q04Var, false);
        boolean z16 = feedDataB.getId() == 0 && com.tencent.mm.vfs.w6.k(p4VarC.getUrl());
        if (bVarL != null) {
            bVarL.f355265c = false;
        }
        View viewN = s0Var.n(R.id.jdk);
        View viewN2 = s0Var.n(R.id.g1y);
        View viewN3 = s0Var.n(R.id.edq);
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = (FinderFeedNewSeekBarLayout) s0Var.n(R.id.f41407qk3);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        FinderSpeedControlUIC finderSpeedControlUIC = (FinderSpeedControlUIC) zVar2.a(appCompatActivity).e(FinderSpeedControlUIC.class);
        if (finderSpeedControlUIC != null) {
            finderSpeedControlUIC.E3(s0Var);
        }
        FinderFullSeekBarLayout fullSeekBarLayout = finderFeedNewSeekBarLayout != null ? finderFeedNewSeekBarLayout.getFullSeekBarLayout() : null;
        if (fullSeekBarLayout != null) {
            fullSeekBarLayout.setRequestNotSeek(true);
        }
        if (viewN != null) {
            f1Var.J(viewN, 4);
        }
        if (viewN2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "hideOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "hideOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewN3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "hideOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "hideOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderVideoLayout finderVideoLayout = f1Var.X;
        if (finderVideoLayout != null) {
            finderVideoLayout.setRequestNotPlay(true);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "requestNotPlay set true", null);
        FinderVideoLayout finderVideoLayout2 = f1Var.X;
        o9 videoView = finderVideoLayout2 != null ? finderVideoLayout2.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy4 = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        if (finderThumbPlayerProxy4 != null) {
            finderThumbPlayerProxy4.pause();
            finderThumbPlayerProxy4.setVideoViewFocused(false);
        }
        View view = s0Var.itemView;
        SimpleTouchableLayout simpleTouchableLayout = view instanceof SimpleTouchableLayout ? (SimpleTouchableLayout) view : null;
        if (simpleTouchableLayout != null) {
            simpleTouchableLayout.a(true, str);
        }
        d05.u uVar = d05.u.f207372a;
        di diVar = (di) uVar.b(context).e(di.class);
        if (diVar != null) {
            diVar.f126125y = true;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.setRequestedOrientation(1);
        }
        ViewGroup viewGroup = f1Var.F;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        oh5.g gVar = f1Var.f360903y;
        if (layoutParams2 != null) {
            int[] iArr = new int[2];
            s0Var.n(R.id.f41052ee2).getLocationInWindow(iArr);
            layoutParams2.bottomMargin = ((Number) ((oh5.n) gVar).getValue()).intValue() - iArr[1];
            ViewGroup viewGroup2 = f1Var.F;
            if (viewGroup2 != null) {
                viewGroup2.setLayoutParams(layoutParams2);
            }
            ViewGroup viewGroup3 = f1Var.F;
            if (viewGroup3 != null) {
                viewGroup3.requestLayout();
            }
        }
        ViewGroup viewGroup4 = f1Var.I;
        if (viewGroup4 != null) {
            wj.e(viewGroup4, nk.h(context) / 2);
        }
        FrameLayout frameLayout2 = f1Var.H;
        if (frameLayout2 != null) {
            float f16 = ((int) mediaList.get(0).getFloat(5)) / ((int) mediaList.get(0).getFloat(4));
            if (f16 > 1.0f) {
                FinderThumbPlayerProxy finderThumbPlayerProxy5 = f1Var.f360900w;
                if (finderThumbPlayerProxy5 != null) {
                    finderThumbPlayerProxy5.setScaleType(com.tencent.mm.pluginsdk.ui.k1.COVER);
                }
            } else {
                FinderThumbPlayerProxy finderThumbPlayerProxy6 = f1Var.f360900w;
                if (finderThumbPlayerProxy6 != null) {
                    finderThumbPlayerProxy6.setScaleType(com.tencent.mm.pluginsdk.ui.k1.CONTAIN);
                }
            }
            float dimension = context.getResources().getDimension(R.dimen.f36438ay);
            int height = s0Var.n(R.id.f41053ee3).getHeight();
            zVar = zVar2;
            float fMin = Math.min(((Number) ((oh5.n) f1Var.f360901x).getValue()).intValue() - context.getResources().getDimension(R.dimen.f36526d7), context.getResources().getDimension(R.dimen.amc));
            float fIntValue = ((((Number) ((oh5.n) gVar).getValue()).intValue() - dimension) - height) - context.getResources().getDimension(R.dimen.am9);
            float f17 = fMin * f16;
            if (f17 > fIntValue) {
                fMin = fIntValue / f16;
            } else {
                fIntValue = f17;
            }
            ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = (int) fMin;
                ((ViewGroup.MarginLayoutParams) layoutParams4).height = (int) fIntValue;
            }
            frameLayout2.requestLayout();
        } else {
            zVar = zVar2;
        }
        ViewGroup viewGroup5 = f1Var.F;
        if (viewGroup5 != null) {
            viewGroup5.post(new r0(f1Var, viewGroup5, s0Var));
        }
        f1Var.f360895p1 = System.currentTimeMillis();
        ViewGroup viewGroup6 = f1Var.I;
        if (viewGroup6 != null) {
            viewGroup6.setOnClickListener(new s0(f1Var, viewGroup6, s0Var));
        }
        x0 x0Var = new x0(f1Var, bVarL);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        FinderThumbPlayerProxy finderThumbPlayerProxy7 = new FinderThumbPlayerProxy(context2);
        ((FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class)).C3(finderThumbPlayerProxy7);
        f1Var.f360900w = finderThumbPlayerProxy7;
        finderThumbPlayerProxy7.setContextTag(context.hashCode());
        FinderThumbPlayerProxy finderThumbPlayerProxy8 = f1Var.f360900w;
        if (finderThumbPlayerProxy8 != null) {
            finderThumbPlayerProxy8.setId(R.id.svm);
        }
        FrameLayout frameLayout3 = f1Var.H;
        if (frameLayout3 != null) {
            frameLayout3.addView(f1Var.f360900w, new ViewGroup.LayoutParams(-1, -2));
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy9 = f1Var.f360900w;
        if (finderThumbPlayerProxy9 != null) {
            finderThumbPlayerProxy9.v(p4VarC, z16, feedDataB);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy10 = f1Var.f360900w;
        if (finderThumbPlayerProxy10 != null) {
            finderThumbPlayerProxy10.setIsShouldPlayResume(true);
        }
        pp2.d6 d6Var = (pp2.d6) bv4.n0.c(pp2.d6.class);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) zVar.a(appCompatActivity).a(jz.class) : null;
        ((com.tencent.mm.plugin.finder.service.m2) d6Var).da(finderObjectCreate, jzVar != null ? jzVar.J3().getInteger(5) : 0, 0);
        FinderThumbPlayerProxy finderThumbPlayerProxy11 = f1Var.f360900w;
        if (finderThumbPlayerProxy11 != null) {
            finderThumbPlayerProxy11.setLifecycle(x0Var);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy12 = f1Var.f360900w;
        if (finderThumbPlayerProxy12 != null) {
            finderThumbPlayerProxy12.setLoop(true);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy13 = f1Var.f360900w;
        if (finderThumbPlayerProxy13 != null) {
            finderThumbPlayerProxy13.setVideoViewFocused(true);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy14 = f1Var.f360900w;
        if (finderThumbPlayerProxy14 != null) {
            pp2.k4.o(finderThumbPlayerProxy14, null, 1, null);
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy15 = f1Var.f360900w;
        if (finderThumbPlayerProxy15 != null) {
            finderThumbPlayerProxy15.setOnPlayerStopListener(new t0(f1Var, bVarL));
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy16 = f1Var.f360900w;
        if (finderThumbPlayerProxy16 != null) {
            mv0Var = mv0Var2;
            finderThumbPlayerProxy16.setIMMVideoViewCallback(new w0(f1Var, s0Var, mv0Var));
        } else {
            mv0Var = mv0Var2;
        }
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((q32.a) ((oh5.n) a20.W4).getValue()).p()).booleanValue() && (finderThumbPlayerProxy = f1Var.f360900w) != null) {
            finderThumbPlayerProxy.setLoop(false);
        }
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.S4).getValue()).p()).intValue();
        if (iIntValue == -1) {
            iIntValue = mv0Var.getInteger(0);
        }
        long jLongValue = iIntValue * 1000;
        if (bVarL != null && (l16 = bVarL.f355267e) != null) {
            jLongValue = l16.longValue();
        }
        if (jLongValue > 0) {
            TextView textView = f1Var.f360892J;
            if (textView != null) {
                textView.setTextColor(context.getColor(R.color.BW_100_Alpha_0_5));
            }
            TextView textView2 = f1Var.f360892J;
            if (textView2 != null && (x0VarA = us4.m.a(textView2)) != null) {
                TextView textView3 = f1Var.f360892J;
                if (textView3 != null) {
                    textView3.setOnClickListener(i0.f360976d);
                }
                kotlinx.coroutines.flow.l.o(new kotlinx.coroutines.flow.h0(new kotlinx.coroutines.flow.z1(kotlinx.coroutines.flow.l.m(new kotlinx.coroutines.flow.l2(new j0(jLongValue, null)), kotlinx.coroutines.p1.f293214a), new k0(f1Var, s0Var, bVarL, null)), new m0(bVarL, f1Var, s0Var, mv0Var, null)), x0VarA);
            }
        } else {
            TextView textView4 = f1Var.f360892J;
            if (textView4 != null) {
                textView4.setOnClickListener(new n0(f1Var, s0Var, mv0Var));
            }
            TextView textView5 = f1Var.f360892J;
            if (textView5 != null) {
                textView5.setText(context.getString(R.string.ndl));
            }
            TextView textView6 = f1Var.f360892J;
            if (textView6 != null) {
                textView6.setTextColor(context.getColor(R.color.BW_100_Alpha_0_8));
            }
        }
        TextView textView7 = f1Var.f360892J;
        if (textView7 != null) {
            j42.o0.e(textView7, "close_ad", 8, 0, false, false, null, new o0(f1Var, s0Var), 60, null);
        }
        String string = mv0Var.getString(13);
        if (string == null || string.length() == 0) {
            TextView textView8 = f1Var.N;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        } else {
            TextView textView9 = f1Var.N;
            if (textView9 != null) {
                textView9.setVisibility(0);
            }
            TextView textView10 = f1Var.N;
            if (textView10 != null) {
                textView10.setText(mv0Var.getString(13));
            }
        }
        View view2 = f1Var.f360894p0;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "showCard", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderCrossPlatformCardStyle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "showCard", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderCrossPlatformCardStyle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
