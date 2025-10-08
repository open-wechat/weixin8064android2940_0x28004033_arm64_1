package ot1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class l extends c {
    public final /* synthetic */ m B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, View view) {
        super(context, view);
        this.B = mVar;
    }

    @Override // ot1.c
    public void b() {
        this.f322231g.setVisibility(8);
        this.f322235k.setVisibility(8);
        this.f322237m.setVisibility(8);
        this.f322238n.setVisibility(8);
        this.f322242r.setVisibility(8);
        View view = this.f322243s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreMainAdapter$EmojiMainHoler", "fillingShowView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreMainAdapter$EmojiMainHoler", "fillingShowView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f322230f.setVisibility(0);
        this.f322232h.setVisibility(0);
        this.f322239o.setVisibility(0);
    }

    @Override // ot1.c
    public int[] c() {
        int iH = is4.a.h(this.f322250z, R.dimen.f37182vw);
        return new int[]{iH, iH};
    }

    @Override // ot1.c
    public int d() {
        return is4.a.h(this.f322250z, R.dimen.f37181vv);
    }

    @Override // ot1.c
    public boolean g() {
        return this.B.f322280i;
    }
}
