package qu1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.emoji.ui.EmojiSortUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import java.util.ArrayList;
import java.util.Collections;
import wq4.xf0;

/* loaded from: classes10.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f340212d;

    public m(o oVar) {
        this.f340212d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/widget/EmojiMineItemSimpleViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f340212d;
        p pVar = (p) oVar.f340201d;
        if (pVar != null) {
            oVar.getAdapterPosition();
            j jVar = (j) oVar.f340214e;
            jVar.getClass();
            boolean z16 = pVar instanceof l;
            Context context = jVar.f340206a;
            if (z16) {
                int i16 = EmojiSortUI.f92441g;
                String field_key = ((l) pVar).f340210a.field_key;
                kotlin.jvm.internal.o.f(field_key, "field_key");
                kotlin.jvm.internal.o.g(context, "context");
                Intent intent = new Intent(context, (Class<?>) EmojiSortUI.class);
                intent.putExtra("type", "type_list_ip_set");
                intent.putExtra("ip_set_key", field_key);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiSortUI$Companion", "showIpList", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/emoji/ui/EmojiSortUI$Companion", "showIpList", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (pVar instanceof k) {
                xf0 xf0Var = new xf0();
                EmojiGroupInfo emojiGroupInfo = ((k) pVar).f340209a;
                String str = emojiGroupInfo.field_productID;
                xf0Var.f414252d = str;
                xf0Var.f414254f = emojiGroupInfo.field_packName;
                xf0Var.f414264s = emojiGroupInfo.field_packCopyright;
                xf0Var.f414262q = emojiGroupInfo.field_packCoverUrl;
                xf0Var.f414255g = emojiGroupInfo.field_packDesc;
                xf0Var.f414257i = emojiGroupInfo.field_packPrice;
                xf0Var.f414258m = emojiGroupInfo.field_packType;
                xf0Var.f414259n = emojiGroupInfo.field_packFlag;
                boolean z17 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                hu1.a0 a0Var = new hu1.a0(str, xf0Var, null);
                a0Var.f383223f = jVar.f340208c;
                a0Var.f383170a = jVar.f340207b;
                hu1.r.f265228a.a(context, a0Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/widget/EmojiMineItemSimpleViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
