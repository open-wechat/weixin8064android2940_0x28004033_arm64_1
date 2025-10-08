package ki3;

import android.os.Bundle;
import wq4.vp;

/* loaded from: classes12.dex */
public final class l implements hj3.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f290117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ui3.z f290118b;

    public l(m mVar, ui3.z zVar) {
        this.f290117a = mVar;
        this.f290118b = zVar;
    }

    @Override // hj3.a1
    public void a(CharSequence charSequence, int i16, int i17, String font) {
        kotlin.jvm.internal.o.g(font, "font");
        m mVar = this.f290117a;
        if (charSequence != null) {
            if (!(charSequence.length() == 0)) {
                Bundle bundle = new Bundle();
                int mode = mVar.f290129g.getMode();
                ui3.z zVar = this.f290118b;
                if (mode == 0) {
                    bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", charSequence.toString());
                    bundle.putInt("PARAM_EDIT_TEXT_COLOR", i16);
                    bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", i17);
                    bundle.putString("PARAM_EDIT_TEXT_FONT", font);
                    zVar.l(ui3.y.f373205J, bundle);
                } else if (mode == 2) {
                    vp vpVar = mVar.f290131i;
                    byte[] bytes = charSequence.toString().getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    vpVar.f412712d = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
                    bundle.putByteArray("PARAM_1_BYTEARRAY", mVar.f290131i.toByteArray());
                    bundle.putLong("PARAM_1_LONG", mVar.f290131i.f412713e);
                    bundle.putInt("PARAM_EDIT_TEXT_COLOR", i16);
                    bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", i17);
                    bundle.putString("PARAM_EDIT_TEXT_FONT", font);
                    zVar.l(ui3.y.f373222k2, bundle);
                }
                mVar.f290129g.setShow(false);
                return;
            }
        }
        mVar.f290129g.setShow(false);
    }

    @Override // hj3.a1
    public void onCancel() {
        m mVar = this.f290117a;
        mVar.f290129g.setShow(false);
        int mode = mVar.f290129g.getMode();
        ui3.z zVar = this.f290118b;
        if (mode == 0) {
            ui3.z.p(zVar, ui3.y.f373236q1, null, 2, null);
            ui3.z.p(zVar, ui3.y.L, null, 2, null);
        } else {
            if (mode != 2) {
                return;
            }
            ui3.z.p(zVar, ui3.y.f373226m2, null, 2, null);
        }
    }
}
