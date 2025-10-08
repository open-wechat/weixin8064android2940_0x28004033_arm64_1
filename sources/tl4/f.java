package tl4;

import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f365644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f365645e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f365646f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f365647g;

    public f(d dVar, int i16, boolean z16, boolean z17) {
        this.f365647g = dVar;
        this.f365644d = i16;
        this.f365645e = z16;
        this.f365646f = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        sl4.a aVar;
        sl4.a aVar2;
        synchronized (this) {
            if (this.f365647g.f365597a == null) {
                return;
            }
            m2.j("MicroMsg.Note.NoteDataManager", "setHighLightStatus, post:%d, isHighLight:%s, needNotify:%s", Integer.valueOf(this.f365644d), Boolean.valueOf(this.f365645e), Boolean.valueOf(this.f365646f));
            int i16 = this.f365644d;
            if (i16 >= 0 && i16 < this.f365647g.f365597a.size()) {
                pl4.c cVar = (pl4.c) this.f365647g.f365597a.get(this.f365644d);
                if (cVar != null) {
                    boolean z16 = cVar.f328363i;
                    boolean z17 = this.f365645e;
                    if (z16 != z17) {
                        cVar.f328363i = z17;
                        if (this.f365646f && (aVar2 = this.f365647g.f365598b) != null) {
                            ((NoteEditorUI) aVar2).f3(this.f365644d, 0L);
                        }
                    }
                }
            } else if (this.f365644d == -1) {
                for (int i17 = 0; i17 < this.f365647g.f365597a.size(); i17++) {
                    pl4.c cVar2 = (pl4.c) this.f365647g.f365597a.get(i17);
                    if (cVar2 != null) {
                        boolean z18 = cVar2.f328363i;
                        boolean z19 = this.f365645e;
                        if (z18 != z19) {
                            cVar2.f328363i = z19;
                            if (this.f365646f && (aVar = this.f365647g.f365598b) != null) {
                                ((NoteEditorUI) aVar).f3(i17, 0L);
                            }
                        }
                    }
                }
            }
        }
    }
}
