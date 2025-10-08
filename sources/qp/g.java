package qp;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class g extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338611d;

    public g(EmojiDebugUI emojiDebugUI) {
        this.f338611d = emojiDebugUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f338611d.f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h holder = (h) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        StringBuilder sb6 = new StringBuilder();
        EmojiDebugUI emojiDebugUI = this.f338611d;
        sb6.append(((a) emojiDebugUI.f.get(i16)).c());
        sb6.append(": ");
        LinkedList linkedList = emojiDebugUI.f;
        sb6.append(((a) linkedList.get(i16)).d());
        String string = sb6.toString();
        float fB = ((a) linkedList.get(i16)).b();
        TextView textView = holder.f338614d;
        textView.setText(string);
        textView.setBackgroundResource(R.drawable.auo);
        if (fB > 0.0f) {
            textView.setTextSize(fB);
        } else {
            textView.setTextSize(2, 18.0f);
        }
        textView.setOnClickListener(new f(emojiDebugUI, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        AppCompatTextView appCompatTextView = new AppCompatTextView(parent.getContext(), null);
        appCompatTextView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, is4.a.b(parent.getContext(), 48)));
        appCompatTextView.setTextColor(-16777216);
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextSize(2, 18.0f);
        return new h(this.f338611d, appCompatTextView);
    }
}
