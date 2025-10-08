package ku1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.LinkedList;
import wq4.af0;

/* loaded from: classes10.dex */
public final class b extends c2 {

    /* renamed from: d */
    public final a f294056d;

    /* renamed from: e */
    public final LinkedList f294057e = new LinkedList();

    public b(a aVar) {
        this.f294056d = aVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f294057e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        e holder = (e) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f294057e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        af0 af0Var = (af0) obj;
        holder.f294066g = af0Var;
        up.h hVar = up.h.f374649a;
        EmojiInfo emojiInfoI = ru1.m.i(af0Var);
        ImageView imageView = holder.f294065f;
        kotlin.jvm.internal.o.d(imageView);
        hVar.d(emojiInfoI, imageView, null);
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a6k, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new e(viewInflate, this.f294056d);
    }
}
