package ny4;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.view.ChattingAvatarImageView;
import com.tencent.mm.ui.chatting.viewitems.g0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes.dex */
public abstract class i {
    public static final void a(g0 tag, nx4.c ui6, boolean z16) {
        o.g(tag, "tag");
        o.g(ui6, "ui");
        ChattingAvatarImageView chattingAvatarImageView = tag.avatarIV;
        f0 f0Var = null;
        ViewParent parent = chattingAvatarImageView != null ? chattingAvatarImageView.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(R.id.ecm);
            if (viewFindViewById != null) {
                int i16 = z16 ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/mvvm/MvvmChattingItemKt", "showDebugView", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/mvvm/MvvmChattingItemKt", "showDebugView", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f0Var = f0.f319900a;
            }
            if (f0Var == null && z16) {
                View view = new View(ui6.g());
                view.setLayoutParams(new RelativeLayout.LayoutParams(30, 30));
                view.setBackgroundColor(Color.parseColor("#E6FF0000"));
                viewGroup.addView(view);
            }
        }
    }
}
