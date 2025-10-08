package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(EditorAudioView editorAudioView) {
        super(1);
        this.f262214d = editorAudioView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList it = (LinkedList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        EditorAudioView editorAudioView = this.f262214d;
        if (editorAudioView.T) {
            int i16 = EditorAudioView.f146725l1;
            m2.j("MicroMsg.EditorAudioView", "EditorView has been destroyed, skip callback", null);
        } else {
            boolean z16 = !it.isEmpty();
            editorAudioView.L = z16;
            if (z16) {
                ii3.v vVar = ii3.v.f270415i;
                if (vVar != null) {
                    vVar.f270420d = editorAudioView.getMusicRequestId();
                }
                editorAudioView.f146741y.setMRelatedRecId(editorAudioView.getMusicRequestId());
                x3.h(new m0(editorAudioView, it));
            }
        }
        return oh5.f0.f319900a;
    }
}
