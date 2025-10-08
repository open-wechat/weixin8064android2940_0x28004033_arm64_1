package q92;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import java.util.ArrayList;
import java.util.Collections;
import md2.k4;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f333900d;

    /* renamed from: e */
    public final /* synthetic */ ka2.w f333901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(l0 l0Var, ka2.w wVar) {
        super(0);
        this.f333900d = l0Var;
        this.f333901e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        ka2.w wVar = this.f333901e;
        ViewGroup root = wVar.f3734d;
        l0 l0Var = this.f333900d;
        l0Var.getClass();
        kotlin.jvm.internal.o.g(root, "root");
        View viewInflate = ((ViewStub) root.findViewById(R.id.qrs)).inflate();
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        l0Var.f333931d = viewInflate;
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = (LiveVoiceRoomLayoutView) viewInflate.findViewById(R.id.qrr);
        if (liveVoiceRoomLayoutView != null) {
            l0Var.f333930c = liveVoiceRoomLayoutView;
            f fVarA = l0Var.A();
            fVarA.getClass();
            liveVoiceRoomLayoutView.getSingContentLayout().addView((b92.k0) ((oh5.n) fVarA.f333906c).getValue(), new ViewGroup.LayoutParams(-1, -1));
            liveVoiceRoomLayoutView.getSongListLayout().addView(((v72.k0) ((oh5.n) fVarA.f333907d).getValue()).f379797a, new ViewGroup.LayoutParams(-2, -2));
            fVarA.l(1);
            liveVoiceRoomLayoutView.setOnSongListClickListener(new c0(l0Var, wVar));
        }
        View view = l0Var.f333931d;
        if (view != null && (viewFindViewById3 = view.findViewById(R.id.r1m)) != null) {
            l0Var.f333947t = viewFindViewById3;
            viewFindViewById3.setBackgroundDrawable(null);
            View viewFindViewById4 = viewFindViewById3.findViewById(R.id.d0v);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = l0Var.f333931d;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.r1n)) != null) {
            l0Var.f333946s = viewFindViewById2;
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = l0Var.f333930c;
            if (liveVoiceRoomLayoutView2 != null) {
                liveVoiceRoomLayoutView2.setSingleBattleBarViewLayout(viewFindViewById2);
            }
        }
        View view3 = l0Var.f333931d;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.r1o)) != null) {
            l0Var.f333948u = viewFindViewById;
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView3 = l0Var.f333930c;
            if (liveVoiceRoomLayoutView3 != null) {
                liveVoiceRoomLayoutView3.setTeamBattleBarViewLayout(viewFindViewById);
            }
        }
        if (!k4.f304092a.A1()) {
            l0Var.B();
        }
        l0Var.z(8);
        return oh5.f0.f319900a;
    }
}
