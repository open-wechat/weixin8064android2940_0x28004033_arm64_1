package ha4;

import android.util.SparseArray;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j0 implements u0 {

    /* renamed from: f, reason: collision with root package name */
    public g f260312f;

    /* renamed from: g, reason: collision with root package name */
    public final f f260313g;

    /* renamed from: h, reason: collision with root package name */
    public final int f260314h;

    /* renamed from: d, reason: collision with root package name */
    public SparseArray f260310d = null;

    /* renamed from: e, reason: collision with root package name */
    public boolean f260311e = false;

    /* renamed from: i, reason: collision with root package name */
    public final e4 f260315i = new e4(new i0(this), false);

    public j0(int i16, f fVar) {
        this.f260314h = i16;
        this.f260313g = fVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (this.f260312f != n1Var) {
            m2.e("MicroMsg.WorkingTranslate", "not my translate work", null);
            return;
        }
        this.f260315i.d();
        System.currentTimeMillis();
        g gVar = (g) n1Var;
        LinkedList linkedList = gVar.f260284f;
        if (linkedList != null) {
            linkedList.size();
        }
        this.f260312f = null;
        this.f260311e = false;
        ((g0) this.f260313g).b(this.f260314h, i16, i17, str, this.f260310d, gVar.f260284f);
    }
}
