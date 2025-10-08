package bm4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.ui.nativenote.voiceview.NoteVoiceView;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.i;
import java.util.ArrayList;
import tw4.u7;
import vk.j;

/* loaded from: classes13.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteVoiceView f17017d;

    public f(NoteVoiceView noteVoiceView) {
        this.f17017d = noteVoiceView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (gp.b.C(view.getContext()) || gp.b.v(view.getContext()) || gp.b.e(view.getContext())) {
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean zB = i.b();
        NoteVoiceView noteVoiceView = this.f17017d;
        if (!zB && !x8.K0(noteVoiceView.f178081n)) {
            u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = noteVoiceView.f178081n;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!str.equals(noteVoiceView.f178083p.f17006d)) {
            NoteVoiceView.e(noteVoiceView);
        } else if (noteVoiceView.f178083p.e()) {
            noteVoiceView.getClass();
            m2.j("MicroMsg.NoteVoiceView", "pause play", null);
            d dVar = noteVoiceView.f178083p;
            dVar.getClass();
            f3.b("keep_app_silent");
            boolean zC = ((j) dVar.d()).c(true);
            m2.j("MicroMsg.NoteEditorVoiceHelper", "pause play, ret:%s", Boolean.valueOf(zC));
            if (zC) {
                for (c cVar : dVar.f17014o) {
                    if (cVar != null) {
                        cVar.a();
                    }
                }
            }
            noteVoiceView.f();
        } else {
            noteVoiceView.getClass();
            m2.j("MicroMsg.NoteVoiceView", "resume play", null);
            d dVar2 = noteVoiceView.f178083p;
            dVar2.getClass();
            m2.j("MicroMsg.NoteEditorVoiceHelper", "resume play", null);
            f3.a("keep_app_silent");
            boolean zD = ((j) dVar2.d()).d();
            if (zD) {
                for (c cVar2 : dVar2.f17014o) {
                    if (cVar2 != null) {
                        cVar2.b(dVar2.f17006d);
                    }
                }
            }
            g gVar = noteVoiceView.f178084q;
            gVar.f17018a = false;
            gVar.sendEmptyMessage(4096);
            NoteVoiceView noteVoiceView2 = gVar.f17023f;
            noteVoiceView2.f178076f.setImageResource(R.raw.voicepost_pauseicon);
            noteVoiceView2.f178076f.setContentDescription(noteVoiceView2.getContext().getResources().getString(R.string.f46482x5));
            noteVoiceView.f178075e.setKeepScreenOn(true);
            if (!zD) {
                NoteVoiceView.e(noteVoiceView);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/voiceview/NoteVoiceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
