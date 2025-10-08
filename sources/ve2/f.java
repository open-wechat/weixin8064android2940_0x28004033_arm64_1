package ve2;

import ah0.v;
import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import sf2.r1;

/* loaded from: classes2.dex */
public final class f implements u0 {

    /* renamed from: d */
    public r1 f381289d;

    /* renamed from: e */
    public g f381290e;

    /* renamed from: f */
    public a f381291f;

    /* renamed from: g */
    public long f381292g;

    /* renamed from: h */
    public long f381293h;

    /* renamed from: i */
    public boolean f381294i;

    /* renamed from: m */
    public boolean f381295m;

    /* renamed from: n */
    public Context f381296n;

    /* renamed from: p */
    public LinkedList f381298p;

    /* renamed from: o */
    public byte[] f381297o = new byte[1024];

    /* renamed from: q */
    public final oh5.g f381299q = h.a(c.f381282d);

    public static final void a(f fVar, int i16, int i17) {
        if (i16 >= i17) {
            fVar.getClass();
            return;
        }
        fVar.b(i17, "dyeArray");
        byte[] bArr = fVar.f381297o;
        int length = i17 >= bArr.length ? bArr.length - 1 : i17;
        m2.j("FinderBulletLoader", "dyeArray: startIndex=" + i16 + ", realEndIndex=" + length + ", endIndex=" + i17 + ", arraySize=" + fVar.f381297o.length, null);
        if (i16 > length) {
            return;
        }
        while (true) {
            fVar.f381297o[i16] = 1;
            if (i16 == length) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final void b(int i16, String str) {
        if (i16 + 1 <= this.f381297o.length) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("checkExpandArray: source=");
        sb6.append(str);
        sb6.append(", totalTime=");
        sb6.append(i16);
        sb6.append(", current array size = ");
        sb6.append(this.f381297o.length);
        sb6.append(", maxVideoDuration=");
        oh5.g gVar = this.f381299q;
        sb6.append(((Number) ((n) gVar).getValue()).intValue());
        m2.j("FinderBulletLoader", sb6.toString(), null);
        if (i16 >= ((Number) ((n) gVar).getValue()).intValue()) {
            i16 = ((Number) ((n) gVar).getValue()).intValue() - 1;
        }
        int length = this.f381297o.length;
        do {
            length += 1024;
        } while (length < i16 + 1);
        m2.j("FinderBulletLoader", "checkExpandArray: source=" + str + ", totalTimeSec=" + i16 + ", newArrayLen = " + length, null);
        byte[] bArr = new byte[length];
        byte[] bArr2 = this.f381297o;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        this.f381297o = bArr;
    }

    public final r1 c() {
        r1 r1Var = this.f381289d;
        if (r1Var != null) {
            return r1Var;
        }
        o.o("feed");
        throw null;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        o.g(scene, "scene");
        v.V(new e(scene, i16, i17, this, str));
    }
}
