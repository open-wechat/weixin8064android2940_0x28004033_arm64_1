package w34;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class w implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388863d;

    public w(TalkRoomUI talkRoomUI) {
        this.f388863d = talkRoomUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        TalkRoomUI talkRoomUI = this.f388863d;
        if (action == 0) {
            talkRoomUI.f162555J = TalkRoomUI.F6(talkRoomUI, motionEvent);
            if (talkRoomUI.f162555J) {
                talkRoomUI.f162559i.setImageResource(R.drawable.bnv);
                z5.c(a3.f181960a, R.string.f49082jq2, new u(this));
                talkRoomUI.f162570w = 1;
                talkRoomUI.H6();
                m2.j("MicroMsg.TalkRoomUI", "micBtn pressed down", null);
                boolean z16 = x8.f182599a;
                talkRoomUI.L = SystemClock.elapsedRealtime();
                u34.l.ga().t();
                talkRoomUI.I6();
            }
        } else if ((action == 1 || (action == 2 ? talkRoomUI.f162555J && !TalkRoomUI.F6(talkRoomUI, motionEvent) : action == 3)) && talkRoomUI.f162555J) {
            talkRoomUI.f162555J = false;
            if (talkRoomUI.f162570w == 5) {
                m2.j("MicroMsg.TalkRoomUI", "cancel during seize-success prepare time", null);
                talkRoomUI.M.d();
                talkRoomUI.f162572y.d();
            }
            talkRoomUI.f162559i.setImageResource(R.drawable.bnu);
            talkRoomUI.f162570w = 0;
            talkRoomUI.H6();
            talkRoomUI.B.d();
            u34.l.ga().o();
            z5.c(a3.f181960a, R.string.jq5, new v(this));
            talkRoomUI.I6();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
