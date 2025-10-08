package tl4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f365688d;

    /* renamed from: e */
    public final /* synthetic */ int f365689e;

    /* renamed from: f */
    public final /* synthetic */ s f365690f;

    public o(s sVar, String str, int i16) {
        this.f365690f = sVar;
        this.f365688d = str;
        this.f365689e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f365690f;
        q qVar = sVar.f365711i;
        pl4.k kVar = sVar.f365712m;
        ((com.tencent.mm.plugin.wenote.ui.nativenote.f0) qVar).getClass();
        m2.j("MicroMsg.Note.NoteEditorUI", "compressNoteVideo onImportFinish", null);
        String str = this.f365688d;
        if (!x8.K0(str) && w6.k(str) && kVar != null) {
            kVar.f328369s = str;
        }
        if (sVar.f365716q || this.f365689e != -50006) {
            j1.e().k(new n(this), 80L);
        }
    }
}
