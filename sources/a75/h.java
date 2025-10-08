package a75;

import android.view.View;
import com.tencent.mm.view.popview.EmojiPopView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiPopView f1506d;

    public h(EmojiPopView emojiPopView) {
        this.f1506d = emojiPopView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/popview/EmojiPopView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iq.f.f271884a.a(2);
        EmojiPopView.e(this.f1506d);
        ie0.a.h(this, "com/tencent/mm/view/popview/EmojiPopView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
