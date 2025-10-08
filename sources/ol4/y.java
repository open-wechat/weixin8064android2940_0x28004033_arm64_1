package ol4;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.i1;
import com.tencent.mm.plugin.wenote.ui.nativenote.s1;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.e1;

/* loaded from: classes13.dex */
public class y extends q3 {

    /* renamed from: a */
    public final /* synthetic */ a0 f320613a;

    public y(a0 a0Var) {
        this.f320613a = a0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        a0 a0Var = this.f320613a;
        if (a0Var.f320537m.f328374y.booleanValue()) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) a0Var.f320536l;
            e1.G(noteEditorUI.getContext(), noteEditorUI.getContext().getString(R.string.h_y), "", true, new i1(noteEditorUI), new s1(noteEditorUI));
            a0Var.f320537m.f328374y = Boolean.FALSE;
        }
        pl4.l lVar = a0Var.f320537m;
        long j16 = a0Var.f320526b;
        long jElapsedRealtime = 0;
        if (j16 != 0) {
            boolean z16 = x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        }
        lVar.f328412t = (int) kw0.a.a(jElapsedRealtime);
        sendEmptyMessageDelayed(4096, 250L);
    }
}
