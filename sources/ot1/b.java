package ot1;

import android.view.View;
import com.tencent.mm.plugin.emoji.model.s0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f322222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f322223e;

    public b(c cVar, s0 s0Var) {
        this.f322223e = cVar;
        this.f322222d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/adapter/BaseEmojiItemHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f322223e;
        cVar.getClass();
        s0 s0Var = this.f322222d;
        if (s0Var != null) {
            s0Var.m0(cVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/adapter/BaseEmojiItemHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
