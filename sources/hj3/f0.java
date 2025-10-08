package hj3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262167d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(EditorAudioView editorAudioView) {
        super(0);
        this.f262167d = editorAudioView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f262167d.findViewById(R.id.f43340nm4);
    }
}
