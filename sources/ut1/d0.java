package ut1;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class d0 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorTrimView f375581d;

    public d0(EmojiEditorTrimView emojiEditorTrimView) {
        this.f375581d = emojiEditorTrimView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        e0 callback;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTrimView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        EmojiEditorTrimView emojiEditorTrimView = this.f375581d;
        if (i16 == 0) {
            e0 callback2 = emojiEditorTrimView.getCallback();
            if (callback2 != null) {
                ((vt1.r) callback2).b(emojiEditorTrimView.b(emojiEditorTrimView.trimStart + emojiEditorTrimView.f92124J), emojiEditorTrimView.b(emojiEditorTrimView.trimEnd + emojiEditorTrimView.f92124J));
            }
        } else if (i16 == 1 && (callback = emojiEditorTrimView.getCallback()) != null) {
            ((vt1.r) callback).a(emojiEditorTrimView.b(emojiEditorTrimView.trimStart + emojiEditorTrimView.f92124J), emojiEditorTrimView.b(emojiEditorTrimView.trimEnd + emojiEditorTrimView.f92124J));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTrimView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTrimView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        EmojiEditorTrimView emojiEditorTrimView = this.f375581d;
        emojiEditorTrimView.f92124J += i16;
        e0 callback = emojiEditorTrimView.getCallback();
        if (callback != null) {
            ((vt1.r) callback).c(emojiEditorTrimView.b(emojiEditorTrimView.trimStart + emojiEditorTrimView.f92124J), emojiEditorTrimView.b(emojiEditorTrimView.trimEnd + emojiEditorTrimView.f92124J), f0.f375584d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTrimView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
