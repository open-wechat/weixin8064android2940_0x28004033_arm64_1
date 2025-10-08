package ut1;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView;
import java.util.List;

/* loaded from: classes10.dex */
public final class i0 extends c2 {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorTrimView f375594d;

    public i0(EmojiEditorTrimView emojiEditorTrimView) {
        this.f375594d = emojiEditorTrimView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f375594d.F.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h0 holder = (h0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        EmojiEditorTrimView emojiEditorTrimView = this.f375594d;
        g0 g0Var = (g0) emojiEditorTrimView.F.get(i16);
        if (g0Var.f375590b == null) {
            e0 callback = emojiEditorTrimView.getCallback();
            long j16 = g0Var.f375589a;
            if (callback != null) {
                List listC = ph5.b0.c(Long.valueOf(j16));
                vt1.s sVar = ((vt1.r) callback).f386048a;
                l65.k kVar = sVar.f386049g;
                if (kVar != null) {
                    ((l65.h) kVar).a(listC, new vt1.q(sVar));
                }
            }
            emojiEditorTrimView.G.add(Long.valueOf(j16));
        }
        holder.f375592d.setImageBitmap(g0Var.f375590b);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        EmojiEditorTrimView emojiEditorTrimView = this.f375594d;
        imageView.setLayoutParams(new ViewGroup.LayoutParams(emojiEditorTrimView.getThumbSize(), emojiEditorTrimView.getThumbSize()));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new h0(imageView);
    }
}
