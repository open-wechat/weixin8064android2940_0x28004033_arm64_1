package qp;

import android.view.View;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f338608e;

    public f(EmojiDebugUI emojiDebugUI, int i16) {
        this.f338607d = emojiDebugUI;
        this.f338608e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/debug/EmojiDebugUI$DebugAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((a) this.f338607d.f.get(this.f338608e)).a();
        ie0.a.h(this, "com/tencent/mm/emoji/debug/EmojiDebugUI$DebugAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
