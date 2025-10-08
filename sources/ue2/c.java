package ue2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.MegaVideoPopupActionStruct;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import dz0.w6;
import fk2.f3;
import fk2.g5;
import j42.z;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.d0;
import pp2.f5;
import wq4.f94;

/* loaded from: classes13.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f372592d;

    public c(d dVar) {
        this.f372592d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte[] byteArray;
        FinderThumbPlayerProxy videoView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/floatball/FinderMegaVideoMiniViewHelper$generateWindowClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_OPEN_FROM_VIDEO_FLOAT_BALL", true);
        d dVar = this.f372592d;
        intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", (dVar.m2().isVideoEnd || (videoView = dVar.m2().getVideoView()) == null) ? 0L : videoView.getCurrentPlayMs());
        FinderThumbPlayerProxy videoView2 = dVar.m2().getVideoView();
        intent.putExtra("KEY_VIDEO_PLAY_SPEED_RATIO", videoView2 != null ? videoView2.getPlaySpeedRatio() : 1.0f);
        BallInfo ballInfo = dVar.f87720d;
        synchronized (ballInfo) {
            byteArray = ballInfo.i("KEY_VIDEO_FLOAT_BALL_INFO") ? ballInfo.G.getByteArray("KEY_VIDEO_FLOAT_BALL_INFO") : null;
        }
        f94 f94Var = new f94();
        try {
            f94Var.parseFrom(byteArray);
        } catch (Throwable th6) {
            m2.e("FinderMegaVideoMiniViewHelper", "handleBallInfoClicked", th6);
        }
        LinkedList<FinderObject> list = f94Var.getList(6);
        o.f(list, "getCacheNewVideoList(...)");
        ArrayList arrayList2 = new ArrayList(d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            o.d(finderObject);
            BaseFinderFeed baseFinderFeedP = t.f214868a.p(o30Var.a(finderObject, 1));
            baseFinderFeedP.g1(true);
            arrayList2.add(baseFinderFeedP);
        }
        z.b(intent, f94Var.getInteger(2), arrayList2, f94Var.getByteString(4), null);
        intent.putExtra("KEY_ROUTER_UI", f94Var.getInteger(5));
        intent.putExtra("KEY_VIDEO_FLOAT_BALL_INFO", f94Var.toByteArray());
        intent.putExtra("KEY_FLOAT_BALL_TASK_ORDER", dVar.f87720d.f("KEY_FLOAT_BALL_TASK_ORDER", 0));
        intent.putExtra("KEY_FLOAT_BALL_MINI_SESSION_ID", dVar.f87720d.g("KEY_FLOAT_BALL_MINI_SESSION_ID", ""));
        intent.addFlags(536870912);
        String strRb = ((w6) ((f5) n0.c(f5.class))).Rb(8, 6, 45, intent);
        m mVarC = n0.c(j0.class);
        o.f(mVarC, "getService(...)");
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        j0.Xe((j0) mVarC, context, intent, true, false, 8, null);
        String strG = dVar.f87720d.g("KEY_FLOAT_BALL_MINI_SESSION_ID", "");
        g5 g5Var = g5.f230342a;
        o.d(strG);
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) ph5.n0.X(arrayList2);
        String strT = v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L);
        MegaVideoPopupActionStruct megaVideoPopupActionStruct = new MegaVideoPopupActionStruct();
        megaVideoPopupActionStruct.f56261d = 1;
        megaVideoPopupActionStruct.f56262e = 1L;
        megaVideoPopupActionStruct.f56263f = megaVideoPopupActionStruct.b("MiniSessionId", strG, true);
        megaVideoPopupActionStruct.f56264g = 0;
        megaVideoPopupActionStruct.f56265h = megaVideoPopupActionStruct.b("LongVideoId", strT, true);
        megaVideoPopupActionStruct.f56266i = megaVideoPopupActionStruct.b("sessionid", "", true);
        megaVideoPopupActionStruct.f56267j = megaVideoPopupActionStruct.b("contextid", strRb, true);
        megaVideoPopupActionStruct.f56268k = megaVideoPopupActionStruct.b("ClickTabContextId", "", true);
        megaVideoPopupActionStruct.f56269l = 1L;
        megaVideoPopupActionStruct.k();
        ((f3) n0.c(f3.class)).Dg(megaVideoPopupActionStruct);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/floatball/FinderMegaVideoMiniViewHelper$generateWindowClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
