package v92;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LiveVoiceRoomLayoutView f380346d;

    /* renamed from: e */
    public final /* synthetic */ e f380347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, e eVar) {
        super(0);
        this.f380346d = liveVoiceRoomLayoutView;
        this.f380347e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        int i16;
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f380346d;
        r92.d f105819w = liveVoiceRoomLayoutView.getF105819w();
        f0 f0Var2 = f0.f319900a;
        e eVar = this.f380347e;
        Object[] objArr = null;
        if (f105819w != null) {
            LinkedList linkedList = ((r92.e) f105819w).f343557f;
            int size = linkedList.size();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            eVar.getClass();
            String str = "checkAddContentView diff tag, removeAll, tag: " + liveVoiceRoomLayoutView.getTag() + " childCount: " + liveVoiceRoomLayoutView.getChildCount();
            String str2 = eVar.f343551a;
            m2.j(str2, str, null);
            if (o.b(liveVoiceRoomLayoutView.getTag(), str2) && o.b(liveVoiceRoomLayoutView.getSingContentLayout().getParent(), liveVoiceRoomLayoutView)) {
                i16 = 0;
            } else {
                liveVoiceRoomLayoutView.removeAllViews();
                FrameLayout singContentLayout = liveVoiceRoomLayoutView.getSingContentLayout();
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, is4.a.b(liveVoiceRoomLayoutView.getContext(), CdnLogic.kAppTypeTingImage));
                layoutParams.f6568h = 0;
                layoutParams.f6560d = 0;
                layoutParams.setMargins(0, is4.a.b(liveVoiceRoomLayoutView.getContext(), TPPixelFormat.TP_PIX_FMT_MEDIACODEC), 0, 0);
                liveVoiceRoomLayoutView.addView(singContentLayout, layoutParams);
                RelativeLayout contentScrollWrapperLayout = liveVoiceRoomLayoutView.getContentScrollWrapperLayout();
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams2.f6570i = liveVoiceRoomLayoutView.getSingContentLayout().getId();
                layoutParams2.f6560d = 0;
                layoutParams2.f6566g = 0;
                layoutParams2.setMargins(0, 0, 0, 0);
                liveVoiceRoomLayoutView.addView(contentScrollWrapperLayout, layoutParams2);
                int id6 = liveVoiceRoomLayoutView.getContentScrollWrapperLayout().getId();
                int iB = is4.a.b(liveVoiceRoomLayoutView.getContext(), 16);
                View bottomLinkSpace = liveVoiceRoomLayoutView.getBottomLinkSpace();
                ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, is4.a.b(liveVoiceRoomLayoutView.getContext(), 1));
                layoutParams3.f6570i = id6;
                i16 = 0;
                layoutParams3.f6560d = 0;
                layoutParams3.setMargins(0, iB, 0, 0);
                liveVoiceRoomLayoutView.addView(bottomLinkSpace, layoutParams3);
            }
            for (int i17 = i16; i17 < size; i17++) {
                Object obj = linkedList.get(i17);
                o.f(obj, "get(...)");
                l92.a aVar = (l92.a) obj;
                arrayList.add(f105819w.a(i17));
                arrayList2.add(aVar.f296807b);
                m2.j(str2, "addView index:" + i17 + " layoutInfo:" + aVar, null);
            }
            liveVoiceRoomLayoutView.getContentLayout().removeAllViews();
            if (arrayList.size() <= 0 || arrayList.size() != arrayList2.size()) {
                objArr = null;
                m2.j(str2, "viewList size:" + arrayList.size() + ", layoutInfoList size:" + arrayList2.size(), null);
            } else {
                eVar.c(arrayList);
                eVar.b(arrayList, f105819w, liveVoiceRoomLayoutView);
                objArr = null;
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(eVar.f343551a, "notifyUpdate layoutAdapter = null", objArr);
        }
        return f0Var2;
    }
}
