package c24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.story.ui.album.StoryAlbumUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class g implements t14.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final t14.b f19147d;

    /* renamed from: e */
    public String f19148e;

    /* renamed from: f */
    public final LinkedHashMap f19149f;

    /* renamed from: g */
    public long f19150g;

    /* renamed from: h */
    public long f19151h;

    /* renamed from: i */
    public long f19152i;

    /* renamed from: m */
    public int f19153m;

    /* renamed from: n */
    public boolean f19154n;

    public g(t14.b view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f19147d = view;
        this.f19148e = "";
        this.f19149f = new LinkedHashMap();
    }

    public final void a(long j16) {
        v14.v vVar = v14.w.f377876t;
        e24.l lVarI = vVar.i();
        vVar.j();
        String userName = this.f19148e;
        kotlin.jvm.internal.o.g(userName, "userName");
        long jG1 = lVarI.g1(j16, 30);
        this.f19152i = jG1;
        long j17 = this.f19150g;
        if (j17 != 0) {
            if (jG1 >= j17) {
                jG1 = j17;
            }
            this.f19152i = jG1;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof w14.d) {
            w14.d dVar = (w14.d) n1Var;
            if (x8.D0(dVar.f388416d, this.f19148e)) {
                boolean z16 = i17 == 314 || i17 == 315;
                this.f19154n = z16;
                if (z16) {
                    h24.f fVar = ((StoryAlbumUI) this.f19147d).f161983g;
                    if (fVar == null) {
                        kotlin.jvm.internal.o.o("mStoryAlbumAdapter");
                        throw null;
                    }
                    fVar.f258547m = true;
                    if (!fVar.f258545h.isEmpty()) {
                        fVar.notifyDataSetChanged();
                    }
                }
                if (dVar.f388423n) {
                    v14.w.f377876t.l().post(new e(this));
                } else {
                    this.f19153m = 0;
                    v14.w.f377876t.l().post(new f(this));
                }
                this.f19150g = dVar.f388422m;
            }
        }
    }
}
