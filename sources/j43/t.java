package j43;

import android.content.Context;

/* loaded from: classes7.dex */
public class t extends wk.p0 {

    /* renamed from: w */
    public String f276761w;

    public t(u uVar, Context context) {
        super(context, false);
    }

    @Override // wk.p0, com.tencent.mm.modelbase.g1
    public String a() {
        return this.f276761w;
    }

    @Override // wk.p0, com.tencent.mm.modelbase.g1
    public boolean stop() {
        this.f276761w = this.f392599e;
        boolean zStop = super.stop();
        reset();
        return zStop;
    }
}
