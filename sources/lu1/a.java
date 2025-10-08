package lu1;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.report.service.g0;
import cu1.m;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.gg0;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f300579d;

    /* renamed from: e */
    public final /* synthetic */ int f300580e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.emoji.model.b f300581f;

    public a(b bVar, int i16, com.tencent.mm.plugin.emoji.model.b bVar2) {
        this.f300579d = bVar;
        this.f300580e = i16;
        this.f300581f = bVar2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/banner/EmojiStoreV3BannerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f300579d;
        String str = bVar.f300584f;
        LinkedList linkedList = bVar.f300583e;
        int i16 = this.f300580e;
        com.tencent.mm.plugin.emoji.model.b bVar2 = (com.tencent.mm.plugin.emoji.model.b) linkedList.get(i16);
        bVar.getClass();
        if (bVar2 != null) {
            if (bVar2.f92148c) {
                m.a(bVar.f300582d, bVar2.f92146a, true);
            } else {
                gg0 BannerSummary = bVar2.f92147b.f406527d;
                o.f(BannerSummary, "BannerSummary");
                g0.INSTANCE.c(11929, 0);
                m.e(bVar.f300582d, BannerSummary, false, 15, -1, -1, "", 8, false);
            }
        }
        if (bVar.f300586h) {
            int i17 = bVar.f300585g;
            com.tencent.mm.plugin.emoji.model.b bVar3 = this.f300581f;
            if (bVar3 != null) {
                String strA = nu1.a.a(bVar3);
                rf0 rf0Var = bVar3.f92146a;
                String str2 = rf0Var != null ? rf0Var.f409004e : null;
                if (str2 == null) {
                    str2 = "null";
                }
                EmoticonStoreActionStruct emoticonStoreActionStructB = EmojiLogic.b();
                emoticonStoreActionStructB.p(String.valueOf(i16));
                emoticonStoreActionStructB.f53310j = i17;
                emoticonStoreActionStructB.f53304d = nu1.a.f314726a;
                emoticonStoreActionStructB.f53305e = 1;
                emoticonStoreActionStructB.f53306f = 3;
                emoticonStoreActionStructB.u(strA);
                emoticonStoreActionStructB.q(str2);
                emoticonStoreActionStructB.k();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/banner/EmojiStoreV3BannerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
