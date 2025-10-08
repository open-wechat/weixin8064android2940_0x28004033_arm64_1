package ot1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class f extends c {
    public f(g gVar, Context context, View view) {
        super(context, view);
    }

    @Override // ot1.c
    public void b() {
        this.f322231g.setVisibility(8);
        this.f322237m.setVisibility(8);
        this.f322235k.setVisibility(0);
        this.f322238n.setVisibility(8);
        this.f322242r.setVisibility(8);
        View view = this.f322243s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiPaidAdapter$EmojiPaidHolder", "fillingShowView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/adapter/EmojiPaidAdapter$EmojiPaidHolder", "fillingShowView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f322230f.setVisibility(0);
        this.f322232h.setVisibility(0);
        this.f322239o.setVisibility(0);
        this.f322234j.setVisibility(0);
    }

    @Override // ot1.c
    public int[] c() {
        int iH = is4.a.h(this.f322250z, R.dimen.f37186w0);
        return new int[]{iH, iH};
    }

    @Override // ot1.c
    public int d() {
        return is4.a.h(this.f322250z, R.dimen.f37187w1);
    }

    @Override // ot1.c
    public boolean g() {
        return true;
    }
}
