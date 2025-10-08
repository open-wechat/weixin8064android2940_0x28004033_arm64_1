package hj3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(EditorAudioView editorAudioView) {
        super(0);
        this.f262145d = editorAudioView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f262145d.findViewById(R.id.bds);
    }
}
