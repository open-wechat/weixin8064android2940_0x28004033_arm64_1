package ny4;

import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.i3;
import com.tencent.mm.ui.chatting.adapter.q;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class c implements q {

    /* renamed from: b, reason: collision with root package name */
    public final s0 f315501b;

    public c(s0 holder) {
        o.g(holder, "holder");
        this.f315501b = holder;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.q
    public int getAdapterPosition() {
        i3 i3Var;
        s0 holder = this.f315501b;
        int adapterPosition = holder.getAdapterPosition();
        Object tag = holder.itemView.getTag(R.id.gyi);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference == null || (i3Var = (i3) weakReference.get()) == null) {
            return adapterPosition;
        }
        o.g(holder, "holder");
        return holder.getAdapterPosition() - i3Var.w();
    }

    @Override // com.tencent.mm.ui.chatting.adapter.q
    public x0 getViewHolderScope() {
        return this.f315501b.f20430d;
    }

    public String toString() {
        return String.valueOf(getAdapterPosition());
    }
}
