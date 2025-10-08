package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiFinderExtInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import wq4.df5;
import wq4.jd;
import wq4.rq0;

/* loaded from: classes7.dex */
public final class s9 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f217380d;

    /* renamed from: e, reason: collision with root package name */
    public final long f217381e;

    /* renamed from: f, reason: collision with root package name */
    public final FlutterCgiFinderExtInfo f217382f;

    public s9(byte[] rawData, long j16, FlutterCgiFinderExtInfo extInfo) {
        kotlin.jvm.internal.o.g(rawData, "rawData");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f217380d = rawData;
        this.f217381e = j16;
        this.f217382f = extInfo;
    }

    @Override // com.tencent.mm.protobuf.f
    public int op(int i16, Object... objs) {
        kotlin.jvm.internal.o.g(objs, "objs");
        if (i16 != 1) {
            return super.op(i16, Arrays.copyOf(objs, objs.length));
        }
        jd jdVar = this.BaseRequest;
        int i17 = jdVar != null ? gl5.a.i(1, jdVar.computeSize()) + 0 : 0;
        FlutterCgiFinderExtInfo extInfo = this.f217382f;
        if (extInfo.getFinderBaseRequestIndex() > 1) {
            wb3.b0 b0Var = (wb3.b0) ((f60.w) bv4.n0.c(f60.w.class));
            b0Var.getClass();
            kotlin.jvm.internal.o.g(extInfo, "extInfo");
            Long scene = extInfo.getScene();
            rq0 rq0VarFa = b0Var.fa(scene != null ? (int) scene.longValue() : 0, (int) this.f217381e);
            ArrayList arrayList = new ArrayList();
            List<String> feedIdList = extInfo.getFeedIdList();
            if (feedIdList != null) {
                for (String str : feedIdList) {
                    Long scene2 = extInfo.getScene();
                    arrayList.add(new oh5.l(Integer.valueOf(scene2 != null ? (int) scene2.longValue() : 0), Long.valueOf(ah0.v.Y(str))));
                }
            }
            g32.i4.f235504a.h(rq0VarFa, arrayList, null);
            i17 += gl5.a.i((int) extInfo.getFinderBaseRequestIndex(), rq0VarFa.computeSize());
        }
        return i17 + this.f217380d.length;
    }

    @Override // com.tencent.mm.protobuf.f
    public byte[] toByteArray() {
        int i16;
        validate();
        byte[] bArr = new byte[computeSize()];
        ll5.a aVar = new ll5.a(bArr);
        jd jdVar = this.BaseRequest;
        if (jdVar != null) {
            aVar.i(1, jdVar.computeSize());
            this.BaseRequest.writeFields(aVar);
            i16 = gl5.a.i(1, this.BaseRequest.computeSize());
        } else {
            i16 = 0;
        }
        FlutterCgiFinderExtInfo extInfo = this.f217382f;
        if (extInfo.getFinderBaseRequestIndex() > 1) {
            wb3.b0 b0Var = (wb3.b0) ((f60.w) bv4.n0.c(f60.w.class));
            b0Var.getClass();
            kotlin.jvm.internal.o.g(extInfo, "extInfo");
            Long scene = extInfo.getScene();
            rq0 rq0VarFa = b0Var.fa(scene != null ? (int) scene.longValue() : 0, (int) this.f217381e);
            ArrayList arrayList = new ArrayList();
            List<String> feedIdList = extInfo.getFeedIdList();
            if (feedIdList != null) {
                for (String str : feedIdList) {
                    Long scene2 = extInfo.getScene();
                    arrayList.add(new oh5.l(Integer.valueOf(scene2 != null ? (int) scene2.longValue() : 0), Long.valueOf(ah0.v.Y(str))));
                }
            }
            g32.i4.f235504a.h(rq0VarFa, arrayList, null);
            aVar.i((int) extInfo.getFinderBaseRequestIndex(), rq0VarFa.computeSize());
            rq0VarFa.writeFields(aVar);
            i16 += gl5.a.i((int) extInfo.getFinderBaseRequestIndex(), rq0VarFa.computeSize());
        }
        byte[] bArr2 = this.f217380d;
        System.arraycopy(bArr2, 0, bArr, i16, bArr2.length);
        return bArr;
    }
}
