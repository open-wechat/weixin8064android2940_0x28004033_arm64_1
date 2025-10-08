package sa2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.live.mic.custom.LiveCustomRoomLayoutView;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public abstract class a extends r92.c {
    @Override // r92.c
    public void b(ArrayList viewList, r92.d adapter, LiveCustomRoomLayoutView liveCustomRoomLayoutView) {
        LiveVoiceRoomLayoutView parent = (LiveVoiceRoomLayoutView) liveCustomRoomLayoutView;
        o.g(viewList, "viewList");
        o.g(adapter, "adapter");
        o.g(parent, "parent");
        Object obj = viewList.get(0);
        o.f(obj, "get(...)");
        View view = (View) obj;
        f(view, adapter, 0);
        h(parent, view, viewList.size());
        i(view, parent, viewList, adapter);
    }

    public final void g(LiveVoiceRoomLayoutView parent, int i16, int i17) {
        o.g(parent, "parent");
        ViewParent parent2 = parent.getBottomLinkSpace().getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(parent.getBottomLinkSpace());
        }
        View bottomLinkSpace = parent.getBottomLinkSpace();
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, 1);
        layoutParams.f6570i = i16;
        layoutParams.f6560d = 0;
        layoutParams.setMargins(0, i17, 0, 0);
        parent.addView(bottomLinkSpace, layoutParams);
    }

    public abstract void h(LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, View view, int i16);

    public abstract void i(View view, LiveVoiceRoomLayoutView liveVoiceRoomLayoutView, ArrayList arrayList, r92.d dVar);
}
