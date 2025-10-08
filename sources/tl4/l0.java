package tl4;

import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f365661d;

    public l0(n0 n0Var) {
        this.f365661d = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n0 n0Var = this.f365661d;
        long j16 = n0Var.f365677k;
        if (j16 <= 0 || n0Var.f365675i <= 0) {
            m2.j("MicroMsg.Note.WXRTManager", "checkUpdateStorage not match to check favLocalId:%s editBeginTime:%s", Long.valueOf(j16), Long.valueOf(n0Var.f365675i));
            return;
        }
        NoteEditorUI noteEditorUI = (NoteEditorUI) n0Var.f365674h;
        noteEditorUI.getClass();
        String str = noteEditorUI.f177943J;
        String strP = noteEditorUI.C1.p(false);
        boolean zEquals = strP.equals(str);
        boolean zEquals2 = strP.equals(n0Var.f365676j);
        m2.j("MicroMsg.Note.WXRTManager", "checkUpdateStorage() called isSameWithLastUICommit:%s isSameWithLastUpdate:%s", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2));
        if (zEquals2 || zEquals) {
            return;
        }
        n0Var.f365676j = strP;
        if (n0Var.f365679m) {
            n0Var.m(strP, false);
        } else {
            n0Var.f365679m = true;
            n0Var.m(strP, true);
        }
    }
}
