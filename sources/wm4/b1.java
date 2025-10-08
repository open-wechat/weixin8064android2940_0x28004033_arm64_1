package wm4;

import com.tencent.mm.xeffect.IWeEffectCallback;
import y62.i8;

/* loaded from: classes3.dex */
public final class b1 implements IWeEffectCallback {

    /* renamed from: a */
    public boolean f393700a;

    /* renamed from: b */
    public boolean f393701b;

    /* renamed from: c */
    public final /* synthetic */ d1 f393702c;

    public b1(d1 d1Var) {
        this.f393702c = d1Var;
    }

    @Override // com.tencent.mm.xeffect.IWeEffectCallback
    public void a(int i16, int i17, int i18, int i19) {
        if (i16 == 0) {
            this.f393700a = true;
        }
        boolean z16 = false;
        boolean z17 = i16 == 1;
        if (this.f393700a && i16 == 2) {
            z16 = true;
        }
        if (this.f393701b) {
            return;
        }
        if (z17 || z16) {
            com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#AnimationCallback, animEnd", null);
            this.f393701b = true;
            r0 r0Var = this.f393702c.f393724f;
            if (r0Var != null) {
                ((i8) r0Var).a();
            }
        }
    }
}
