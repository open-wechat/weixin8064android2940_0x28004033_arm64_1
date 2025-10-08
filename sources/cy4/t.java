package cy4;

import android.view.MotionEvent;
import com.tencent.mm.ui.chatting.half.NotificationHalfScreenChattingUIC;
import com.tencent.mm.ui.pc;

/* loaded from: classes7.dex */
public final class t implements pc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f206898a;

    public t(y yVar) {
        this.f206898a = yVar;
    }

    @Override // com.tencent.mm.ui.pc
    public void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            y yVar = this.f206898a;
            yVar.getClass();
            if (!(yVar instanceof NotificationHalfScreenChattingUIC)) {
                yVar.c4(motionEvent);
                return;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.offsetLocation(0.0f, yVar.M3() - ((Number) ((oh5.n) yVar.f189626r).getValue()).intValue());
            yVar.c4(motionEventObtain);
        }
    }

    @Override // com.tencent.mm.ui.pc
    public String key() {
        return String.valueOf(this.f206898a.hashCode());
    }
}
