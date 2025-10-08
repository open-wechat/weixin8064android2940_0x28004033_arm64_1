package f94;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.ting.widget.TingChatRoomView;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class n extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TingChatRoomView f227555a;

    public n(TingChatRoomView tingChatRoomView) {
        this.f227555a = tingChatRoomView;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        o.g(view, "view");
        o.g(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f227555a.getCornerRadius());
    }
}
