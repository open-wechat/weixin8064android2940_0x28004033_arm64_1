package tb4;

import com.tencent.mm.plugin.recordvideo.jumper.MediaEditReportInfo;

/* loaded from: classes13.dex */
public final class h0 implements j55.i {

    /* renamed from: a, reason: collision with root package name */
    public float f363121a = 1.0f;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.vlog.model.i1 f363122b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s65.v2 f363123c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f363124d;

    public h0(com.tencent.mm.plugin.vlog.model.i1 i1Var, s65.v2 v2Var, k0 k0Var) {
        this.f363122b = i1Var;
        this.f363123c = v2Var;
        this.f363124d = k0Var;
    }

    @Override // j55.i
    public void a() {
        this.f363121a = com.tencent.mm.plugin.vlog.model.q0.a(this.f363122b.f165553i.f165712a);
    }

    @Override // j55.i
    public void b() {
        float f16 = this.f363121a;
        com.tencent.mm.plugin.vlog.model.i1 i1Var = this.f363122b;
        boolean z16 = f16 == com.tencent.mm.plugin.vlog.model.q0.a(i1Var.f165553i.f165712a);
        MediaEditReportInfo.EditItem editItem = i1Var.f165555k;
        if (z16) {
            editItem.dragCount++;
        } else {
            editItem.scaleCount++;
        }
    }

    @Override // j55.h
    public void onChange() {
        com.tencent.mm.plugin.vlog.model.i1 i1Var = this.f363122b;
        float[] fArr = new float[9];
        i1Var.f165553i.f165712a.getValues(fArr);
        float f16 = fArr[0];
        double d16 = fArr[3];
        float fSqrt = (float) Math.sqrt((f16 * f16) + (d16 * d16));
        com.tencent.mm.plugin.vlog.model.y yVar = i1Var.f165553i;
        if (fSqrt > 0.0f) {
            qq4.q presenter = this.f363123c.getPresenter();
            float[] fArr2 = new float[9];
            yVar.f165712a.getValues(fArr2);
            float f17 = fArr2[0];
            double d17 = f17 * f17;
            double d18 = fArr2[3];
            ((qq4.n) presenter).f339129a.getBaseBoardView().setInitScale(1 / ((float) Math.sqrt(d17 + (d18 * d18))));
        }
        k0 k0Var = this.f363124d;
        if (k0Var.A) {
            return;
        }
        yVar.f165715d.set(k0Var.f363148f.getContentRect());
    }
}
