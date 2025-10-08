package tl4;

import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f365640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f365641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f365642f;

    public e(d dVar, String str, ArrayList arrayList) {
        this.f365642f = dVar;
        this.f365640d = str;
        this.f365641e = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f365642f;
        ol4.q qVarA = ol4.r.a(dVar.f365597a, this.f365640d, this.f365641e, false);
        m2.j("MicroMsg.Note.NoteDataManager", "updateDataByHtml, mDataList size = " + dVar.f365597a.size() + ", dataListEmpty = " + (dVar.f365597a == null), null);
        m2.j("MicroMsg.Note.NoteDataManager", "updateDataByHtml, start mNotifyListener.setUpNoteData(dataItems, true)", null);
        sl4.a aVar = dVar.f365598b;
        if (aVar != null) {
            ((NoteEditorUI) aVar).p7(qVarA, true);
        }
    }
}
