package tl4;

import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes13.dex */
public final /* synthetic */ class d$$f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f365621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365622e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f365623f;

    public /* synthetic */ d$$f(d dVar, int i16, boolean z16) {
        this.f365621d = dVar;
        this.f365622e = i16;
        this.f365623f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sl4.a aVar;
        d dVar = this.f365621d;
        List list = dVar.f365597a;
        int i16 = this.f365622e;
        if (list != null) {
            m2.j("MicroMsg.Note.NoteDataManager", "[removeWithOutSync] , mDataList = " + dVar.f365597a + ", position = " + i16 + ", mDataList size = " + dVar.f365597a.size(), null);
        } else {
            m2.j("MicroMsg.Note.NoteDataManager", "[removeWithOutSync] , mDataList = " + dVar.f365597a + ", position = " + i16, null);
        }
        List list2 = dVar.f365597a;
        boolean z16 = false;
        if (list2 != null && i16 >= 0 && i16 < list2.size()) {
            dVar.E((pl4.c) dVar.f365597a.get(i16), false);
            dVar.f365597a.remove(i16);
            z16 = true;
        }
        if (z16 && this.f365623f && (aVar = dVar.f365598b) != null) {
            ((NoteEditorUI) aVar).y1(i16);
            if (i16 <= 0) {
                ((NoteEditorUI) dVar.f365598b).i7(i16, dVar.f365597a.size() - i16);
            } else {
                int i17 = i16 - 1;
                ((NoteEditorUI) dVar.f365598b).i7(i17, dVar.f365597a.size() - i17);
            }
        }
    }
}
