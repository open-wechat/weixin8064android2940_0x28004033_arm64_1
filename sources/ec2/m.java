package ec2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamWidget$liveLayoutManager$1;
import com.tencent.mm.plugin.finder.live.plugin.fy;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.rz3;
import zd2.x6;

/* loaded from: classes3.dex */
public final class m implements i42.c {

    /* renamed from: a */
    public boolean f220422a = true;

    /* renamed from: b */
    public boolean f220423b;

    /* renamed from: c */
    public float f220424c;

    /* renamed from: d */
    public final /* synthetic */ q f220425d;

    public m(q qVar) {
        this.f220425d = qVar;
    }

    @Override // i42.c
    public void a(RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        m2.j("MultiStreamWidget", "selectItemView onPageSelected position:" + i16, null);
        q qVar = this.f220425d;
        qVar.f220435g = false;
        qVar.getClass();
    }

    @Override // i42.c
    public void b(RecyclerView recyclerView, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        q qVar = this.f220425d;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            qVar.f220438j = true;
            return;
        }
        this.f220422a = true;
        FinderLiveMultiStreamWidget$liveLayoutManager$1 finderLiveMultiStreamWidget$liveLayoutManager$1 = qVar.f220433e;
        int iW = finderLiveMultiStreamWidget$liveLayoutManager$1 != null ? finderLiveMultiStreamWidget$liveLayoutManager$1.w() : -1;
        FinderLiveMultiStreamWidget$liveLayoutManager$1 finderLiveMultiStreamWidget$liveLayoutManager$12 = qVar.f220433e;
        int iY = finderLiveMultiStreamWidget$liveLayoutManager$12 != null ? finderLiveMultiStreamWidget$liveLayoutManager$12.y() : -1;
        if (qVar.f220435g) {
            m2.j("MultiStreamWidget", "firstVisiblePos:" + iW + " lastVisiblePos:" + iY + " lastPlayPos: " + qVar.f220434f, null);
            if (iW != iY || iW == (i17 = qVar.f220434f)) {
                return;
            }
            q.b(qVar, i17);
        }
    }

    @Override // i42.c
    public void c(RecyclerView recyclerView, int i16, float f16, int i17) {
        Boolean boolValueOf;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        q qVar = this.f220425d;
        if (i17 != 0) {
            boolean z16 = false;
            if (this.f220422a || Math.abs(this.f220424c - f16) > 0.5f) {
                this.f220423b = f16 > 0.5f;
                this.f220422a = false;
            }
            this.f220424c = f16;
            boolean z17 = this.f220423b;
            if (z17) {
                f16 = 1 - f16;
            }
            int size = qVar.f220441m + (qVar.f220431c.size() * 1000);
            int iC = qVar.c(z17 ? size - 1 : size + 1);
            Float fValueOf = Float.valueOf(f16 * 2.0f);
            Boolean boolValueOf2 = null;
            if (!(fValueOf.floatValue() <= 1.0f)) {
                fValueOf = null;
            }
            float fFloatValue = 1.0f - (fValueOf != null ? fValueOf.floatValue() : 1.0f);
            fy fyVar = (fy) qVar.f220429a;
            fyVar.getClass();
            ((x6) fyVar.P0(x6.class)).f444340q.postValue(Float.valueOf(fFloatValue));
            int iC2 = qVar.c(size);
            b bVar = qVar.f220432d;
            hc2.b bVarV = bVar.v(iC2);
            if (bVarV != null) {
                rz3 rz3Var = bVarV.f260519b.f410318d;
                boolValueOf = Boolean.valueOf(rz3Var != null && rz3Var.V >= rz3Var.W);
            } else {
                boolValueOf = null;
            }
            hc2.b bVarV2 = bVar.v(iC);
            if (bVarV2 != null) {
                rz3 rz3Var2 = bVarV2.f260519b.f410318d;
                if (rz3Var2 != null && rz3Var2.V >= rz3Var2.W) {
                    z16 = true;
                }
                boolValueOf2 = Boolean.valueOf(z16);
            }
            if (!kotlin.jvm.internal.o.b(boolValueOf, boolValueOf2) && !fyVar.v0()) {
                ((x6) fyVar.P0(x6.class)).f444339p.postValue(Float.valueOf(fFloatValue));
            }
        }
        FinderLiveMultiStreamWidget$liveLayoutManager$1 finderLiveMultiStreamWidget$liveLayoutManager$1 = qVar.f220433e;
        int iW = finderLiveMultiStreamWidget$liveLayoutManager$1.w();
        int iY = finderLiveMultiStreamWidget$liveLayoutManager$1.y();
        if (iW != iY && qVar.f220438j) {
            int i18 = qVar.f220436h;
            if (iW < i18) {
                int i19 = qVar.f220437i;
                if (iY < i19) {
                    q.b(qVar, i19);
                }
                qVar.f220434f = iW;
                q.a(qVar, iW);
            } else if (iY > qVar.f220437i) {
                if (iW > i18) {
                    q.b(qVar, i18);
                }
                qVar.f220434f = iY;
                q.a(qVar, iY);
            }
        }
        qVar.f220436h = iW;
        qVar.f220437i = iY;
    }
}
