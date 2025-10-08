package p23;

import android.graphics.RectF;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323856e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float[] f323857f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float[] f323858g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float[] f323859h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float[] f323860i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r0 r0Var, int i16, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        super(0);
        this.f323855d = r0Var;
        this.f323856e = i16;
        this.f323857f = fArr;
        this.f323858g = fArr2;
        this.f323859h = fArr3;
        this.f323860i = fArr4;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        r0 r0Var = this.f323855d;
        String str2 = r0Var.f323899t;
        StringBuilder sb6 = new StringBuilder("canvas view ");
        int i16 = this.f323856e;
        sb6.append(i16);
        sb6.append(" touch rect changed...");
        m2.j(str2, sb6.toString(), null);
        c43.g gVar = (c43.g) r0Var.f323890k.get(Integer.valueOf(i16));
        float[] fArr = this.f323860i;
        float[] fArr2 = this.f323859h;
        float[] fArr3 = this.f323858g;
        float[] fArr4 = this.f323857f;
        if (gVar != null) {
            int length = fArr4.length;
            ArrayList arrayList = new ArrayList(length);
            for (int i17 = 0; i17 < length; i17++) {
                float f16 = fArr4[i17];
                float f17 = fArr3[i17];
                arrayList.add(new RectF(f16, f17, fArr2[i17] + f16, f17 + fArr[i17]));
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((RectF) it.next()).toString());
                }
                Iterator it5 = arrayList2.iterator();
                if (!it5.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object next = it5.next();
                while (it5.hasNext()) {
                    next = ((String) next) + ';' + ((String) it5.next());
                }
                str = (String) next;
            } else {
                str = "";
            }
            kotlin.jvm.internal.o.d(str);
            gVar.f19531o = arrayList;
        }
        MBSurfaceStub mBSurfaceStub = (MBSurfaceStub) r0Var.f323889j.get(Integer.valueOf(i16));
        if (mBSurfaceStub != null) {
            int length2 = fArr4.length;
            ArrayList arrayList3 = new ArrayList(length2);
            for (int i18 = 0; i18 < length2; i18++) {
                float f18 = fArr4[i18];
                float f19 = fArr3[i18];
                arrayList3.add(new RectF(f18, f19, fArr2[i18] + f18, fArr[i18] + f19));
            }
            mBSurfaceStub.setTouchableRectList(arrayList3);
        }
        return oh5.f0.f319900a;
    }
}
