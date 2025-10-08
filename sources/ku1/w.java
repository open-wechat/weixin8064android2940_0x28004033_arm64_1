package ku1;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.f96;

/* loaded from: classes7.dex */
public final class w implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final View f294142d;

    public w(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f294142d = view;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "stickernavright";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f294142d;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            View view = this.f294142d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$StickersNewTipsView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$StickersNewTipsView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        View view2 = this.f294142d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$StickersNewTipsView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$StickersNewTipsView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((i60.q) ((j60.o) bv4.n0.c(j60.o.class))).getClass();
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 tipsInfo) {
        kotlin.jvm.internal.o.g(tipsInfo, "tipsInfo");
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q showType) {
        kotlin.jvm.internal.o.g(showType, "showType");
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 tipsInfo) {
        kotlin.jvm.internal.o.g(tipsInfo, "tipsInfo");
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 tipsInfo) {
        kotlin.jvm.internal.o.g(tipsInfo, "tipsInfo");
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q showType, boolean z16) {
        kotlin.jvm.internal.o.g(showType, "showType");
        ((i60.q) ((j60.o) bv4.n0.c(j60.o.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.b(this, showType, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 tipsInfo) {
        kotlin.jvm.internal.o.g(tipsInfo, "tipsInfo");
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
