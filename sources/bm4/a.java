package bm4;

import android.view.View;
import com.tencent.mm.plugin.wenote.ui.nativenote.voiceview.NoteEditorVoiceBaseView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.i;
import java.util.ArrayList;
import ol4.a0;
import tw4.u7;

/* loaded from: classes13.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorVoiceBaseView f17004d;

    public a(NoteEditorVoiceBaseView noteEditorVoiceBaseView) {
        this.f17004d = noteEditorVoiceBaseView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteEditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = new Object[3];
        NoteEditorVoiceBaseView noteEditorVoiceBaseView = this.f17004d;
        objArr[0] = noteEditorVoiceBaseView.f178071h;
        objArr[1] = noteEditorVoiceBaseView.f178073m.e() ? "true" : "false";
        objArr[2] = noteEditorVoiceBaseView.f178073m.f17006d;
        m2.j("MicroMsg.NoteEditorVoiceBaseView", "clicked path:%s, player isPlay:%s, path:%s", objArr);
        if (gp.b.C(noteEditorVoiceBaseView.f178070g) || gp.b.v(noteEditorVoiceBaseView.f178070g) || gp.b.e(noteEditorVoiceBaseView.f178070g)) {
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteEditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!i.b() && !x8.K0(noteEditorVoiceBaseView.f178071h)) {
            u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteEditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (a0.a().f320525a) {
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteEditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = noteEditorVoiceBaseView.f178071h;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(noteEditorVoiceBaseView.f178073m.f17006d) && noteEditorVoiceBaseView.f178073m.e()) {
            noteEditorVoiceBaseView.g();
            noteEditorVoiceBaseView.f178073m.g();
        } else {
            NoteEditorVoiceBaseView.e(noteEditorVoiceBaseView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteEditorVoiceBaseView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
