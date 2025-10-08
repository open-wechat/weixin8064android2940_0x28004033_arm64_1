package av0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import wu0.g;
import xu0.e;
import xu0.f;
import xu0.h;
import xu0.i;
import xu0.k;
import xu0.l;
import xu0.m;
import xu0.n;
import xu0.o;
import xu0.p;

/* loaded from: classes14.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final String f9511d;

    /* renamed from: e */
    public final vu0.c f9512e;

    /* renamed from: f */
    public final q3 f9513f;

    /* renamed from: g */
    public final vu0.b f9514g;

    /* renamed from: h */
    public final g f9515h;

    /* renamed from: i */
    public final k f9516i;

    /* renamed from: m */
    public final l f9517m;

    /* renamed from: n */
    public final h f9518n;

    /* renamed from: o */
    public final wu0.d f9519o;

    /* renamed from: p */
    public final xu0.c f9520p;

    /* renamed from: q */
    public final o f9521q;

    /* renamed from: r */
    public final xu0.b f9522r;

    /* renamed from: s */
    public final m f9523s;

    /* renamed from: t */
    public final p f9524t;

    /* renamed from: u */
    public final xu0.a f9525u;

    /* renamed from: v */
    public final i f9526v;

    public b(String str, vu0.c cVar, q3 q3Var, g gVar, k kVar, l lVar, vu0.b bVar, h hVar, f fVar, e eVar, n nVar) {
        this.f9511d = str;
        this.f9512e = cVar;
        this.f9513f = q3Var;
        this.f9514g = bVar;
        this.f9518n = hVar;
        wu0.d dVar = bVar.f386186a;
        this.f9519o = dVar;
        if (gVar == null) {
            this.f9515h = dVar.f417270e;
        } else {
            this.f9515h = gVar;
        }
        if (kVar == null) {
            this.f9516i = kVar;
        } else {
            this.f9516i = kVar;
        }
        if (lVar == null) {
            this.f9517m = dVar.f417275j;
        } else {
            this.f9517m = lVar;
        }
        g gVar2 = this.f9515h;
        xu0.c cVar2 = gVar2.f417330y;
        if (cVar2 != null) {
            this.f9520p = cVar2;
        } else {
            this.f9520p = dVar.f417273h;
        }
        this.f9525u = gVar2.f417331z;
        this.f9526v = gVar2.A;
        this.f9521q = dVar.f417271f;
        this.f9522r = dVar.f417272g;
        this.f9523s = dVar.f417276k;
        this.f9524t = dVar.f417279n;
    }

    public final void a(byte[] bArr) {
        g gVar = this.f9515h;
        boolean z16 = gVar.f417308c;
        String str = this.f9511d;
        xu0.b bVar = this.f9522r;
        if (z16) {
            ((com.tencent.mm.modelimage.loader.impr.a) bVar).d(str, bArr, gVar);
        }
        if (gVar.f417307b) {
            ((com.tencent.mm.modelimage.loader.impr.a) bVar).d(str, bArr, gVar);
        }
    }

    public String b(String str) {
        g gVar;
        if (x8.K0(str) || (gVar = this.f9515h) == null) {
            return null;
        }
        if (gVar.f417327v) {
            str = str + "round" + gVar.f417328w;
        }
        if (!x8.K0(gVar.f417325t)) {
            str = str + gVar.f417325t;
        }
        return str + "size" + gVar.f417314i + gVar.f417315j;
    }

    public final Bitmap c(yu0.b bVar, Bitmap bitmap) {
        h hVar = this.f9518n;
        if (hVar != null && bVar != null) {
            bVar.f439715d = bitmap;
            Bitmap bitmapB = hVar.b(this.f9511d, this.f9512e.a(), bVar);
            if (bitmapB != null && !bitmapB.isRecycled()) {
                return bitmapB;
            }
        }
        return bitmap;
    }

    /* JADX WARN: Not initialized variable reg: 23, insn: 0x01b3: MOVE (r18 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:508:0x01b1 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x01e7: MOVE (r18 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:515:0x01e5 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x01b5: MOVE (r3 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:508:0x01b1 */
    /* JADX WARN: Removed duplicated region for block: B:610:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x03da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:688:0x04d0 A[Catch: Exception -> 0x0538, TryCatch #5 {Exception -> 0x0538, blocks: (B:686:0x04c7, B:688:0x04d0, B:690:0x04d6, B:694:0x04df, B:696:0x04e9, B:697:0x04f6, B:699:0x0504, B:700:0x0510, B:706:0x0526, B:708:0x052c, B:710:0x0534), top: B:778:0x04c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:690:0x04d6 A[Catch: Exception -> 0x0538, TryCatch #5 {Exception -> 0x0538, blocks: (B:686:0x04c7, B:688:0x04d0, B:690:0x04d6, B:694:0x04df, B:696:0x04e9, B:697:0x04f6, B:699:0x0504, B:700:0x0510, B:706:0x0526, B:708:0x052c, B:710:0x0534), top: B:778:0x04c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:724:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:759:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x0605 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:765:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:791:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:800:0x0342 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v21, types: [byte[], java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: av0.b.run():void");
    }
}
