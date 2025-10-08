package iu1;

import android.content.Intent;
import com.tencent.mm.plugin.emoji.ui.EmojiEditorActivity;
import com.tencent.mm.plugin.emoji.ui.picker.FinderTabFragment;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTabFragment f272482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FinderTabFragment finderTabFragment) {
        super(1);
        this.f272482d = finderTabFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderTabFragment finderTabFragment = this.f272482d;
        Intent intent = new Intent(finderTabFragment.requireContext(), (Class<?>) EmojiEditorActivity.class);
        intent.putExtra("is_video", true);
        intent.putExtra("finder_object_bytes", it.toByteArray());
        finderTabFragment.startActivityForResult(intent, 1048576);
        return oh5.f0.f319900a;
    }
}
