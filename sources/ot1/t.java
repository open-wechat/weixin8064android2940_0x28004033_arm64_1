package ot1;

import android.view.View;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.s5;
import java.util.ArrayList;
import wq4.af0;

/* loaded from: classes9.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f322300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ af0 f322301e;

    public t(x xVar, af0 af0Var) {
        this.f322300d = xVar;
        this.f322301e = af0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder$onBind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s5 s5Var = (s5) n0.c(s5.class);
        x xVar = this.f322300d;
        ((com.tencent.mm.feature.emoji.b0) s5Var).Na(xVar.f322308f, this.f322301e, xVar.f322311i, 69, xVar.f322312m);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV3HomeMainForFinderHolder$onBind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
