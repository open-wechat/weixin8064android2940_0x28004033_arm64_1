package lu2;

import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.autogen.events.ChatRoomAtFunctionEvent;
import com.tencent.mm.plugin.game.chatroom.view.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.neattextview.textview.view.NeatTextView;
import dl.b2;

/* loaded from: classes9.dex */
public class t extends com.tencent.mm.pluginsdk.ui.span.w {

    /* renamed from: m */
    public final /* synthetic */ v f300696m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, NeatTextView neatTextView, View.OnTouchListener onTouchListener) {
        super(neatTextView, onTouchListener);
        this.f300696m = vVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.w, com.tencent.neattextview.textview.view.i, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        m2.j("GameChatRoom.GameChatItemTplVH", w71.m.NAME, null);
        qb5.c cVar = this.f201834g;
        if (cVar != null) {
            CharacterStyle characterStyle = cVar.f335420g;
            if (characterStyle instanceof n1) {
                n1 n1Var = (n1) characterStyle;
                Object obj = n1Var.f130834e;
                if (obj instanceof b1) {
                    b1 b1Var = (b1) obj;
                    if (!x8.K0(b1Var.f300616d) && b1Var.f300617e) {
                        String str = ((b1) n1Var.f130834e).f300616d;
                        v vVar = this.f300696m;
                        vVar.getClass();
                        du2.h hVarFa = ((bu2.d) ((du2.g) bv4.n0.c(du2.g.class))).fa(str);
                        if (hVarFa != null && !vVar.r() && !bu2.y.e(vVar.S).f18037b) {
                            ChatRoomAtFunctionEvent chatRoomAtFunctionEvent = new ChatRoomAtFunctionEvent();
                            hu2.e eVar = (hu2.e) hVarFa;
                            String str2 = eVar.field_userName;
                            b2 b2Var = chatRoomAtFunctionEvent.f51383g;
                            b2Var.f212361a = str2;
                            b2Var.f212362b = eVar.field_nickName;
                            chatRoomAtFunctionEvent.e();
                        }
                    }
                }
            }
        }
        super.onLongPress(motionEvent);
    }
}
