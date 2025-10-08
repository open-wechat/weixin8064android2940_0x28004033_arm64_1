package a75;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.popview.EmojiPopView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiPopView f1507d;

    public i(EmojiPopView emojiPopView) {
        this.f1507d = emojiPopView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/popview/EmojiPopView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iq.f.f271884a.a(3);
        EmojiPopView emojiPopView = this.f1507d;
        emojiPopView.f200337x = 1;
        emojiPopView.f200329p.setActivated(true);
        emojiPopView.f200329p.setVisibility(0);
        emojiPopView.f200329p.setText(R.string.bx9);
        ie0.a.h(this, "com/tencent/mm/view/popview/EmojiPopView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
