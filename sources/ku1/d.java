package ku1;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreDesignerSingleFragment;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import wq4.af0;

/* loaded from: classes10.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f294061d;

    public d(e eVar) {
        this.f294061d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreDesignerSingleViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f294061d;
        af0 af0Var = eVar.f294066g;
        if (af0Var != null && (aVar = eVar.f294064e) != null) {
            kotlin.jvm.internal.o.d(af0Var);
            eVar.getLayoutPosition();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12787, 1, 0, af0Var.f394713d, "", af0Var.f394716g, af0Var.f394719m, 6);
            int i16 = EmojiStoreDesignerSingleFragment.f92901d;
            EmojiStoreDesignerSingleFragment emojiStoreDesignerSingleFragment = ((c) aVar).f294059a;
            Context contextRequireContext = emojiStoreDesignerSingleFragment.requireContext();
            kotlin.jvm.internal.o.f(contextRequireContext, "requireContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(contextRequireContext instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.emoji.ui.v2.a) zVar.a((AppCompatActivity) contextRequireContext).a(com.tencent.mm.plugin.emoji.ui.v2.a.class)).f92837e.f53284f++;
            EmojiInfo emojiInfoI = ru1.m.i(af0Var);
            ru1.e eVar2 = ru1.e.f349658a;
            Context context = emojiStoreDesignerSingleFragment.getContext();
            kotlin.jvm.internal.o.d(context);
            ru1.e.d(eVar2, context, emojiInfoI, false, null, null, "", 0, 0L, 6, 5, 0L, null, null, null, 15360, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreDesignerSingleViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
