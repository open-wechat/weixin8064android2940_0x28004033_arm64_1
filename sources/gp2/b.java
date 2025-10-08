package gp2;

import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.widget.edit.FinderEditFooter;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEditFooter f255139d;

    public b(FinderEditFooter finderEditFooter) {
        this.f255139d = finderEditFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/edit/FinderEditFooter$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderEditFooter finderEditFooter = this.f255139d;
        int i16 = finderEditFooter.f128750n;
        int i17 = FinderEditFooter.f128744o;
        if (i16 == 202) {
            ImageButton imageButton = finderEditFooter.f128745f;
            if (imageButton == null) {
                o.o("emojiBtn");
                throw null;
            }
            imageButton.setImageResource(R.raw.icons_outlined_emoji);
            ChatFooterPanel chatFooterPanel = finderEditFooter.f128747h;
            if (chatFooterPanel == null) {
                o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel.h();
            Context context = finderEditFooter.getContext();
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).showVKB();
            finderEditFooter.f128750n = 201;
        } else {
            Context context2 = finderEditFooter.getContext();
            o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context2).hideVKB();
            ImageButton imageButton2 = finderEditFooter.f128745f;
            if (imageButton2 == null) {
                o.o("emojiBtn");
                throw null;
            }
            imageButton2.setImageResource(R.raw.icons_outlined_keyboard);
            ChatFooterPanel chatFooterPanel2 = finderEditFooter.f128747h;
            if (chatFooterPanel2 == null) {
                o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel2.setVisibility(0);
            ChatFooterPanel chatFooterPanel3 = finderEditFooter.f128747h;
            if (chatFooterPanel3 == null) {
                o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel3.i();
            finderEditFooter.f128750n = 202;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/edit/FinderEditFooter$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
